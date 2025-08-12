
public class Main {
    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student("Patrick",  true);
        Student student3 = new Student("Spongebob", 20 , 3.2 , true);

        Student[] group = {student1, student2, student3};

        student3.study();
        System.out.println(student3);

    }
}
