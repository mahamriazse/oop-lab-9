interface RecordedCourse {
    void playVideo();
}

interface LiveCourse {
    void playVideo();
}

abstract class course {
    abstract void startCourse();
}

class HybridCourse extends course implements RecordedCourse, LiveCourse {

    @Override
    public void startCourse() {
        System.out.println("Hybrid course started");
    }

    @Override
    public void playVideo() {
        System.out.println("Playing recorded + live session");
    }
}