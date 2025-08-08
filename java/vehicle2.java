class vehicle
{ 
    int speed=60;
    int fuelcapacity=9;
  public void show( )
     {
              System.out.println(speed);
		System.out.println(fuelcapacity);

    }
 
}

class car extends vehicle
{
  int noofdoors=4;
 public void demo()
  {
    System.out.println(noofdoors);

  }





}

class vehicle2
{
 public static void main(String args[])
   {
    vehicle v = new vehicle();
    car c = new car();

     c.demo();
     c.show( );
     v.show( );
   }




}