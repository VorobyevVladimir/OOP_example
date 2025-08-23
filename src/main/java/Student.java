public class Student extends Human implements studentAction, Cloneable{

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

    @Override
    public void study(){
        System.out.println(this.name + " is studying");
    }

    //toString
    @Override
    public String toString(){
        return "name: " +  this.name + "\n" + "age: " + this.age + "\n" + "gpa: " +this.gpa + "\n" + "Is enrolled: " +  this.isEnrolled;
    }

    //clone
    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
