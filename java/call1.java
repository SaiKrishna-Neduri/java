class call
{
  public void sum(int a ,int b)
  {
    int add=a+b;
    System.out.println("sum of the values"+add);
   }
  public void fb(String userid ,int passwd)
   {

    System.out.println("loggin is successfully");
   }
  public void tm(int facc, int tacc, int acc)

  {
   System.out.println("money transfer is successfully");

  }

}
class call1
  {
   public static void main(String args[])
   {
    call obj = new call();    
    obj.sum(3,4);
    obj.fb("sai",1234);
    obj.tm(1234,4567,500);
   }





}