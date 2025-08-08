class A
  {
    public void show()
      {
        System.out.println("the show method is excuted");
      

      }
  
  }
class B extends A
   {
    public void demo()
      {
         System.out.println("the demo method is excuted");
      

       }
    
    }

class  C extends A 
    {
      public void run()
        {
          
           System.out.println("the run method is excuted");

        }
     
     }

class hireacle 
  {
    public static void main(String args[])
      {
        A obj = new A();
        B obj1 = new B();
        C obj2 =new C();
        obj.show();
        obj1.demo();
        obj1.show();
        obj2.run();
        obj2.show();
      }

   }





  


