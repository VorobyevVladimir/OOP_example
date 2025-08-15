public class Student extends Human{

    private double gpa;
    private boolean isEnrolled;

    // constructors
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

    //getter and setter
    String getName(){
        return this.name;
    }

    void setName(String name){
        this.name = name;
    }

    int getAge(){
        return this.age;
    }

    void setAge(int age){
        this.age = age;
    }

    double getGpa(){
        return this.gpa;
    }

    void setGpa(double gpa){
        this.gpa = gpa;
    }

    boolean isEnrolled(){
        return this.isEnrolled;
    }

    void setEnrolled(boolean isEnrolled){
        this.isEnrolled = isEnrolled;
    }

    //usual method
    void study(){
        System.out.println(this.name + " is studying");
    }

    //toString
    @Override
    public String toString(){
        return this.name + " " + this.age + " " + this.gpa + " " + this.isEnrolled;
    }
}
