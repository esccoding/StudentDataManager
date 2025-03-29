import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        SortByName nameSort = new SortByName();
        LinkedList<Student> studentList = new LinkedList<Student>();

        System.out.println(">>>>> Welcome to the Student Database <<<<<");
        studentList = populateStudentList(userInput, studentList);

        // print info for all entries in newly-populated studentList
        System.out.println("----- Student List -----");
        for (Student student : studentList) {
            System.out.print("Entry #" + (studentList.indexOf(student) + 1) + "\n" +
                                            "\t" + student.getName() + "\n" +
                                            "\t" + student.getAddress() + "\n" +
                                            "\tGPA: " + student.getGPA() + "\n");
        }

        // sort Students in studentList alphabetically by lastName
        sortByName(studentList, nameSort);

        // print info for all entries in newly-sorted studentList
        System.out.println("\n----- Student List (sorted alphabetically by Last Name) -----");
        for (Student student : studentList) {
            System.out.print("Entry #" + (studentList.indexOf(student) + 1) + "\n" +
                                            "\t" + student.getName() + "\n" +
                                            "\t" + student.getAddress() + "\n" +
                                            "\tGPA: " + student.getGPA() + "\n");
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("student_list.txt"))) {
            for (Student student : studentList) {
                writer.write("Entry #" + (studentList.indexOf(student) + 1) + "\n");
                writer.write("\t" + student.getName() + "\n");
                writer.write("\t" + student.getAddress() + "\n");
                writer.write("\tGPA" + student.getGPA() + "\n");
                writer.newLine();   // add a blank line after each entry
            }
        } catch (IOException e) {
            System.err.println("An error occurred while attempting write to 'student_list.txt': " + e.getMessage());
        }

    }

    public static LinkedList<Student> populateStudentList(Scanner userInput, LinkedList<Student>studentList) {
        int quitControl = 0;
        int entryControl = 0;
        String continueEntry = "";

        System.out.println("Generating student list...");
        while (quitControl == 0) {
            entryControl = 0;
            Student newStudent = createNewStudentEntry(userInput);
            studentList.add(newStudent);

            while (entryControl == 0) {
                System.out.println("Add another student? [y/n]");
                continueEntry = userInput.nextLine();
                if (continueEntry.equals("n")) {
                    System.out.println("List generation complete\n");
                    quitControl = 1;
                    entryControl = 1;
                }
                else if (!continueEntry.equals("y")) {
                    System.out.println("ERROR - invalid entry\n");
                }
                else {
                    entryControl = 1;
                }
            }
        }

        return studentList;
    }

    public static Student createNewStudentEntry(Scanner userInput) {
        String confirmEntry = "";

        String lastName;
        String firstName;
        String streetAddress;
        String streetNumber;
        String streetName;
        String streetType;
        String cityName;
        String stateAbv;
        String zipCode;
        double GPA = -1;

        while (true) {
            int confirmControl = 0;
            System.out.println("---------- New Entry ----------");
            System.out.println("Please enter student's first name: ");
            firstName = userInput.nextLine();
            firstName = firstName.substring(0, 1).toUpperCase() + firstName.substring(1);

            System.out.println("Please enter student's last name: ");
            lastName = userInput.nextLine();
            lastName = lastName.substring(0, 1).toUpperCase() + lastName.substring(1);

            System.out.println("Please enter student's address: ");
            streetAddress = userInput.nextLine();
            // parse streetAddress and assign each part to corresponding variable (i.e., number, name, type)
            String[] addressArray = streetAddress.split(" ");
            streetNumber = addressArray[0];
            streetNumber = streetNumber.toUpperCase();
            LinkedList<String> streetNameList = new LinkedList<String>();
            for (int i = 1; i < addressArray.length - 1; i++) {
                String namePart = addressArray[i].substring(0, 1).toUpperCase() + addressArray[i].substring(1);
                streetNameList.add(namePart);
            }
            streetName = String.join(" ", streetNameList);
            streetType = addressArray[addressArray.length - 1];
            streetType = streetType.substring(0, 1).toUpperCase() + streetType.substring(1);
            // concatenate newly-formatted street address parts into streetAddress
            streetAddress = streetNumber + " " + streetName + " " + streetType;

            System.out.println("Please enter student's city of residence: ");
            cityName = userInput.nextLine();
            cityName = cityName.substring(0, 1).toUpperCase() + cityName.substring(1);
            // identify if city name contains multiple parts
            boolean whitespaceSearchComplete = false;
            while (!whitespaceSearchComplete) {
                for (char c : cityName.toCharArray()) {
                    if (Character.isWhitespace(c)) {
                        // parse multipart city names to capitalize each part
                        LinkedList<String> cityNameList = new LinkedList<String>();

                        String[] cityArray = cityName.split(" ");
                        for (int i = 0; i < cityArray.length; i++) {
                            String namePart = cityArray[i].substring(0, 1).toUpperCase() + cityArray[i].substring(1);
                            cityNameList.add(namePart);
                        }
                        cityName = String.join(" ", cityNameList);
                    }
                }
                whitespaceSearchComplete = true;
            }

            System.out.println("Please enter the abbreviation for student's state of residence (e.g. 'PA'): ");
            stateAbv = userInput.nextLine();
            stateAbv = stateAbv.toUpperCase();

            System.out.println("Please enter student's zipcode: ");
            zipCode = userInput.nextLine();

            boolean validationControl = false;
            while (!validationControl) {
                System.out.println("Please enter student's GPA (e.g. '3.7'): ");
                GPA = userInput.nextDouble();
                // validate that entered GPA is between 0.0 - 4.0
                validationControl = isValidGPA(GPA);
                if (!validationControl) {
                    System.out.println("ERROR - invalid GPA entered. Value entered must be between 0.0 - 4.0\n");
                }
            }
            userInput.nextLine();

            System.out.println(">>>>> New Entry Review <<<<<");
            System.out.println(firstName + " " + lastName);
            System.out.println(streetNumber + " " +
                                streetName + " " +
                                streetType + "\n" +
                                cityName + ", " +
                                stateAbv + " " +
                                zipCode);
            System.out.println("GPA: " + GPA);
            System.out.println();

            while (confirmControl == 0) {
                System.out.print("Confirm entry? [y/n]\n>> ");
                confirmEntry = userInput.nextLine();
                if (confirmEntry.equals("y")) {
                    Student newStudent = new Student(firstName, lastName,
                            streetAddress,
                            cityName, stateAbv, zipCode,
                            GPA);
                    System.out.println("Entry successfully created for " + firstName + " " + lastName + "\n");
                    return newStudent;
                }
                else if (confirmEntry.equals("n")) {
                    System.out.println("Entry canceled\n");
                    confirmControl = 1;
                }
                else {
                    System.out.println("ERROR - invalid entry\n");
                }
            }
        }
    }

    public static boolean isValidGPA(double GPA) {
        if (GPA < 0.0 || GPA > 4.0) {
            return false;
        }
        return true;
    }

    public static LinkedList<Student> sortByName(LinkedList<Student> studentList, SortByName nameSort) {
        // sort student array alphabetically by last name
        for (int i = 0; i < studentList.size() - 1; i++) {
            int indexSmallest = i;
            for (int j = i + 1; j < studentList.size(); j++) {

                if (nameSort.compare(studentList.get(j), studentList.get(indexSmallest)) < 0) {
                    indexSmallest = j;
                }
            }
            Student temp = studentList.get(i);
            studentList.set(i, studentList.get(indexSmallest));
            studentList.set(indexSmallest, temp);
        }
        return studentList;
    }
}
