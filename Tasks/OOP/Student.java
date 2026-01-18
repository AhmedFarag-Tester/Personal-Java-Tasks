package OOP;

public class Student extends People {

    int studyLevel;
    String specialization;
    double gpa;

    public Student() {

    }

    public Student(String n, double a, String ad, String na, int sl, String sp, double g) {

        super(n, a, ad, na);
        studyLevel = sl;
        specialization = sp;
        gpa = g;
    }

    public int getStudyLevel() {
        return studyLevel;
    }

    public void setStudyLevel(int sl) {
        studyLevel = sl;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String sp) {
        specialization = sp;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double g) {
        gpa = g;
    }


}
