class A 
 { 
   public void show()
    {  
     System.out.println("pavan kalyan");
    
    }
}
class B extends A
  {
   public void run()
      {
        System.out.println("ram charan");

       }
   
   }

class inheritan 
 {
   public static void main(String args[])
     {
       A obj =new A();
       B obj1=new B();
       
       obj.show();
       obj1.run();
        obj1.show();
      }
  
  }










 