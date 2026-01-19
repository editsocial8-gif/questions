class Calculate {
    private int redious;
    private int width;
    private int length;

    public Calculate(int redious){
        this.redious=redious;

    }
     public void setRedious(int redious){
    this.redious=redious;
    }
      public int getAreaa(){
    return ((22/7)*redious*redious);
   }
      public int getPerimeterr(){
    return 2*(22/7)*redious;
   }


    public Calculate(int width,int length){
 this.width=width;
 this.length=length;
    }
    public void setWidth(int width){
    this.width=width;
    }
    public void setLength(int length){
    this.length=length;
    }
   public int getArea(){
    return (width*length);
   }
      public int getPerimeter(){
    return 2*(width+length);
   }


    
}

