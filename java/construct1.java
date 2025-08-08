class construct
{
   int l,b,h;
   public construct(int a,int d ,int c)
     {
      l=a;
      b=d;
      h=c; 
      
      
      
      



    }
public void area()
   {
   System.out.println(l*b);
   }
public void volume()
   {
    System.out.println(l*b*h);
   }

}


class construct1
    {
     public static void main(String args[])

        {

          construct obj =new construct(23,10,30);
          obj.area();
          obj.volume();


        }
  

}

