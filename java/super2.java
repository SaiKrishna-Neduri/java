class A 
{
 public void show()
   {
    System.out.println("show1 is excuted");
   }
}
class B extends A
{

 public void show()
   {
     
    System.out.println("show method is excuted");

  


  
   }
  public void run()
    {

     show();
     super.show();
    }

 }
class super2
{
public static void main(String args[])
  {
   B obj=new B();
   obj.run();
              

  }
}

