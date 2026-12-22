class Student {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Activity_1 {
    public static void main(String[] args) {
        Student student = new Student();
        student.setName("Alexandar Veselinov");
        System.out.println("Student Name: " + student.getName());

        Student student2 = new Student();
        student2.setName("Vladimir Veselinov");
        System.out.println("Student Name: " + student2.getName());
    }
}