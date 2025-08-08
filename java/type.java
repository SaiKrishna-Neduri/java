class type
    {
    
     public void show(String uname ,int id)
       {

        System.out.println("your name is" +uname + "your id is"+id);
 
       }

        public void show(String uname ,int id ,double result)
       {

        System.out.println("your name is"+ uname + "your id is" + id + "your percentage is" +result);
 
       }
    
 public static void main(String args[])
    {
     type obj = new type();
     obj.show("sai",1234);
     obj.show("sai",1234,76.12); 

    }
}
       