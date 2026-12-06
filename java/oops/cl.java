package oops;

public class cl {
    public static void ain(String[]args){
       
      student var2 = new student();

      var2.nae = "bharti";
      var2.age = 23;
      var2.roll = 2;
      var2.college = "ies college of technoloy";
        
    }
}

class student{
    String nae;
    int  age;
    int  roll;
    String college;
 
      void attendencearked() {
      System.out.println("attendencearked by" + this.nae);
   }

   void print() {
      System.out.println(this.nae + "," + this.age + "," + this.roll + "," + this.college);
   }
}

    
