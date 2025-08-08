abstract class main
{
   public abstract void Tm();
   public abstract void show();
   public void run()

    {

     System.out.println("run method");

    }
 }

class main1 extends main 
  {
   public void Tm()
    {
    System.out.println("transfer method");
 
    }

     public void show()
    {
    System.out.println("show method");
 
    }


  }

class abstract1
  {
    public static void main(String args[])
      {
        main1 m = new main1();
        m.Tm();
        m.show();

        m.run();

      }



 }

