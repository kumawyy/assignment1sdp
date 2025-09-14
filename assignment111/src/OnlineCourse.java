public class OnlineCourse {
    private String title;
    private String instructor;
    private int duration;
    private String certificate;
    private int price;

    private OnlineCourse(CourseBuilder builder) {
        this.title = builder.title;
        this.instructor = builder.instructor;
        this.duration = builder.duration;
        this.certificate = builder.certificate;
        this.price = builder.price;
    }

    @Override
    public String toString() {
        return "OnlineCourse: " + title +
                " , Teacher: " + instructor +
                " , Duration: " + duration + " weeks" +
                " , Certificate: " + certificate +
                " , Price: T" + price;
    }

    public static class CourseBuilder {
        private String title;
        private String instructor;
        private int duration;
        private String certificate;
        private int price;

        public CourseBuilder setTitle(String title) {
            this.title = title;
            return this;
        }

        public CourseBuilder setTeacher(String teacher) {
            this.instructor = teacher;
            return this;
        }

        public CourseBuilder setDuration(int duration) {
            this.duration = duration;
            return this;
        }

        public CourseBuilder setCertificate(String certificate) {
            this.certificate = certificate;
            return this;
        }

        public CourseBuilder setPrice(int price) {
            this.price = price;
            return this;
        }

        public OnlineCourse build() {
            return new OnlineCourse(this);
        }
    }
}
