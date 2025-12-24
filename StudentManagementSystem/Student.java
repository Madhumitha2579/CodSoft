import java.io.Serializable;

public class Student implements Serializable {

    private int rollNumber;
    private String name;
    private String grade;

    public Student(int rollNumber, String name, String grade) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.grade = grade;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return rollNumber + "," + name + "," + grade;
    }

    public static Student fromString(String line) {
        String[] data = line.split(",");
        return new Student(
                Integer.parseInt(data[0]),
                data[1],
                data[2]
        );
    }
}
