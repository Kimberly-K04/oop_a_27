package week1_basics;

public class Student {

    String name;
    int age;

    Student(){  // no parameters
    }
    Student(String m, int n){
        this.name = m;
        this.age = n;
    }
    Student(int n, String m){
        this.age = n;
        this.name = m;
    }

    // void getRsults(){

    // }
    // void getRsults(int value){
        
    // }
    // void getRsults(String value){

    // }



    public static void main(String[] args){
        Student student = new Student();
        Student std2 = new Student("Python",25);
        Student std3 = new Student(25, "Kotlin");
    }
    
}
