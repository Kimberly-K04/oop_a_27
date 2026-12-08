package week2_classes_objects;

public class Main {
   public static void main(String[] args){
        Student student1 = new Student("Dan", "ICS", "dan@gmail",1);
        // student1.getDetails();
        // Student student2 = new Student();
        // Student student3 = new Student();

        // System.out.println(Student.name);
        // System.out.println(Student.course);

        // System.out.println(student1.name);
        System.out.println(student1.getName());
        student1.setName("Joyce");
        System.out.println(student1.getName());


        // System.out.println(student1.course);
        System.out.println(student1.getCourse());
        
        // System.out.println(student1.email);
        System.out.println(student1.getEmail());
        
        // System.out.println(student1.ID);
    } 


    public void getName(){

    }

}
