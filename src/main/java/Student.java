public class Student extends Human{

    double gpa;
    boolean isEnrolled;

    Student(){

    }


    Student(String name, boolean isEnrolled){
        this.name = name;
        this.isEnrolled = isEnrolled;
    }

    Student(String name, int age , double gpa, boolean isEnrolled){
        super(name, age);
        this.gpa = gpa;
        this.isEnrolled = isEnrolled;
    }

    void study(){
        System.out.println(this.name + " is studying");
    }

    @Override
    public String toString(){
        return this.name + " " + this.age + " " + this.gpa + " " + this.isEnrolled;
    }
}
