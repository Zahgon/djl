/*
 * Copyright 2019 Amazon.com, Inc. or its affiliates. All Rights Reserved.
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
package ai.djl.modality.cv.output;

import ai.djl.util.JsonSerializable;
import ai.djl.util.JsonUtils;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/**
 * A {@code Rectangle} specifies an area in a coordinate space that is enclosed by the {@code
 * Rectangle} object's upper-left point {@link Point} in the coordinate space, its width, and its
 * height.
 *
 * <p>The rectangle coordinates are usually from 0-1 and are ratios of the image size. For example,
 * if you have an image width of 400 pixels and the rectangle starts at 100 pixels, you would use
 * .25.
 */
public class Rectangle implements BoundingBox, JsonSerializable {

    private static final long serialVersionUID = 1L;

    @SuppressWarnings("serial")
    private List<Point> corners;

    private double width;

    private double height;

    /**
     * Constructs a new {@code Rectangle} whose upper-left corner is specified as {@code (x,y)} and
     * whose width and height are specified by the arguments of the same name.
     *
     * @param x the specified X coordinate (0-1)
     * @param y the specified Y coordinate (0-1)
     * @param width the width of the {@code Rectangle} (0-1)
     * @param height the height of the {@code Rectangle} (0-1)
     */
    public Rectangle(double x, double y, double width, double height) {
        this(new Point(x, y), width, height);
    }

    /**
     * Constructs a new {@code Rectangle} whose upper-left corner is specified as coordinate {@code
     * point} and whose width and height are specified by the arguments of the same name.
     *
     * @param point the upper-left corner of the coordinate (0-1)
     * @param width the width of the {@code Rectangle} (0-1)
     * @param height the height of the {@code Rectangle} (0-1)
     */
    public Rectangle(Point point, double width, double height) {
        this.width = width;
        this.height = height;
        corners = new ArrayList<>(4);
        corners.add(point);
        corners.add(new Point(point.getX() + width, point.getY()));
        corners.add(new Point(point.getX() + width, point.getY() + height));
        corners.add(new Point(point.getX(), point.getY() + height));
    }

    @Override
    public Rectangle getBounds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<Point> getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Point getPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getIoU(BoundingBox box) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getY() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonObject serialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Integer> nms(List<Rectangle> boxes, List<Double> scores, float nmsThreshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double boxIou(Rectangle other) {
        double intersection = intersection(other);
        double union = getWidth() * getHeight() + other.getWidth() * other.getHeight() - intersection;
        return intersection / union;
    }

    private double intersection(Rectangle b) {
        double w = overlap((getX() * 2 + getWidth()) / 2, getWidth(), (b.getX() * 2 + b.getWidth()) / 2, b.getWidth());
        double h = overlap((getY() * 2 + getHeight()) / 2, getHeight(), (b.getY() * 2 + b.getHeight()) / 2, b.getHeight());
        if (w < 0 || h < 0) {
            return 0;
        }
        return w * h;
    }

    private double overlap(double x1, double w1, double x2, double w2) {
        double l1 = x1 - w1 / 2;
        double l2 = x2 - w2 / 2;
        double left = Math.max(l1, l2);
        double r1 = x1 + w1 / 2;
        double r2 = x2 + w2 / 2;
        double right = Math.min(r1, r2);
        return right - left;
    }
}
