class sample
   {
    public final void result()
     {
       int a = 10;
      System.out.println(a);
      System.out.println("passed");
     }

   }

class B extends sample
   {
    public void result()
     {
      
      System.out.println("failed");
     }

   }

class final1 
 {
   public static void main(String args[])
     {
      B obj = new B();
      obj.result(); 
      
      

     }


 }
