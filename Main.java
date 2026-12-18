public class Main {
    public static void main(String[] args){
        int currentYear = 2026;

        Patient validPt = new Patient(1001, "John Doe", 1978, 175.5, 78.0);
        System.out.println(validPt.getDetails(currentYear));

        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0);
        System.out.println(invalidPt.getDetails(currentYear));

        currentYear = 1026;
        System.out.println(validPt.getDetails(currentYear));

        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
        System.out.println(patient.getBloodGroup());
        System.out.println(patient.getPhoneNumber());

        Patient invalidInfo = new Patient(1003, "Test", 1995, 170, 65, "Z", "abc");
        System.out.println(invalidInfo.getBloodGroup());
        System.out.println(invalidInfo.getPhoneNumber());
    }

}