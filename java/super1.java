class A 
{

int l=23;
}
class B extends A
{
int l=58;
 public void show()
   {
     int l=78;
    System.out.println(l);
    System.out.println(this.l);
    System.out.println(super.l);


  
   }
 }
class super1
{
public static void main(String args[])
  {
   B obj=new B();
   obj.show();
              

  }

}





