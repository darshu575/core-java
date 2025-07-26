 class Karate {

    Karate() {
        System.out.println("Karate constructor is invoked");
    }

    Karate(int karateId, String studentName, String beltColor, int age, int yearsOfTraining, String dojoName, String instructor) {
        System.out.println("Karate constructor is invoked");
        this.karateId = karateId;
        this.studentName = studentName;
        this.beltColor = beltColor;
        this.age = age;
        this.yearsOfTraining = yearsOfTraining;
        this.dojoName = dojoName;
        this.instructor = instructor;
    }
	int karateId;
    String studentName;
    String beltColor;
    int age;
    int yearsOfTraining;
    String dojoName;
    String instructor;

    public void getKarateInfo() {
        System.out.println("Karate ID: " + karateId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Belt Color: " + beltColor);
        System.out.println("Age: " + age);
        System.out.println("Years of Training: " + yearsOfTraining);
        System.out.println("Dojo Name: " + dojoName);
        System.out.println("Instructor: " + instructor);
    }
}
