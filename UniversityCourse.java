interface Assignment {
    void doAssignment();
}

interface Quiz {
    void takeQuiz();
}

 abstract class Course {
    abstract void start();
}

 class UniversityCourse extends Course implements Assignment, Quiz {

    public void start() {
        System.out.println("Course started");
    }

    public void doAssignment() {
        System.out.println("Assignment submitted");
    }

    public void takeQuiz() {
        System.out.println("Quiz attempted");
    }

    void guestLecture() {
        System.out.println("Guest instructor assigned (one-time)");
    }
}