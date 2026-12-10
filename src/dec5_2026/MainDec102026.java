package dec5_2026;

//Array, ArrayList = class
//List = interface


//import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class MainDec102026 {
    public static void main(String[] args) {
        //start Square
        System.out.println("= Tinh dien tich cac hinh vuong =");

        //Array= fixed number of items

        /*
        Square [] squares = new Square[5]; //"5" here is the fixed number
        squares[0] = new Square(5);
        squares[1] = new Square(10);
        squares[2] = new Square(15);
        squares[3] = new Square(20);
        squares[4] = new Square(25);

        for (int i = 0; i< squares.length; i++){
            System.out.println("Dien tich hinh vuong thu "+ (i+1) + " la: " +squares[i].calculateArea());
        }
        */
        

        //ArrayList= no fixed number
        //import java.util.ArrayList; // old code replaced
        List<Square> squareList = new ArrayList<>();
        squareList.add(new Square(5));
        squareList.add(new Square(10));
        squareList.add(new Square(15));
        squareList.add(new Square(20));
        squareList.add(new Square(25));

        //.size() la cua ArrayList, khong phai size cua hinh/shape
        for (int i = 0; i<squareList.size(); i++){
            System.out.println("Dien tich hinh vuong thu "+ (i+1) + " la: " +squareList.get(i).calculateArea());
        }

        System.out.println("= Tinh chu vi cac hinh vuong =");
        for (int i = 0; i<squareList.size(); i++){
            System.out.println("Chu vi hinh vuong thu "+ (i+1) + " la: " +squareList.get(i).calculatePerimeter());
        }

        System.out.println("");//ngat dong
        //end Square

        //start Rectangle
        List<Rectangle> rectangleList = new ArrayList<>();
        rectangleList.add(new Rectangle(1, 2));
        rectangleList.add(new Rectangle(3, 4));
        rectangleList.add(new Rectangle(5, 6));

        System.out.println("= Tinh dien tich cac hinh chu nhat =");

        for (int i = 0; i<rectangleList.size(); i++){
            System.out.println("Dien tich hinh chu nhat thu "+ (i+1) + " la: " +rectangleList.get(i).calculateArea());
        }

        System.out.println("= Tinh chu vi cac hinh chu nhat =");

        for (int i = 0; i<rectangleList.size(); i++){
            System.out.println("Chu vi hinh chu nhat thu "+ (i+1) + " la: " +rectangleList.get(i).calculatePerimeter());
        }

        System.out.println("");//ngat dong
        //end Rectangle

        //start Circle
        List<Circle> circleList = new ArrayList<>();
        circleList.add(new Circle(3));
        circleList.add(new Circle(6));
        circleList.add(new Circle(9));

        System.out.println("= Tinh dien tich cac hinh tron =");

        for (int i = 0; i<circleList.size(); i++){
            System.out.println("Dien tich hinh tron "+ (i+1) + " la: " +circleList.get(i).calculateArea());
        }

        System.out.println("= Tinh chu vi cac hinh tron =");

        for (int i = 0; i<circleList.size(); i++){
            System.out.println("Chu vi hinh tron thu "+ (i+1) + " la: " +circleList.get(i).calculatePerimeter());
        }

        System.out.println("");//ngat dong
        //end Circle

        //start Triangle
        List<Triangle> triangleList = new ArrayList<>();
        triangleList.add(new Triangle(5,5,5));
        triangleList.add(new Triangle(6, 6, 3));
        triangleList.add(new Triangle(4, 5, 6));
        triangleList.add(new Triangle(3, 4, 5));
        triangleList.add(new Triangle(5, 12, 13));


        System.out.println("= Tinh dien tich cac hinh tam giac =");

        for (int i = 0; i<triangleList.size(); i++){
            System.out.println("Dien tich hinh tam giac "+ (i+1) + " la: " +triangleList.get(i).calculateArea());
        }

        System.out.println("= Tinh chu vi cac hinh tam giac =");

        for (int i = 0; i<triangleList.size(); i++){
            System.out.println("Chu vi hinh tam giac thu "+ (i+1) + " la: " +triangleList.get(i).calculatePerimeter());
        }

        System.out.println("");//ngat dong
        //end Triangle

        //start general shapes
        List<Shape> shapeList = new ArrayList<>();
        shapeList.add(new Square(5));
        shapeList.add(new Rectangle(3, 5));
        shapeList.add(new Circle(3));
        shapeList.add(new Triangle(3, 4, 5));

        System.out.println("= Tinh dien tich cac hinh =");

        for (int i = 0; i<shapeList.size(); i++){
            System.out.println("Dien tich hinh "+ (i+1) +" " + shapeList.get(i).getShapeName() + " la: " +shapeList.get(i).calculateArea());
        }

        System.out.println("= Tinh chu vi cac hinh =");

        for (int i = 0; i<shapeList.size(); i++){
            System.out.println("Chu vi hinh "+ (i+1) +" " + shapeList.get(i).getShapeName() + " la: " +shapeList.get(i).calculatePerimeter());
        }
        //end general shapes

}
}
