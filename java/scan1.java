import java.util.Scanner;
class scan1 
  {
    public static void main(String args[])
      {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("enter uname");
                   String uname =sc.nexLine();
       
        System.out.println("enter eid");
                  int eid = sc.nextInt();

        System.out.println("is married");
                 boolean ismarried = sc.nextBoolean();
  
       System.out.println("enter salary");
               double salary= sc.nextDouble();
    
       System.out.println("enter character");
                   char ch =sc.next().charAt(1);


        System.out.println( uname +"\t"+eid +"\t"+ ismarried +"\t"+ salary +"\t" + ch);
    
      }

}
   
        