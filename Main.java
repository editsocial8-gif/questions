public class Main {
    public static void main(String[] args) {
        Calculate circle =new Calculate(7);
        Calculate rectangle =new Calculate(2,3);
        System.out.println("the area of circle : "+circle.getAreaa()+"the perimeter of cycle :"+circle.getPerimeterr());
        System.out.println("the area of rectangle : "+rectangle.getArea()+"the perimeter of rectangle:"+rectangle.getPerimeter());

        System.out.println("after changing value");

        circle.setRedious(3);
        circle.getAreaa();
        circle.getPerimeterr();
        rectangle.setLength(20);
        rectangle.setWidth(20);
        rectangle.getArea();
        rectangle.getPerimeterr();
        
         System.out.println("the area of circle : "+circle.getAreaa()+"the perimeter of cycle :"+circle.getPerimeterr());
        System.out.println("the area of rectangle : "+rectangle.getArea()+"the perimeter of rectangle:"+rectangle.getPerimeter());

    }
}
