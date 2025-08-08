class loading
{
  public void show(int a, int b)
     {

       System.out.println(a+b);

     }

   public void show(int a ,int b, int c)
     {

       System.out.println(a+b+c);
 


     }

public static void main(String args[])
   {

    loading obj =new loading();
    obj.show(10,23);
    obj.show(10,23,34);



   }





}







