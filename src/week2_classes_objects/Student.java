package week2_classes_objects;

public class Student {
    private String name;
    private String course;
    private String email;
    int ID;
    Student(String name, String course, String email, int ID){
        this.name = name;
        this.course = course;
        this.email = email;
        // this.ID = ID;
        confirmID(ID);
    }

    void confirmID(int ID){
        if(ID == 123){
            this.ID = ID;
            System.out.println("Correct ID");
        } else {
            System.out.println("Wrong ID");
        }
    }

    String getName(){
        return this.name;
    }
    void setName(String name){
        this.name = name;
    }
    String getCourse(){
        return this.course;
    }
    String getEmail(){
        return this.email;
    }

    void getDetails(){
        System.out.println(this.name);
        System.out.println(this.course);
        System.out.println(email);
        System.out.println(ID);
    }

     
}
