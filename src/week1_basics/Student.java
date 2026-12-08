package week1_basics;

public class Student {

    String name;


    Student(){  // no parameters
    }
    Student(String m, int n){
    }
    Student(int n, String m){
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
