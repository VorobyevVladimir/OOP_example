import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner  scanner = new Scanner(System.in);
        Student student1 = new Student();
        Student student2 = new Student("Alex",  true);
        Student student3 = new Student("Ivan", 18 , 3.2 , true);
        Teacher teacher = new Teacher("Niko" , 25 , 3);
        Human human;
        Student student4 = cloneStudent(student3);
        student4.setName("Akane");

        Student[] students = {student1, student2, student3};
        Human[] group = {student3 , teacher};

        System.out.print("Who you are(1 = student, 2 = teacher): ");
        int choice = scanner.nextInt();

        if (choice == 1){
            human = new Student();
        }
        else if(choice == 2){
            human = new Teacher();
        }









        System.out.println(student4);

        scanner.close();
    }

    public static Student cloneStudent(Student student) {

        Student studentClone = null;

        try {
            studentClone = (Student) student.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }

        return studentClone;
    }



}
