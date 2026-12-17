// 680610782 Passawit Saengon
public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthyear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group
    private String phoneNumber; // patient's phone number

    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber) {
        this.id = id;
        this.name = name;
        if (birthYear <= 2026)                  // this year is 2026
            this.birthyear = birthYear;
        else
            this.birthyear = 2000;              // assume that default birthyear is 2000
        if (30 <= height && height <= 300)      // Thai height range 30-300 cm
            this.height = height;
        else
            this.height = 160;                  // average Thai height
        if (0.5 <= weight && weight <= 500)     // Thai weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60;                   // average Thai weight
        this.bloodGroup = bloodGroup;
        this.phoneNumber = phoneNumber;
    }

    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "N/A");
    }

    public Patient() {
        // if nothing is provided , id = 999 , name is "Unknow", yob = 2026 , use default height and weight
        this(999, "Unknow", 2026, 160, 60, "Unknown", "N/A");
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBirthyear() {
        return birthyear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getAge(int currentYear) {
        if (currentYear > 2000)                 // assumption is that the system is used after 2000
            return currentYear - birthyear;
        return -1;
    }

    public double getBMI() {
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Blood Group: " + bloodGroup + "\n" +
                "Phone Number: " + phoneNumber;
    }
}