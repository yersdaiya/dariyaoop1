package geometry;

public class Rectangle {
    private double x;
    private double y;
    private double width;
    private double height;

    public Rectangle(){
        this(0,0,1,1);
    }

    public Rectangle(double x,double y,double width,double height){
        this.x=x;
        this.y=y;
        this.width=width;
        this.height=height;
    }

    public boolean overlaps(Rectangle r){
        return!(x+width<=r.x || r.x+r.width<=x || y+height<=r.y||r.y+r.height<=y);
    }

    public String toString(){
        return "Rectangle[x="+x+",y="+y+",w="+width+",h="+height+"]";
    }



}
