/*
 * Copyright 2021 Amazon.com, Inc. or its affiliates. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"). You may not use this file except in compliance
 * with the License. A copy of the License is located at
 *
 * http://aws.amazon.com/apache2.0/
 *
 * or in the "license" file accompanying this file. This file is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES
 * OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language governing permissions
 * and limitations under the License.
 */
package ai.djl.opencv;

import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.output.BoundingBox;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.modality.cv.output.Joints;
import ai.djl.modality.cv.output.Landmark;
import ai.djl.modality.cv.output.Mask;
import ai.djl.modality.cv.output.Rectangle;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.util.RandomUtils;
import org.opencv.core.Core;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.MatOfByte;
import org.opencv.core.MatOfPoint;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.core.Size;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * {@code OpenCVImage} is a high performance implementation of {@link Image}.
 */
class OpenCVImage implements Image {

    private Mat image;

    /**
     * Constructs a new {@code OpenCVImage} instance.
     *
     * @param image the wrapped image
     */
    public OpenCVImage(Mat image) {
        this.image = image;
    }

    @Override
    public int getWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mat getWrappedImage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OpenCVImage resize(int width, int height, boolean copy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Image getMask(int[][] mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Image getSubImage(int x, int y, int w, int h) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Image duplicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NDArray toNDArray(NDManager manager, Flag flag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void save(OutputStream os, String type) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void drawBoundingBoxes(DetectedObjects detections, float opacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void drawRectangle(Rectangle rectangle, int rgb, int stroke) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void drawMarks(List<ai.djl.modality.cv.output.Point> points, int radius) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void drawJoints(Joints joints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void drawImage(Image overlay, boolean resize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<BoundingBox> findBoundingBoxes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OpenCVImage bgr2rgb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OpenCVImage chw2hwc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OpenCVImage hwc2chw() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OpenCVImage normalize(float[] mean, float[] std) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void drawLine(Joints.Joint from, Joints.Joint to, int width, int height, Scalar color) {
        int x0 = (int) (from.getX() * width);
        int y0 = (int) (from.getY() * height);
        int x1 = (int) (to.getX() * width);
        int y1 = (int) (to.getY() * height);
        Imgproc.line(image, new Point(x0, y0), new Point(x1, y1), color, 2, Imgproc.LINE_AA);
    }

    private void drawLandmarks(BoundingBox box) {
        Scalar color = new Scalar(0, 96, 246);
        for (ai.djl.modality.cv.output.Point point : box.getPath()) {
            Point lt = new Point(point.getX() - 4, point.getY() - 4);
            Point rb = new Point(point.getX() + 4, point.getY() + 4);
            Imgproc.rectangle(image, lt, rb, color, -1);
        }
    }

    private void drawMask(BufferedImage img, Mask mask, float ratio) {
        // TODO: use OpenCV native way to draw mask
        float r = RandomUtils.nextFloat();
        float g = RandomUtils.nextFloat();
        float b = RandomUtils.nextFloat();
        int imageWidth = img.getWidth();
        int imageHeight = img.getHeight();
        int x = 0;
        int y = 0;
        int w = imageWidth;
        int h = imageHeight;
        if (!mask.isFullImageMask()) {
            x = (int) (mask.getX() * imageWidth);
            y = (int) (mask.getY() * imageHeight);
            w = (int) (mask.getWidth() * imageWidth);
            h = (int) (mask.getHeight() * imageHeight);
            // Correct some coordinates of box when going out of image
            if (x < 0) {
                x = 0;
            }
            if (y < 0) {
                y = 0;
            }
        }
        float[][] probDist = mask.getProbDist();
        if (ratio < 0 || ratio > 1) {
            float max = 0;
            for (float[] row : probDist) {
                for (float f : row) {
                    max = Math.max(max, f);
                }
            }
            ratio = 0.5f / max;
        }
        BufferedImage maskImage = new BufferedImage(probDist[0].length, probDist.length, BufferedImage.TYPE_INT_ARGB);
        for (int yCor = 0; yCor < probDist.length; yCor++) {
            for (int xCor = 0; xCor < probDist[0].length; xCor++) {
                float opacity = probDist[yCor][xCor] * ratio;
                maskImage.setRGB(xCor, yCor, new Color(r, g, b, opacity).darker().getRGB());
            }
        }
        java.awt.Image scaled = maskImage.getScaledInstance(w, h, java.awt.Image.SCALE_SMOOTH);
        Graphics2D gR = (Graphics2D) img.getGraphics();
        gR.drawImage(scaled, x, y, null);
        gR.dispose();
    }

    private static BufferedImage mat2Image(Mat mat) {
        int width = mat.width();
        int height = mat.height();
        byte[] data = new byte[width * height * (int) mat.elemSize()];
        Imgproc.cvtColor(mat, mat, Imgproc.COLOR_BGR2RGB);
        mat.get(0, 0, data);
        BufferedImage ret = new BufferedImage(width, height, BufferedImage.TYPE_3BYTE_BGR);
        ret.getRaster().setDataElements(0, 0, width, height, data);
        return ret;
    }

    private static Mat image2Mat(BufferedImage img) {
        int width = img.getWidth();
        int height = img.getHeight();
        byte[] data;
        Mat mat;
        DataBuffer buf = img.getRaster().getDataBuffer();
        if (buf instanceof DataBufferByte) {
            data = ((DataBufferByte) buf).getData();
            mat = new Mat(height, width, CvType.CV_8UC3);
        } else if (buf instanceof DataBufferInt) {
            int[] intData = ((DataBufferInt) buf).getData();
            data = new byte[intData.length * 4];
            ByteBuffer bb = ByteBuffer.wrap(data);
            bb.asIntBuffer().put(intData);
            mat = new Mat(height, width, CvType.CV_8UC4);
        } else {
            throw new IllegalArgumentException("Unsupported image type: " + buf.getClass());
        }
        mat.put(0, 0, data);
        return mat;
    }
}
