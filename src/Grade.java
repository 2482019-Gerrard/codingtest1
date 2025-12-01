public class Grade {
    private Student student;
    private Course course;
    private double score;
    private String letterGrade;

    public Grade(Student student, Course course, double score) {
        setStudent(student);
        setCourse(course);
        setScore(score);
        calculateLetterGrade();
    }

    public void calculateLetterGrade() {
        if (score >= 85 && score <= 100) letterGrade = "A";
        else if (score >= 80) letterGrade = "A-";
        else if (score >= 75) letterGrade = "B+";
        else if (score >= 70) letterGrade = "B";
        else if (score >= 65) letterGrade = "B-";
        else if (score >= 60) letterGrade = "C+";
        else if (score >= 55) letterGrade = "C";
        else if (score >= 50) letterGrade = "D";
        else letterGrade = "E";
    }

    public double getGradePoint() {
        switch (letterGrade) {
            case "A": return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B": return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C": return 2.0;
            case "D": return 1.0;
            default: return 0.0;
        }
    }

    public void displayGrade() {
        System.out.println("Mahasiswa : " + student.getStudentName()+ " (" + student.getStudentId() + ")");
        System.out.println("Mata Kuliah : " + course.getCourseName() + " (" + course.getCourseCode() + ")");
        System.out.printf("Nilai : %.0f | Grade: %s | Point: %.1f | Status: %s%n",
                score, letterGrade, getGradePoint(), isPassing() ? "LULUS ✓" : "TIDAK LULUS ✗");
        System.out.println("--------------------------------------------");
    }

    public boolean isPassing() {
        return score >= 55;
    }

    // Getters & Setters with validations
    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        if (student == null) throw new IllegalArgumentException("Student tidak boleh null");
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        if (course == null) throw new IllegalArgumentException("Course tidak boleh null");
        this.course = course;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        if (score < 0 || score > 100) throw new IllegalArgumentException("Score harus antara 0-100");
        this.score = score;
    }

    public String getLetterGrade() {
        return letterGrade;
    }

    public void setLetterGrade(String letterGrade) {
        this.letterGrade = letterGrade;
    }
}
