package labjavaoop;

/*
Vừa · Lớp trừu tượng
Tạo abstract class Shape có field name private, constructor nhận tên, getName() và abstract double area(). Tạo Rectangle với width, height và Circle với radius. Giả sử kích thước dương. Duyệt Shape[] để in tên và diện tích với hai chữ số thập phân.
Ca kiểm thử  Hình chữ nhật 4 × 3 có diện tích 12.00. Hình tròn bán kính 2 có diện tích 12.57. Dùng Locale.US khi in nếu cần dấu chấm thập phân.
Gợi ý  Rectangle tính width * height. Circle tính Math.PI * radius * radius.
*/

//neu tach ra thi dong sau nam trong file Main
import java.util.Locale;
//

//abstract class, class

abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double area();
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(String name, double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

//

//file Main

public class Bai8 {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Rectangle("Hinh chu nhat", 4, 3),
            new Circle("Hinh tron", 2)
        };

        for (Shape shape : shapes) {
            System.out.printf(Locale.US, "%s: %.2f%n", shape.getName(), shape.area());
        }
    }
}
