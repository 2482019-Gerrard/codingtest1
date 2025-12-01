public class Student {
    private String studentId;
    private String studentName;
    private String major;
    private int enrollmentYear;
    private double gpa;

    private static int totalStudents = 0;
    public Student() {
        totalStudents++;
        this.studentId = "STD" + String.format("%03d", totalStudents);
        this.studentName = "Unknown";
        this.major = "Unknown";
        this.enrollmentYear = 2020;
        this.gpa = 0.0;
    }
    public Student(String name, String major, int enrollmentYear) {
        totalStudents++;
        this.studentId = "STD" + String.format("%03d", totalStudents);
        setStudentName(name);
        setMajor(major);
        setEnrollmentYear(enrollmentYear);
        this.gpa = 0.0;
    }
    public void displayInfo() {
        System.out.println("ID Mahasiswa : " + studentId);
        System.out.println("Nama         : " + studentName);
        System.out.println("Jurusan      : " + major);
        System.out.println("Tahun Masuk  : " + enrollmentYear);
        System.out.println("GPA          : " + gpa);
    }
    public void updateGPA(double newGPA) {
        if (newGPA < 0 || newGPA > 4.0) {
            System.out.println("GPA harus 0.0 - 4.0!");
            return;
        }
        this.gpa = newGPA;
    }
    public String getStudentId() {
        return studentId;
    }
    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("Nama tidak boleh kosong!");
            return;
        }
        this.studentName = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        if (major == null || major.isEmpty()) {
            System.out.println("Jurusan tidak boleh kosong!");
            return;
        }
        this.major = major;
    }

    public int getEnrollmentYear() {
        return enrollmentYear;
    }

    public void setEnrollmentYear(int year) {
        if (year < 2015 || year > 2025) {
            System.out.println("Tahun masuk 2015–2025!");
            return;
        }
        this.enrollmentYear = year;
    }

    public double getGpa() {
        return gpa;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}

