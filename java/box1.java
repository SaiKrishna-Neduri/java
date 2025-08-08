class box
{
 int l, b, h ;
     public box()
        {
        l=10;
        b=20;
        h=30;
       

        }
public void area()
     {
    
     System.out.println(l*b);

     }
public  void volume()
     {
    
     System.out.println(l*b*h);

     }
}
class box1
{
  public static void main(String args[])
     {
       box b=new box();
       b.area();
       b.volume();
       


    }
  
}