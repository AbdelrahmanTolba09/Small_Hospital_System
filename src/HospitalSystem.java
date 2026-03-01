import java.util.ArrayList;
import java.util.Scanner;

class Doctor {
    String name;
    ArrayList<String> availableSlots;

    Doctor(String name) {
        this.name = name;
        this.availableSlots = new ArrayList<>();

        // Default available time slots
        availableSlots.add("10:00 AM");
        availableSlots.add("11:00 AM");
        availableSlots.add("12:00 PM");
        availableSlots.add("02:00 PM");
    }

    void showSlots() {
        if (availableSlots.isEmpty()) {
            System.out.println("No available slots.");
        } else {
            for (int i = 0; i < availableSlots.size(); i++) {
                System.out.println((i + 1) + "- " + availableSlots.get(i));
            }
        }
    }
}

class Appointment {
    String patientName;
    Doctor doctor;
    String time;

    Appointment(String patientName,Doctor doctor,String time) {
        this.patientName =patientName;
        this.doctor =doctor;
        this.time =time;
    }
}

public class HospitalSystem {

    static ArrayList<Doctor> doctors= new ArrayList<>();
    static ArrayList<Appointment> appointments =new ArrayList<>();
    static Scanner input =new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n=== Hospital Appointment System ===");
            System.out.println("1- Add Doctor");
            System.out.println("2- Show Doctors & Available Slots");
            System.out.println("3- Book Appointment");
            System.out.println("4- Cancel Appointment");
            System.out.println("5- Exit");
            System.out.print("Choose: ");

            choice = input.nextInt();
            input.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addDoctor();
                    break;
                case 2:
                    showDoctors();
                    break;
                case 3:
                    bookAppointment();
                    break;
                case 4:
                    cancelAppointment();
                    break;
                case 5:
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    static void addDoctor() {
        System.out.print("Enter doctor name: ");
        String name = input.nextLine();
        doctors.add(new Doctor(name));
        System.out.println("Doctor added successfully.");
    }

    static void showDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }

        for (int i = 0; i < doctors.size(); i++) {
            System.out.println((i + 1) + "- Dr. " + doctors.get(i).name);
            System.out.println("Available Slots for Dr. " + doctors.get(i).name);
            doctors.get(i).showSlots();
            System.out.println();
        }
    }

    static void bookAppointment() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }

        showDoctors();

        System.out.print("Select doctor number: ");
        int docIndex = input.nextInt() - 1;
        input.nextLine();

        if (docIndex < 0 || docIndex >= doctors.size()) {
            System.out.println("Invalid doctor selection.");
            return;
        }

        Doctor selectedDoctor = doctors.get(docIndex);

        if (selectedDoctor.availableSlots.isEmpty()) {
            System.out.println("No available slots.");
            return;
        }

        System.out.print("Select slot number: ");
        int slotIndex = input.nextInt() - 1;
        input.nextLine();

        if (slotIndex < 0 || slotIndex >= selectedDoctor.availableSlots.size()) {
            System.out.println("Invalid slot.");
            return;
        }

        String chosenTime = selectedDoctor.availableSlots.get(slotIndex);

        System.out.print("Enter patient name: ");
        String patientName = input.nextLine();

        Appointment appointment = new Appointment(patientName, selectedDoctor, chosenTime);
        appointments.add(appointment);

        selectedDoctor.availableSlots.remove(slotIndex);

        System.out.println("Appointment booked successfully.");
    }

    static void cancelAppointment() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        for (int i = 0; i < appointments.size(); i++) {
            Appointment a = appointments.get(i);
            System.out.println((i + 1) + "- " + a.patientName + " with Dr. "
                    + a.doctor.name + " at " + a.time);
        }

        System.out.print("Select appointment number to cancel: ");
        int index = input.nextInt() - 1;
        input.nextLine();

        if (index < 0 || index >= appointments.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        Appointment removed = appointments.remove(index);
        removed.doctor.availableSlots.add(removed.time);

        System.out.println("Appointment cancelled successfully.");
    }
}