public class an {
    public static void ain(String[]args){
       
      student s1 = new student();
      s1.nae="ankit";
      s1.age=29;
      s1.roll=4;
      s1.college="ies college of technology";

      s1.ankit();
               
      
    }
}

class student{
    String nae;
    int  age;
    int  roll;
    String college;

    // student(String n,int a ,int r,String c){
    //     nae=n;
    //     age=r;
    //     roll=a;
    //     college=c;
    // }

    void ankit(){
        System.out.println(nae+","+age+","+roll+","+college);
    }


}


