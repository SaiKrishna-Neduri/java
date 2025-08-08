class Stringid
 {
  public static void main(String args[])
     {
      String a = "krishna" ;
      String b = new String("krishna");
      String c = new String("krishna");
      String d = "krishna" ;
        c=d;

      System.out.println(a==b);
      System.out.println(a==c);
      System.out.println(a==d);
      System.out.println(b==c);
      System.out.println(b==d);
      System.out.println(c==d);

     }

 }