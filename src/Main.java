import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        List<Course> courses = new ArrayList<>();
        List<Grade> grades = new ArrayList<>();

        // 1. Buat 3 Student objects
        try {
            Student s1 = new Student("John Doe", "Teknik Informatika", 2021);
            Student s2 = new Student("Jane Smith", "Sistem Informasi", 2022);
            Student s3 = new Student(); // default
            s3.setStudentName("Bob Wilson");
            s3.setMajor("Teknik Informatika");
            s3.setEnrollmentYear(2020);
            students.add(s1);
            students.add(s2);
            students.add(s3);
            System.out.println("=== REGISTRASI MAHASISWA ===");
            System.out.println("✓ Mahasiswa berhasil ditambahkan: " + s1.getStudentId() + " - " + s1.getStudentName());
            System.out.println("✓ Mahasiswa berhasil ditambahkan: " + s2.getStudentId() + " - " + s2.getStudentName());
            System.out.println("✓ Mahasiswa berhasil ditambahkan: " + s3.getStudentId() + " - " + s3.getStudentName());
            System.out.println();
        } catch (IllegalArgumentException e) {
            System.out.println("Error registrasi mahasiswa: " + e.getMessage());
        }
        try {
            Course c1 = new Course("CS101", "Pemrograman Dasar", 3, "Pak Budi");
            Course c2 = new Course("CS102", "Struktur Data", 4, "Bu Ani");
            Course c3 = new Course("MTK201", "Kalkulus II", 3, "Pak Joko");
            Course c4 = new Course("ENG101", "English for IT", 2, "Miss Linda");
            courses.add(c1);
            courses.add(c2);
            courses.add(c3);
            courses.add(c4);
            System.out.println("=== REGISTRASI MATA KULIAH ===");
            System.out.println("✓ Mata kuliah berhasil ditambahkan: " + c1.getCourseCode() + " - " + c1.getCourseName());
            System.out.println("✓ Mata kuliah berhasil ditambahkan: " + c2.getCourseCode() + " - " + c2.getCourseName());
            System.out.println("✓ Mata kuliah berhasil ditambahkan: " + c3.getCourseCode() + " - " + c3.getCourseName());
            System.out.println("✓ Mata kuliah berhasil ditambahkan: " + c4.getCourseCode() + " - " + c4.getCourseName());
            System.out.println();
        } catch (IllegalArgumentException e) {
            System.out.println("Error registrasi mata kuliah: " + e.getMessage());
        }
        try {
            // find students & courses by index
            Student s1 = students.get(0);
            Student s2 = students.get(1);
            Student s3 = students.get(2);
            Course c1 = courses.get(0);
            Course c2 = courses.get(1);
            Course c3 = courses.get(2);
            Course c4 = courses.get(3);

            grades.add(new Grade(s1, c1, 85));
            System.out.println("Nilai berhasil diinput: " + s1.getStudentName() + " - " + c1.getCourseName() + ": 85 (A)");
            grades.add(new Grade(s1, c2, 78));
            System.out.println("Nilai berhasil diinput: " + s1.getStudentName() + " - " + c2.getCourseName() + ": 78 (B+)");
            grades.add(new Grade(s2, c1, 92));
            System.out.println("Nilai berhasil diinput: " + s2.getStudentName() + " - " + c1.getCourseName() + ": 92 (A)");
            grades.add(new Grade(s2, c4, 88));
            System.out.println("Nilai berhasil diinput: " + s2.getStudentId() + " - " + c4.getCourseName() + ": 88 (A)");
            grades.add(new Grade(s3, c3, 65));
            System.out.println("Nilai berhasil diinput: " + s3.getStudentName() + " - " + c3.getCourseName() + ": 65 (B-)");
            grades.add(new Grade(s3, c1, 70));
            System.out.println("Nilai berhasil diinput: " + s3.getStudentName() + " - " + c1.getCourseName() + ": 70 (B)");
            System.out.println();
        } catch (IllegalArgumentException e) {
            System.out.println("Error input nilai: " + e.getMessage());
        }
        try {
            Student edit = students.get(0);
            edit.setMajor("Teknik Informatika");
            System.out.println("DEMONSTRASI ");
            System.out.println("Ubah jurusan " + edit.getStudentId() + " menjadi: " + edit.getMajor());
            System.out.println();
        } catch (Exception e) {
            System.out.println("Error demonstrasi encapsulation: " + e.getMessage());
        }
        System.out.println("Total Mahasiswa Terdaftar: " + Student.getTotalStudents());
        System.out.println("Total Mata Kuliah Tersedia: " + Course.getTotalCourses());
        System.out.println();

        // 6. Test validasi: coba input invalid
        System.out.println(" TEST VALIDASI ");
        try {
            new Student("", "IT", 2023);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Course("", "Nama", 5, "Dosen");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Grade(students.get(0), courses.get(0), 120);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();

        System.out.println("=============");
        System.out.println("DAFTAR MAHASISWA");
        System.out.println("============");
        for (Student s : students) {
            s.displayInfo();
        }
        System.out.println("===================================");
        System.out.println("Total Mahasiswa: " + students.size());
        System.out.println();

        System.out.println("===================================");
        System.out.println("DAFTAR MATA KULIAH");
        System.out.println("====================================");
        for (Course c : courses) {
            c.displayCourseInfo();
        }
        System.out.println("=====================================");
        System.out.println("Total Mata Kuliah: " + courses.size());
        System.out.println();

        System.out.println("==================================");
        System.out.println("DAFTAR NILAI MAHASISWA");
        System.out.println("=====================================");
        for (Grade g : grades) {
            g.displayGrade();
        }
        System.out.println("================================");
        Map<String, List<Grade>> map = new HashMap<>();
        for (Grade g : grades) {
            map.computeIfAbsent(g.getStudent().getStudentId(), k -> new ArrayList<>()).add(g);
        }
        for (Student s : students) {
            List<Grade> sg = map.get(s.getStudentId());
            if (sg == null || sg.isEmpty()) {
                s.updateGPA(0.0);
                continue;
            }
            double totalPoints = 0.0;
            int totalCredits = 0;
            for (Grade gr : sg) {
                int cr = gr.getCourse().getCredits();
                totalPoints += gr.getGradePoint() * cr;
                totalCredits += cr;
            }
            double gpa = totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
            // round to 2 decimals
            gpa = Math.round(gpa * 100.0) / 100.0;
            s.updateGPA(gpa);
        }

        System.out.println("============================================");
        System.out.println("DAFTAR MAHASISWA (Setelah Perhitungan GPA)");
        System.out.println("=========================================");
        for (Student s : students) {
            s.displayInfo();
        }
        Student top = students.stream().max(Comparator.comparingDouble(Student::getGpa)).orElse(null);
        System.out.println("=======================================");
        System.out.println("STATISTIK SISTEM");
        System.out.println("=========================================");
        if (top != null) {
            System.out.printf("Mahasiswa dengan GPA Tertinggi: %s (%.2f)%n", top.getStudentName(), top.getGpa());
        } else {
            System.out.println("Mahasiswa dengan GPA Tertinggi: -");
        }
        System.out.println("Total Mahasiswa Terdaftar: " + students.size());
        System.out.println("Total Mata Kuliah Tersedia: " + courses.size());
        System.out.println("=====================================");
    }
}
