class overload1
 {
  public static void run(int a , int b)
    {
     System.out.println(a+b);
   
    }

     public static void run(int a , int b, int c)
    {
     System.out.println(a+b+c);
   
    }

  public static void main(String args[])
    {
           overload1.run(12,34);
      overload1.run(10,24,67);


    }



 }