class shift
   {
     public void show()
       {
         System.out.println("4 seater");

         System.out.println("diesel engine");


       }
   
   }
class audi extends shift
    {
     public void demo()
       {
        System.out.println("luxury car");

        System.out.println("most costly");



       
       }

     }

class car
    {
      public static void main(String args[])
         {
    
            shift obj=new shift();
            audi obj1 = new audi();
            obj.show();
            obj1.demo();
            obj1.show();


         }

     }
     





    