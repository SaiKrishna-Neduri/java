interface A
  {
    void show();
    void demo();
  }
class B implements A
  {
   public void show()
     {

       System.out.println("show method");
      
     }

   public void demo()
     {

       System.out.println("demo method");
      
     }

  }

class interface1
    {
      public static void main(String args[])
         {
          B obj = new B();
          obj.show();
          obj.demo();

          }

   }

