public class Teacher extends Human {

    private int experience;

    //constructors
    Teacher(){

    }

    Teacher(String name ,int age,int experience){
        super(name, age);
        this.experience = experience;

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

    int getExperience(){
        return this.experience;
    }

    void setExperience(int experience){
        this.experience = experience;
    }

    //toString
    @Override
    public String toString(){
        return "name: " + this.name + "\n " + " age: " + this.age + "\n" + "experience: " +this.experience;
    }

}
