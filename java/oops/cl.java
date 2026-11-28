package oops;

public class cl {
    public static void main(String[]args){
       
      student var2 = new student();

      var2.name = "bharti";
      var2.age = 23;
      var2.roll = 2;
      var2.college = "ies college of technoloy";
        
    }
}

class student{
    String name;
    int  age;
    int  roll;
    String college;
 
      void attendencemarked() {
      System.out.println("attendencemarked by" + this.name);
   }

   void print() {
      System.out.println(this.name + "," + this.age + "," + this.roll + "," + this.college);
   }
}

    
