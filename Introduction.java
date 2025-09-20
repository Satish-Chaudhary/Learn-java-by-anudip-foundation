class Intro {

    public static void printPersonalInfo() {
        String name = "Satish Chaudhary";
        int age = 19;
        boolean hasGraduated = true;

        
        System.out.println("\nPersonal Information:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        
        if (hasGraduated) {
            System.out.println("Graduated");
        } else {
            System.out.println("Not Graduated");
        }
    }
}

public class Introduction {

    public static void main(String[] args) {
        Intro info = new Intro();
	info.printPersonalInfo();
        
    }

}