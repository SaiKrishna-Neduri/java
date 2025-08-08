class student
{
  int sid=21;
  String scourse="java";
  public void result()
  {

   System.out.println("passed");

  }
  public void course()
  {

   System.out.println("the course of the student is");
  }
}

class Back
{
 public static void main(String args[])
  {
    student obj=new student();
      System.out.println(obj.sid);
       System.out.println(obj.scourse);
       

    obj.result();
    obj.course();
     

     
  }


  }






