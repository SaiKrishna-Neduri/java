class  A
    {
     public void show()
       {
         System.out.println("power star");
       }
     
    }
 
class B extends A
   {
    public void demo()
       {
          System.out.println("global star");

       }
    
   }
class C extends A
    {
      public void run()
         {
          
            System.out.println("rebal star");

         }
     
      }

class D extends A

     {
       public void hello()
         {
           System.out.println("icon star");

         }
     }
class hybrid
  {
    public static void main( String args[])
       {
         A obj = new A();

         B obj1 = new B();
         C obj2 = new C();
         D obj3 = new D();
         
         obj.show();
         obj1.demo();
         obj1.show();
         obj2.run();
         obj2.show();
         obj3.hello();
         obj3.show();
         
         
        

        }

   }

