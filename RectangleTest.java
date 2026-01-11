package geometry;

public class RectangleTest {
    static void main(){
        Rectangle r1=new Rectangle(0,0,4,4);
        Rectangle r2=new Rectangle(2,2,3,3);
        Rectangle r3=new Rectangle(5,5,2,2);

        System.out.println(r1.overlaps(r2));//true
        System.out.println(r1.overlaps(r3));//false

    }
}
