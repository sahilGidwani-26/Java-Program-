package stringMethod;

public class studentDetails {
    String studentName;
    int age;
    String rollNo;
    String courseName;

    public studentDetails(String studentName, int age , String rollNo , String courseName ) {
        this.age= age;
        this.studentName = studentName;
        this.rollNo = rollNo;
        this.courseName = courseName;
    }

    @Override
    public String toString() {
        return "Student Detail {name:"+studentName+", age:"+age+", roll number"+rollNo+",  course"+courseName+"}";

    }

    public static void main(String[] args) {
        studentDetails stu = new studentDetails("sahil", 21,"115" ,"computer science");
        System.out.println(stu);
    }
}
