package geometry;

public class TriangleTest {
    static void main(){
        Triangle t=new Triangle();
        Point p=new Point(1,2);

        System.out.println(t.getArea());
        System.out.println(t.contains(p));
    }
}
