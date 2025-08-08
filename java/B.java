class A
{
 public static void main (String args[])
   {
     System.out.println("a is executed");
     System.out.println("a is executed");

      B b=new B();
      System.out.println("a is executed");


   }

}


class B
{
 public static void main (String args[])
   {
   public  B{

     System.out.println("b is executed");
    }

      C c=new C();
   }

}


class C
{
 public static void main (String args[])
   {
    public C {
     System.out.println("c is executed");
     }
   }

}


