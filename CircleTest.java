package geometry;

public class CircleTest {
    static void main(){
    Circle c1=new Circle();
    Circle c2=new Circle(1,1,0.5);

    System.out.println(c1.getArea());
    System.out.println(c1.contains(0.5,0.5));
    System.out.println(c1.contains(c2));
    System.out.println(c1.overlaps(c2));

    }
}
