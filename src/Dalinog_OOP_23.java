public class Dalinog_OOP_23 {
    public static void main(String[] args) {
        Course c1 = new Course("Algorithms", "Dr. Reyes", 3);
        OnlineCourse oc1 = new OnlineCourse("Data Structures", "Prof. Cruz", 4, "Udemy", 45);

        c1.displayDetails();
        System.out.println();

        oc1.displayDetails();
        System.out.println("Eligible for certificate (threshold 40 hrs)? " + oc1.isEligibleForCertificate(40));
        System.out.println("Eligible for certificate (threshold 50 hrs)? " + oc1.isEligibleForCertificate(50));
    }
}

class Course {
    private String courseName;
    private String instructor;
    private int credits;

    public Course(String courseName, String instructor, int credits) {
        this.courseName = courseName == null ? "" : courseName;
        this.instructor = instructor == null ? "" : instructor;
        this.credits = Math.max(0, credits);
    }

    public String getCourseName() { return courseName; }
    public String getInstructor() { return instructor; }
    public int getCredits() { return credits; }

    public void setCourseName(String courseName) { this.courseName = courseName == null ? "" : courseName; }
    public void setInstructor(String instructor) { this.instructor = instructor == null ? "" : instructor; }
    public void setCredits(int credits) { this.credits = Math.max(0, credits); }

    public void displayDetails() {
        System.out.printf("Course: %s%nInstructor: %s%nCredits: %d%n", courseName, instructor, credits);
    }

    @Override
    public String toString() {
        return String.format("%s by %s (%d credits)", courseName, instructor, credits);
    }
}

class OnlineCourse extends Course {
    private String platform;
    private int durationHours;

    public OnlineCourse(String courseName, String instructor, int credits, String platform, int durationHours) {
        super(courseName, instructor, credits);
        this.platform = platform == null ? "" : platform;
        this.durationHours = Math.max(0, durationHours);
    }

    public String getPlatform() { return platform; }
    public int getDurationHours() { return durationHours; }

    public void setPlatform(String platform) { this.platform = platform == null ? "" : platform; }
    public void setDurationHours(int durationHours) { this.durationHours = Math.max(0, durationHours); }

    
    public boolean isEligibleForCertificate(int requiredHours) {
        return durationHours >= Math.max(0, requiredHours);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.printf("Platform: %s%nDuration: %d hours%n", platform, durationHours);
    }

    @Override
    public String toString() {
        return String.format("%s on %s - %d hrs", super.toString(), platform, durationHours);
    }
}
