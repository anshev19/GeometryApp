package geometryApp;

import geometry.Circle;
import geometry.Rectangle;
import geometry.Triangle;
import geometry3D.Circle3D;
import geometry3D.Rectangle3D;
import geometry3D.Triangle3D;
import geometryUtils.GeometryUtils;

/**
 * Geometry app
 */
public class App {
    public static void main(String[] args) {
        Triangle triangle = new Triangle(3, 4, 5);
        Rectangle rectangle = new Rectangle(2, 3);
        Circle circle = new Circle(2);

        Triangle3D triangle3D = new Triangle3D(new double[]{5, 5, 5, 5, 5, 5});
        Rectangle3D rectangle3D = new Rectangle3D(new double[]{5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5});
        Circle3D circle3D = new Circle3D(5);

        double trianglePerimeter = triangle.calculatePerimeter();
        double triangleArea = triangle.calculateArea();

        double rectanglePerimeter = rectangle.calculatePerimeter();
        double rectangleArea = rectangle.calculateArea();

        double circlePerimeter = circle.calculatePerimeter();
        double circleArea = circle.calculateArea();

        double circle3DPerimeter = circle3D.calculatePerimeter();
        double circle3DArea = circle3D.calculateArea();

        double rectangle3DPerimeter = rectangle3D.calculatePerimeter();
        double rectangle3DArea = rectangle3D.calculateArea();

        double triangle3DPerimeter = triangle3D.calculatePerimeter();
        double triangle3DArea = triangle3D.calculateArea();

        System.out.printf("Периметр треугольника в м: %s, в см: %s%n", trianglePerimeter, GeometryUtils.getPerimeterInSm(trianglePerimeter));
        System.out.printf("Площадь треугольника в м: %s, в см: %s%n", triangleArea, GeometryUtils.getAreaInSm(triangleArea));
        System.out.printf("Периметр прямоугольника в м: %s, в см: %s%n", rectanglePerimeter, GeometryUtils.getPerimeterInSm(rectanglePerimeter));
        System.out.printf("Площадь прямоугольника в м: %s, в см: %s%n", rectangleArea, GeometryUtils.getAreaInSm(rectangleArea));
        System.out.printf("Длина окружности в м: %s, в см: %s%n", circlePerimeter, GeometryUtils.getPerimeterInSm(circlePerimeter));
        System.out.printf("Площадь круга в м: %s, в см: %s%n", circleArea, GeometryUtils.getAreaInSm(circleArea));

        System.out.println();
        System.out.println("3D фигуры");
        System.out.println();

        System.out.printf("Периметр 3D треугольника в м: %s, в см: %s%n", triangle3DPerimeter, GeometryUtils.getPerimeterInSm(triangle3DPerimeter));
        System.out.printf("Площадь 3D треугольника в м: %s, в см: %s%n", triangle3DArea, GeometryUtils.getAreaInSm(triangle3DArea));
        System.out.printf("Периметр 3D прямоугольника в м: %s, в см: %s%n", rectangle3DPerimeter, GeometryUtils.getPerimeterInSm(rectangle3DPerimeter));
        System.out.printf("Площадь 3D прямоугольника в м: %s, в см: %s%n", rectangle3DArea, GeometryUtils.getAreaInSm(rectangle3DArea));
        System.out.printf("Длина 3D окружности в м: %s, в см: %s%n", circle3DPerimeter, GeometryUtils.getPerimeterInSm(circle3DPerimeter));
        System.out.printf("Площадь 3D круга в м: %s, в см: %s%n", circle3DArea, GeometryUtils.getAreaInSm(circle3DArea));
    }
}
