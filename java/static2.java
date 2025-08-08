class student
 {
  public static String clgname="Anu";
  public static void course()
    {
     System.out.println("jfs");
    }
 
   public void result()
     {

      System.out.println("passed");

     }
 static
    {
     
    System.out.println("static block is excuted");

    }




 }

class static2
 {
  public static void main(String args[])
   {
     System.out.println(student.clgname);
      student.course();
        
    student s= new student();
     s.result();


   }

 }

