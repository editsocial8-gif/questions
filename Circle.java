
interface Shape{
   int CalculateAreaOfCircle();
   int CalculatePerimeterOfCircle();
   int calculateAreaOfRectangle();
   int calculatePerimeterOfRectangle();

}
public class Circle implements  Shape{
   int redius=4;
   int length=5;
   int width=2;
   @Override
   public int CalculateAreaOfCircle(){
    int area = (22/7)*redius*redius;
return area;
}
@Override
   public int calculateAreaOfRectangle(){
    int area = length*width;
return area;
}
@Override
public int CalculatePerimeterOfCircle(){
    int perimeter=2*(22/7)*redius;
    return perimeter;

}
@Override
public  int  calculatePerimeterOfRectangle(){
    int perimete=2*(length+width);
    return perimete;
}

    public static void main(String[] args){
        Circle ab= new Circle();
        
        System.out.println(ab.CalculateAreaOfCircle());
        System.out.println(ab.CalculatePerimeterOfCircle());
        System.out.println( ab.calculateAreaOfRectangle());
        System.out.println( ab.calculatePerimeterOfRectangle());
    }


   }

