package Q5;

public class Main {
    public static void main(String[] args) {


        Lecturer lec = new Lecturer();
        lec.setLecturerName("Dr. Kesavan Selvarajah");
        lec.setCourseTeaching("Object-Oriented Programming");


        Course oopCourse = new Course();
        oopCourse.setCourseName("Object-Oriented Programming");
        oopCourse.setCourseCode("CTEC 22043");
        oopCourse.setLecturer(lec);


        Student student = new Student();
        student.setStudentName("Kavidu");
        student.setDegreeName("Bachelor of Information and Communication Technology (BICT)");
        student.setCourseFollowing("CTEC 22043");


        System.out.println("--- University Registration System ---");
        System.out.println("Student: " + student.getStudentName() + " | Degree: " + student.getDegreeName());
        System.out.println("Enrolled Course: " + oopCourse.getCourseName() + " (" + oopCourse.getCourseCode() + ")");
        System.out.println("Lecturer in Charge: " + oopCourse.getLecturer().getLecturerName());
    }
}