package city.nursing.home;

import javax.swing.JOptionPane;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;


// Base class
abstract class Person {
    String id;
    String name;

    public Person(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    
    // Abstract method to be implemented by subclasses
    public abstract String getDetails();
    
}

// Doctor class
abstract class Doctor extends Person {
    String licenseNumber;
    String specialization;
    String consultationTime;
    String phoneNumber;
    String emailAddress;

    public Doctor(String id, String name, String licenseNumber, String specialization, String consultationTime, String phoneNumber, String emailAddress) {
        super(id, name);
        this.licenseNumber = licenseNumber;
        this.specialization = specialization;
        this.consultationTime = consultationTime;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }
}


abstract class Patient extends Person {
    String phoneNumber;
    String address;
    String bookingDate;
    String bookingTime;
    String bookingDoctor;
    String diseaseCondition;

    public Patient(String id, String name, String phoneNumber, String address, String bookingDate, String bookingTime, String bookingDoctor, String diseaseCondition) {
        super(id, name);
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
        this.bookingDoctor = bookingDoctor;
        this.diseaseCondition = diseaseCondition;
    }
}


public class LoginHandler {
    public static final String USER_DATA_FILE = "users.txt";
    public static final String DOCTOR_DATA_FILE = "doctors.txt";
    public static final String PATIENT_DATA_FILE = "patient.txt";

    // This method checks the username and password
    public boolean MvalidateLogin(String username, String password) {
        // Check if any field is empty
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: All fields are required. Please provide all details.");
            return false; // Return false because the login is not valid
        }

        // Check if the credentials are correct
        if (username.equals("nidula") && password.equals("password")) {
            return true; // Return true because the login is valid
        } else {
            JOptionPane.showMessageDialog(null, "Invalid Login Details");
            return false; // Return false because the login is not valid
        }
    }
    
   

    // This method checks the username and password
    public boolean validateLogin(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: All fields are required. Please provide all details.");
            return false;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(USER_DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split(",");
                if (userData.length == 4) {
                    String storedUsername = userData[2];
                    String storedPassword = userData[3];
                    if (storedUsername.equals(username) && storedPassword.equals(password)) {
                        return true; // Credentials match
                    }
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading user data.");
            return false;
        }

        return false; // If no match was found
    }

    // This method creates a new user and saves their data to the file
    // Overloaded method
    public boolean createUser(String id, String name, String username, String password) {
        if (id.isEmpty() || name.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: All fields are required. Please provide all details.");
            return false;
        }

        // Check if the username already exists
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split(",");
                if (userData.length == 4 && userData[2].equals(username)) {
                    JOptionPane.showMessageDialog(null, "Error: Username already exists. Please choose a different username.");
                    return false;
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading user data.");
            return false;
        }

        // Save the user data to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_DATA_FILE, true))) {
            writer.write(id + "," + name + "," + username + "," + password);
            writer.newLine();
            JOptionPane.showMessageDialog(null, "User account created successfully.");
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving user data.");
            return false;
        }
    }
    
    
     // This method searches for a cashier by ID and returns the details
    public String searchCashierById(String id) {
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: Cashier ID is required.");
            return null;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(USER_DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split(",");
                if (userData.length == 4 && userData[0].equals(id)) {
                    // Return the details as a formatted string
                    return "ID: " + userData[0] + "\nName: " + userData[1] + "\nUsername: " + userData[2] + "\nPassword: " + userData[3];
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading user data.");
        }

        return "No cashier found with ID: " + id;
    }

    
    
    // This method edits cashier details
public boolean editCashier(String id, String newName, String newUsername, String newPassword) {
    if (id.isEmpty() || newName.isEmpty() || newUsername.isEmpty() || newPassword.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Error: All fields are required. Please provide all details.");
        return false;
    }

    StringBuilder updatedData = new StringBuilder();
    boolean cashierFound = false;

    try (BufferedReader reader = new BufferedReader(new FileReader(USER_DATA_FILE))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] userData = line.split(",");
            if (userData.length == 4) {
                if (userData[0].equals(id)) {
                    // Update cashier details
                    updatedData.append(id).append(",").append(newName).append(",").append(newUsername).append(",").append(newPassword).append("\n");
                    cashierFound = true;
                } else {
                    updatedData.append(line).append("\n");
                }
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error reading user data.");
        return false;
    }

    if (!cashierFound) {
        JOptionPane.showMessageDialog(null, "No cashier found with ID: " + id);
        return false;
    }

    // Save updated data back to the file
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_DATA_FILE))) {
        writer.write(updatedData.toString());
        JOptionPane.showMessageDialog(null, "Cashier details updated successfully.");
        return true;
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error saving user data.");
        return false;
    }
}
     
    
     // This method creates a doctor and saves their data to the file
     //Overloaded method
     public boolean createDoctor(String id, String full_name, String license_number, String specialization, String consultation_time, String phone_number, String email_address){
         if (id.isEmpty() || full_name.isEmpty() || license_number.isEmpty() || specialization.isEmpty() || consultation_time.isEmpty() || phone_number.isEmpty() || email_address.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: All fields are required. Please provide all details.");
            return false;
        }
         
         
         
          // Check if the doctor already exists
        try (BufferedReader reader = new BufferedReader(new FileReader(DOCTOR_DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split(",");
                if (userData.length == 7 && userData[0].equals(id)) {
                    JOptionPane.showMessageDialog(null, "Error: User ID already exists.");
                    return false;
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading user data.");
            return false;
        }
         
        
        
                // Save the doctor data to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DOCTOR_DATA_FILE, true))) {
            writer.write(id + "," + full_name + "," + license_number + "," + specialization + "," + consultation_time + "," +  phone_number + "," + email_address);
            writer.newLine();
            JOptionPane.showMessageDialog(null, "Doctor account created successfully.");
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving data.");
            return false;
        }
     }
     
     
      // This method searches for a doctor by ID and returns the details
    public String searchDoctorId(String id) {
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: Doctor ID is required.");
            return null;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(DOCTOR_DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split(",");
                if (userData.length == 7 && userData[0].equals(id)) {
                    // Return the details as a formatted string
                    return "id: " + userData[0] + "\nfull_name: " + userData[1] + "\nlicense_number: " + userData[2] + "\nspecialization: " + userData[3] + "\nconsultation_time: " + userData[4] + "\nphone_number: " + userData[5] + "\nemail_address: " + userData[6];
                }
            }
        }  catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading user data.");
        }

        return "No Doctor found with ID: " + id;
    }
    
    
    
    public boolean editDoctor(String id, String full_name, String license_number, String specialization, String consultation_time, String phone_number, String email_address) {
    // Validate input fields
    if (id.isEmpty() || full_name.isEmpty() || license_number.isEmpty() || specialization.isEmpty() 
            || consultation_time.isEmpty() || phone_number.isEmpty() || email_address.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Error: All fields are required.");
        return false;
    }

    // To store updated data
    StringBuilder updatedData = new StringBuilder();
    boolean doctorFound = false;

    // Read the current doctor data
    try (BufferedReader reader = new BufferedReader(new FileReader(DOCTOR_DATA_FILE))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] userData = line.split(",");
            if (userData.length == 7 && userData[0].equals(id)) {
                // Update the doctor's information
                updatedData.append(id).append(",")
                        .append(full_name).append(",")
                        .append(license_number).append(",")
                        .append(specialization).append(",")
                        .append(consultation_time).append(",")
                        .append(phone_number).append(",")
                        .append(email_address).append("\n");
                doctorFound = true;
            } else {
                // Retain existing data for other doctors
                updatedData.append(line).append("\n");
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error reading doctor data.");
        return false;
    }

    if (!doctorFound) {
        JOptionPane.showMessageDialog(null, "Doctor not found.");
        return false;
    }

    // Save the updated data back to the file
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(DOCTOR_DATA_FILE))) {
        writer.write(updatedData.toString());
        JOptionPane.showMessageDialog(null, "Doctor details updated successfully.");
        return true;
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error saving updated doctor data.");
        return false;
    }
}
    
    
    

     public boolean createPatient(String id, String full_name, String phone_number, String address, String booking_date, String booking_time, String booking_doctor, String disease_condition) {
    // Validate that no field is empty
    if (id.isEmpty() || full_name.isEmpty() || phone_number.isEmpty() || address.isEmpty() || booking_date.isEmpty() || booking_time.isEmpty() || booking_doctor.isEmpty() || disease_condition.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Error: All fields are required. Please provide all details.");
        return false;
    }
    
    // Check if the patient ID already exists
    try (BufferedReader reader = new BufferedReader(new FileReader(PATIENT_DATA_FILE))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] userData = line.split(",");
            if (userData.length == 8 && userData[0].equals(id)) {
                JOptionPane.showMessageDialog(null, "Error: Patient ID already exists.");
                return false;
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error reading patient data.");
        return false;
    }
    
    // If the patient does not exist, add their data to the file
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(PATIENT_DATA_FILE, true))) {
        writer.write(id + "," + full_name + "," + phone_number + "," + address + "," + booking_date + "," + booking_time + "," + booking_doctor + "," + disease_condition);
        writer.newLine();
        JOptionPane.showMessageDialog(null, "Patient data successfully added.");
        return true;
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error writing patient data.");
        return false;
    }
}

    
    // This method searches for a patient by ID and returns the details
    public String searchPatientId(String id) {
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: patient ID is required.");
            return null;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(PATIENT_DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userData = line.split(",");
                if (userData.length == 8 && userData[0].equals(id)) {
                    // Return the details as a formatted string
                    return "id: " + userData[0] + "\nfull_name: " + userData[1] + "\nphone_number: " + userData[2] + "\naddress: " + userData[3] + "\nbooking_date: " + userData[4] + "\nbooking_time: " + userData[5] + "\nbooking_doctor: " + userData[6] + "\ndisease_condition: " + userData[7];
                }
            }
        }  catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading user data.");
        }

        return "No patient found with ID: " + id;
    }
    
    
    
    public boolean editPatient(String id, String full_name, String phone_number, String address, String booking_date, String booking_time, String booking_doctor, String disease_condition) {
    // Validate that no field is empty
    if (id.isEmpty() || full_name.isEmpty() || phone_number.isEmpty() || address.isEmpty() || booking_date.isEmpty() || booking_time.isEmpty() || booking_doctor.isEmpty() || disease_condition.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Error: All fields are required. Please provide all details.");
        return false;
    }
    
    // Read the current patient data and find the patient to edit
    StringBuilder updatedPatients = new StringBuilder(); // To hold the updated patient data
    boolean patientFound = false;
    
    try (BufferedReader reader = new BufferedReader(new FileReader(PATIENT_DATA_FILE))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] userData = line.split(",");
            // If the patient ID matches, update the patient's details
            if (userData.length == 8 && userData[0].equals(id)) {
                updatedPatients.append(id).append(",").append(full_name).append(",").append(phone_number).append(",").append(address)
                        .append(",").append(booking_date).append(",").append(booking_time).append(",").append(booking_doctor)
                        .append(",").append(disease_condition).append("\n");
                patientFound = true;
            } else {
                updatedPatients.append(line).append("\n");
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error reading patient data.");
        return false;
    }
    
    if (!patientFound) {
        JOptionPane.showMessageDialog(null, "Patient not found.");
        return false;
    }

    // If the patient was found and updated, save the updated data to the file
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(PATIENT_DATA_FILE))) {
        writer.write(updatedPatients.toString());
        JOptionPane.showMessageDialog(null, "Patient details updated successfully.");
        return true;
    } catch (IOException e) {
        JOptionPane.showMessageDialog(null, "Error saving patient data.");
        return false;
    }
}

    public static void main(String[] args) {

    }


   
}  