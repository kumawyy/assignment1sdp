public class Main {
    public static void main(String[] args) {
        OnlineCourse javaCourse = new OnlineCourse.CourseBuilder()
                .setTitle("Java Programming")
                .setTeacher("Muratov Aslan")
                .setDuration(8)
                .setCertificate("Yes")
                .setPrice(300000)
                .build();

        System.out.println(javaCourse);

    }
}
