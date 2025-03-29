public class Student {
    private String name;
    private String address;
    private double GPA;

    public Student(String firstName,
                   String lastName,
                   String streetAddress,
                   String cityName,
                   String stateAbv,
                   String zipCode,
                   double GPA) {

        this.name = (lastName + ", " + firstName);
        this.address = (streetAddress + ", " +
                        cityName + ", " +
                        stateAbv + " " +
                        zipCode);
        this.GPA = GPA;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public double getGPA() {
        return GPA;
    }
}
