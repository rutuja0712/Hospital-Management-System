package practice;

import java.util.Scanner;

public class HospitalManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PatientDAO patientDAO = new PatientDAO();
        DoctorDAO doctorDAO = new DoctorDAO();
        AppointmentDAO appointmentDAO = new AppointmentDAO();

        int choice;

        do {
            System.out.println("\n HOSPITAL MANAGEMENT SYSTEM ");
            System.out.println("1. Patient Management");
            System.out.println("2. Doctor Management");
            System.out.println("3. Appointment Management");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    int patientChoice;

                    do {
                        System.out.println("\n PATIENT MANAGEMENT ");
                        System.out.println("1. Add Patient");
                        System.out.println("2. Display All Patients");
                        System.out.println("3. Search Patient");
                        System.out.println("4. Display Patients Above 50");
                        System.out.println("5. Update Patient Contact");
                        System.out.println("6. Delete Patient");
                        System.out.println("7. Count Patients");
                        System.out.println("8. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        patientChoice = sc.nextInt();
                        sc.nextLine();

                        switch (patientChoice) {

                            case 1:
                                System.out.print("Enter patient name: ");
                                String name = sc.nextLine();

                                System.out.print("Enter age: ");
                                int age = sc.nextInt();
                                sc.nextLine();

                                System.out.print("Enter gender: ");
                                String gender = sc.nextLine();

                                System.out.print("Enter contact: ");
                                String contact = sc.nextLine();

                                System.out.print("Enter disease: ");
                                String disease = sc.nextLine();

                                Patient p = new Patient(name, age, gender, contact, disease);
                                patientDAO.addPatient(p);
                                break;

                            case 2:
                                patientDAO.displayPatients();
                                break;

                            case 3:
                                System.out.print("Enter Patient ID: ");
                                int id = sc.nextInt();
                                patientDAO.searchPatient(id);
                                break;

                            case 4:
                                patientDAO.displayOlderPatients();
                                break;

                            case 5:
                                System.out.print("Enter Patient ID: ");
                                int updateId = sc.nextInt();

                                sc.nextLine();

                                System.out.print("Enter new contact: ");
                                String newContact = sc.nextLine();

                                patientDAO.updateContact(updateId, newContact);
                                break;

                            case 6:
                                System.out.print("Enter Patient ID to delete: ");
                                int deleteId = sc.nextInt();

                                patientDAO.deletePatient(deleteId);
                                break;

                            case 7:
                                patientDAO.countPatients();
                                break;

                            case 8:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                    } while (patientChoice != 8);

                    break;
                   
                case 2:

                    int doctorChoice;

                    do {
                        System.out.println("\n DOCTOR MANAGEMENT");
                        System.out.println("1. Add Doctor");
                        System.out.println("2. Display Doctors by Specialization");
                        System.out.println("3. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        doctorChoice = sc.nextInt();
                        sc.nextLine();

                        switch (doctorChoice) {

                            case 1:
                                System.out.print("Enter doctor name: ");
                                String doctorName = sc.nextLine();

                                System.out.print("Enter specialization: ");
                                String specialization = sc.nextLine();

                                System.out.print("Enter contact: ");
                                String doctorContact = sc.nextLine();

                                System.out.print("Enter consultation fee: ");
                                double fee = sc.nextDouble();

                                Doctor doctor = new Doctor(
                                		doctorName, specialization, doctorContact, fee
                                );

                                doctorDAO.addDoctor(doctor);
                                break;

                            case 2:
                                System.out.print("Enter specialization: ");
                                String searchSpecialization = sc.nextLine();

                                doctorDAO.displayDoctorsBySpecialization(searchSpecialization);
                                break;

                            case 3:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                    } while (doctorChoice != 3);

                    break;

                case 3:

                    int appointmentChoice;

                    do {
                        System.out.println("\n APPOINTMENT MANAGEMENT ");
                        System.out.println("1. Book Appointment");
                        System.out.println("2. Display Patient and Doctor Names");
                        System.out.println("3. Count Appointments by Doctor");
                        System.out.println("4. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        appointmentChoice = sc.nextInt();

                        switch (appointmentChoice) {

                        case 1:
                            // Book Appointment
                            System.out.print("Enter Patient ID: ");
                            int patientId = sc.nextInt();

                            System.out.print("Enter Doctor ID: ");
                            int doctorId = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
                            String appointmentDate = sc.nextLine();

                            Appointment appointment = new Appointment(
                                patientId, doctorId, appointmentDate
                            );

                            appointmentDAO.bookAppointment(appointment);
                            break;

                        case 2:
                            appointmentDAO.displayPatientDoctorNames();
                            break;

                        case 3:
                            appointmentDAO.countAppointmentsByDoctor();
                            break;

                        case 4:
                            System.out.println("Returning to Main Menu...");
                            break;

                        default:
                            System.out.println("Invalid choice!");
                    }
                    }
                    while (appointmentChoice != 4);
                    
                    break;

                case 4:
                    System.out.println("Exiting Hospital Management System...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}