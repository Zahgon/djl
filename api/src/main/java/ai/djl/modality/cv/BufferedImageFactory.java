/*
 * Copyright 2020 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality.cv;

import ai.djl.modality.cv.output.BoundingBox;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.modality.cv.output.Joints;
import ai.djl.modality.cv.output.Landmark;
import ai.djl.modality.cv.output.Mask;
import ai.djl.modality.cv.output.Point;
import ai.djl.modality.cv.output.Rectangle;
import ai.djl.modality.cv.util.NDImageUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.util.RandomUtils;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;

/**
 * {@code BufferedImageFactory} is the default implementation of {@link ImageFactory}.
 */
public class BufferedImageFactory extends ImageFactory {

    static {
        if (System.getProperty("apple.awt.UIElement") == null) {
            // disables coffee cup image showing up on macOS
            System.setProperty("apple.awt.UIElement", "true");
        }
    }

    @Override
    public Image fromFile(Path path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Image fromInputStream(InputStream is) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Image fromImage(Object image) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Image fromNDArray(NDArray array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Image fromPixels(int[] pixels, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void save(BufferedImage image, OutputStream os, String type) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class BufferedImageWrapper implements Image {

        private BufferedImage image;

        BufferedImageWrapper(BufferedImage image) {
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
        public BufferedImage getWrappedImage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BufferedImageWrapper resize(int width, int height, boolean copy) {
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
        public Image getMask(int[][] mask) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void convertIdNeeded() {
            if (image.getType() == BufferedImage.TYPE_INT_ARGB) {
                return;
            }
            BufferedImage newImage = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = newImage.createGraphics();
            g.drawImage(image, 0, 0, null);
            g.dispose();
            image = newImage;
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
        public List<BoundingBox> findBoundingBoxes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void drawBoundingBoxes(DetectedObjects detections, float opacity) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void drawRectangle(Rectangle rect, int rgb, int thickness) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void drawMarks(List<Point> points, int radius) {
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

        private void drawLine(Graphics2D g, Joints.Joint from, Joints.Joint to, int width, int height) {
            int x0 = (int) (from.getX() * width);
            int y0 = (int) (from.getY() * height);
            int x1 = (int) (to.getX() * width);
            int y1 = (int) (to.getY() * height);
            g.drawLine(x0, y0, x1, y1);
        }

        private void drawText(Graphics2D g, String text, int x, int y, int stroke, int padding) {
            FontMetrics metrics = g.getFontMetrics();
            x += stroke / 2;
            y += stroke / 2;
            int width = metrics.stringWidth(text) + padding * 2 - stroke / 2;
            int height = metrics.getHeight() + metrics.getDescent();
            int ascent = metrics.getAscent();
            java.awt.Rectangle background = new java.awt.Rectangle(x, y, width, height);
            g.fill(background);
            g.setPaint(Color.WHITE);
            g.drawString(text, x + padding, y + ascent);
        }

        private void drawMask(Mask mask, float ratio) {
            float r = RandomUtils.nextFloat();
            float g = RandomUtils.nextFloat();
            float b = RandomUtils.nextFloat();
            int imageWidth = image.getWidth();
            int imageHeight = image.getHeight();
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
            Graphics2D gR = (Graphics2D) image.getGraphics();
            gR.drawImage(scaled, x, y, null);
            gR.dispose();
        }

        private void drawLandmarks(BoundingBox box) {
            Graphics2D g = (Graphics2D) image.getGraphics();
            g.setColor(new Color(246, 96, 0));
            BasicStroke bStroke = new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER);
            g.setStroke(bStroke);
            for (Point point : box.getPath()) {
                g.drawRect((int) point.getX(), (int) point.getY(), 2, 2);
            }
            g.dispose();
        }
    }
}
