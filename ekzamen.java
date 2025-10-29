
public class ekzamen {
    public static void main(String[] args) {
        Student s1 = new Student("Bilal", 18,"BILGISAYAR", 100);
        Student s2 = new Student("Aynazik", 17,"BILGISAYAR", 98);
        Student s3 = new Student("Gulbayra", 18,"BILGISAYAR", 82);

        Group group = new Group("BILGISAYAR", 3);
        group.addStudent(s1, 0);
        group.addStudent(s2, 1);
        group.addStudent(s3, 2);

        System.out.println("GRUPPANIN STUDENTTERI:");
        group.printStudents();

        Service service = new Service();
        double average = service.calculateAverage(group);
        System.out.println("GRUPPANIN ORTALAMASI: " + average);

        StudentManager manager = new StudentManager();
        System.out.println("MYKTY STUDENTTER (балл >= 90):");
        manager.printBestStudents(group, 90);
    }
}

class Student {
    String name;
    int age;
    String major;
    int grade;


    public Student(String name, int age,String major,int grade) {
        this.name = name;
        this.age = age;
        this.major = major;
        this.grade = grade;
    }

    public String toString() {
        return name + " | Возраст: " + age + "| Специальность: " + major + " | Балл: " + grade;
    }
}

class Group {
    String name;
    Student[] students;

    public Group(String name, int size) {
        this.name = name;
        this.students = new Student[size];
    }

    public void addStudent(Student student, int index) {
        students[index] = student;
    }

    public Student[] getStudents() {
        return students;
    }

    public void printStudents() {
        for (Student s : students) {
            System.out.println(s);
        }
    }
}

class Service {
    public double calculateAverage(Group group) {
        Student[] students = group.getStudents();
        double total = 0;
        for (Student s : students) {
            total += s.grade;
        }
        return total / students.length;
    }
}

class StudentManager {
    public void printBestStudents(Group group, double minGrade) {
        for (Student s : group.getStudents()) {
            if (s.grade >= minGrade) {
                System.out.println(s);
            }
        }
    }
}