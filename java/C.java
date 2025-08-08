interface A 
 { 
   void show();
  
  }
interface B extends A
  {
    void demo();
  }
class C implements B
   {
    public void show()
      {
        System.out.println("show method");
     
      }

      public void demo()
        {
        System.out.println("show method");
       }
   public static void main (String args[])
       {
        C obj= new C();
        obj.show();
        obj.demo();
  
        }
     }