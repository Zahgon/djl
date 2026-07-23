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
package ai.djl.android.core;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import ai.djl.modality.cv.Image;
import ai.djl.modality.cv.ImageFactory;
import ai.djl.modality.cv.output.BoundingBox;
import ai.djl.modality.cv.output.DetectedObjects;
import ai.djl.modality.cv.output.Joints;
import ai.djl.modality.cv.output.Mask;
import ai.djl.modality.cv.output.Point;
import ai.djl.modality.cv.output.Rectangle;
import ai.djl.modality.cv.util.NDImageUtils;
import ai.djl.ndarray.NDArray;
import ai.djl.ndarray.NDManager;
import ai.djl.ndarray.types.DataType;
import ai.djl.ndarray.types.Shape;
import ai.djl.util.RandomUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.util.List;

/**
 * {@code BitmapImageFactory} is the Android implementation of {@link ImageFactory}.
 */
public class BitmapImageFactory extends ImageFactory {

    @Override
    public Image fromFile(Path path) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Image fromUrl(URL url) throws IOException {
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

    static class BitMapWrapper implements Image {

        private Bitmap bitmap;

        BitMapWrapper(Bitmap bitmap) {
            this.bitmap = bitmap;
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
        public Bitmap getWrappedImage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BitMapWrapper resize(int width, int height, boolean copy) {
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

        private int randomColor() {
            return Color.rgb(RandomUtils.nextInt(256), RandomUtils.nextInt(256), RandomUtils.nextInt(256));
        }

        private int darker(int color) {
            int a = Color.alpha(color);
            int r = Math.round(Color.red(color) * 0.8f);
            int g = Math.round(Color.green(color) * 0.8f);
            int b = Math.round(Color.blue(color) * 0.8f);
            return Color.argb(a, Math.min(r, 255), Math.min(g, 255), Math.min(b, 255));
        }

        private void drawText(Canvas canvas, int color, String text, int x, int y, int stroke, int padding) {
            Paint paint = new Paint();
            Paint.FontMetrics metrics = paint.getFontMetrics();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(color);
            paint.setAntiAlias(true);
            x += stroke / 2;
            y += stroke / 2;
            int width = (int) (paint.measureText(text) + padding * 2 - stroke / 2);
            // the height here includes ascent
            int height = (int) (metrics.descent - metrics.ascent);
            int ascent = (int) metrics.ascent;
            Rect bounds = new Rect(x, y, x + width, y + height);
            canvas.drawRect(bounds, paint);
            paint.setColor(Color.WHITE);
            // ascent in android is negative value, so y = y - ascent
            canvas.drawText(text, x + padding, y - ascent, paint);
        }

        private void drawMask(Bitmap image, Mask mask) {
            float r = RandomUtils.nextFloat();
            float g = RandomUtils.nextFloat();
            float b = RandomUtils.nextFloat();
            int imageWidth = image.getWidth();
            int imageHeight = image.getHeight();
            int x = (int) (mask.getX() * imageWidth);
            int y = (int) (mask.getY() * imageHeight);
            float[][] probDist = mask.getProbDist();
            // Correct some coordinates of box when going out of image
            if (x < 0) {
                x = 0;
            }
            if (y < 0) {
                y = 0;
            }
            Bitmap maskedImage = Bitmap.createBitmap(probDist.length, probDist[0].length, Bitmap.Config.ARGB_8888);
            for (int xCor = 0; xCor < probDist.length; xCor++) {
                for (int yCor = 0; yCor < probDist[xCor].length; yCor++) {
                    float opacity = probDist[xCor][yCor];
                    if (opacity < 0.1) {
                        opacity = 0f;
                    }
                    if (opacity > 0.8) {
                        opacity = 0.8f;
                    }
                    maskedImage.setPixel(xCor, yCor, darker(Color.argb(opacity, r, g, b)));
                }
            }
            Canvas canvas = new Canvas(image);
            canvas.drawBitmap(maskedImage, x, y, null);
        }

        private void drawPolygon(Canvas canvas, Paint paint, int[][] polygon) {
            android.graphics.Path polygonPath = new android.graphics.Path();
            polygonPath.moveTo(polygon[0][0], polygon[1][0]);
            for (int i = 1; i < polygon[0].length; i++) {
                polygonPath.lineTo(polygon[0][i], polygon[1][i]);
            }
            polygonPath.close();
            canvas.drawPath(polygonPath, paint);
        }
    }
}
