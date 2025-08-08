interface audi
  {
    public void show()
    public void demo()
    public void run()
  }

class benz implements audi
{
  @override
    public void show()
       {
         System.out.println(" audi 4 wheeler");
      }
       @override
   public void demo()

     { 
         System.out.println("audi super fast");
      }
 

         @override
   public void run()

     { 
         System.out.println("audi most costly");
      }

}
 

class shift implements audi
{
  @override
    public void show()
       {
         System.out.println(" shift 4 wheeler");
      }
       @override
   public void demo()

     { 
         System.out.println(" shift super fast");
      }
 

         @override
   public void run()

     { 
         System.out.println(" shift most costly");
      }

}
 
class ride
      {
        public static void main(String args[])
         { 
           benz obj=new benz();
           obj.show();
           obj.demo();
           obj.run();
         }
  }

          
           

 

