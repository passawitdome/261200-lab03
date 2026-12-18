public class Main {
    public static void main(String[] args) {
        int currentYear = 2026;

        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println("=== Patient (Full Constructor) ===");
        System.out.println("ID: " + patient.getId());
        System.out.println(patient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
        System.out.println();

        Patient p2 = new Patient(1002, "Somchai Jaidee", 1998, 170.0, 65.0);
        System.out.println("=== Patient 2 (5 Params) ===");
        System.out.println("ID: " + p2.getId());
        System.out.println(p2.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", p2.getBMI());
        System.out.println();

        Patient p3 = new Patient();
        System.out.println("=== Patient 3 (Default) ===");
        System.out.println("ID: " + p3.getId());
        System.out.println(p3.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", p3.getBMI());
    }
}