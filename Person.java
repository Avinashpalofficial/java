public class Person {
    String name;

    public Person(String name) {
        this.name = name;
    }
}

class Student extends Person {

    String subject;

    public Student(String subject) {
        super("Avinash"); // calls Person(String name)
        this.subject = subject;
    }
}

class Extreme {
    public static void main(String[] args) {
        Student s1 = new Student("Computer Science");

        System.out.println(s1.name);
        System.out.println(s1.subject);
    }
}