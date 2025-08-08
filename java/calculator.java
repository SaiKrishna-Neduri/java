class calculator
{
 public void add(int a ,int b)
    {
    int  add = a+b;
   
     System.out.println(add);
   }
 
 public void add(double a,double b,double c)
    {
     
     System.out.println(a+b+c);

     }
public void add(String a,String b)
  {
     System.out.println(a+b);


   }
public static void main(String args[])
   {
    calculator c = new calculator();
    c.add(3,5);
    c.add(5467879.56,345667.890,3254565.789);
    c.add("sai","babi");

     



   }






}