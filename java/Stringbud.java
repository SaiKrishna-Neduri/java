class Stringbud
{
  public static void main(String args[])
    {
      String x = new String("Mahesh");
      String y = new String("Mahesh");
        
      System.out.println(x==y);
      System.out.println(x.equals(y));
     
     StringBuffer a = new StringBuffer("sai");
      StringBuffer b = new StringBuffer("sai");
     
       System.out.println(a==b);
      System.out.println(a.equals(b));
StringBuilder a1 = new StringBuilder("sai");
      StringBuilder b1 = new StringBuilder("sai");

 System.out.println(a1==b1);
      System.out.println(a1.equals(b1));


    }


}
