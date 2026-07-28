class Student {
    private int id;
    private String name;
    private int age;
    private String course;
    private String email;
    private String phone;
    private String gender;
    private String department;
    private int enrollmentYear;
    private double gpa;

    public Student(int id, String name, int age, String course, String email, String phone,
                   String gender, String department, int enrollmentYear, double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.department = department;
        this.enrollmentYear = enrollmentYear;
        this.gpa = gpa;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public void display() {
        System.out.println("\n--- Student Info ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Gender: " + gender);
        System.out.println("Department: " + department);
        System.out.println("Enrollment Year: " + enrollmentYear);
        System.out.printf("GPA: %.2f\n", gpa);
    }
}

