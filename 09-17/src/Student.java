public class Student {
    private String name;
    private String lastname;
    private String studentId;

    public Student(String name, String lastname, String studentId) {
        this.name = name;
        this.lastname = lastname;
        this.studentId = studentId;
    }

    public static Student fromCSV(String csvLine) {
        String[] parts = csvLine.split(",");

        if (parts.length == 3) {
            return new Student(parts[0], parts[1], parts[2]);
        }

        return null;
    }

    public String toCSV() {
        return name + "," + lastname + "," + studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }


    @Override
    public String toString() {
        return "Student: " + name + " " + lastname + " (ID: " + studentId + ")";
    }
}