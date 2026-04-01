package classAndObject;

public class courses {
    static int maxCapacity = 100;
    String courseName;
    int enrollment;

    String [] enrolled = new String[maxCapacity];

    static void setMaxCapacity(int maxCapacity){
        courses.maxCapacity = maxCapacity;

    }
    void enrolledStudent(String studentName){
        enrolled[enrollment] = studentName;
        enrollment++;
    }
    void unenrolledStudent(String studenName){
        System.out.println("student name removed");
        enrollment--;
    }

}
