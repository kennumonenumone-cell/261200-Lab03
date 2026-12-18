// 680610779 ภัทรพล ธนรุจิวงศ์ (enhanced version)
public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    private String bloodGroup;
    private String phoneNumber;

    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;
        this.name = name;
        if (birthYear <= 2026)
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;
        if (30 <= height && height <= 300)
            this.height = height;
        else
            this.height = 160;
        if (0.5 <= weight && weight <= 500)
            this.weight = weight;
        else
            this.weight = 60;
        if (bloodGroup != null && isValidBloodGroup(bloodGroup))
            this.bloodGroup = bloodGroup.toUpperCase();
        else
            this.bloodGroup = "Unknown";
        if (phoneNumber != null && phoneNumber.matches("[0-9-]{9,15}"))
            this.phoneNumber = phoneNumber;
        else
            this.phoneNumber = "N/A";
    }

    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "N/A");
    }

    public Patient(){
        this(999, "Unknown", 2026, 160, 60);
    }

    private boolean isValidBloodGroup(String bg) {
        return bg.toUpperCase().matches("(A|B|AB|O)[+-]?");
    }

    public int getId(){
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWeight() {
        return this.weight;
    }

    public String getBloodGroup() {
        return this.bloodGroup;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public double getBMI() {
        double heightInMeters = this.height / 100.0;
        return this.weight / (heightInMeters * heightInMeters);
    }

    public int getAge(int currentYear){
        if(currentYear > 2000)
            return currentYear - birthYear;
        return -1;
    }

    public String getDetails(int currentYear) {
        return  "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight+ "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone: " + phoneNumber + "\n";
    }
}