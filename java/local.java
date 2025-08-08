class local
{
  int a=12;
    public void show()
      {
       int b=34;
          
       System.out.println(b);
       System.out.println(a);
       }
   public void hello()
     {
      System.out.println(a);
     }

   public static void main(String args[])
    {
     local obj=new local();
     obj.show();
     obj.hello();
    }



}