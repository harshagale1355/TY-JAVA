package ass4;

import java.util.*;

// User Defined Exception
class CovidException extends Exception {
    CovidException(String msg) {
        super(msg);
    }
}

class Patient {
    String patient_name;
    int patient_age;
    int patient_oxy_level;
    int patient_HRCT_report;

    // Constructor
    Patient(String name, int age, int oxy, int hrct) {
        patient_name = name;
        patient_age = age;
        patient_oxy_level = oxy;
        patient_HRCT_report = hrct;
    }

    // Display Method
    void display() {
        System.out.println("\n------ Patient Details ------");
        System.out.println("Name          : " + patient_name);
        System.out.println("Age           : " + patient_age);
        System.out.println("Oxygen Level  : " + patient_oxy_level + "%");
        System.out.println("HRCT Score    : " + patient_HRCT_report);
        System.out.println("------------------------------\n");
    }
}

public class PatientDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Patient Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Oxygen Level (%): ");
        int oxy = sc.nextInt();

        System.out.print("Enter HRCT Report Score: ");
        int hrct = sc.nextInt();

        Patient p = new Patient(name, age, oxy, hrct);
        sc.close();

        try {
            if (oxy < 95 && hrct > 10)
                throw new CovidException("Patient is Covid Positive(+) and Need to Hospitalized!");

            // Otherwise display details
            p.display();

        } catch (CovidException e) {
            System.out.println("\n*** ALERT: " + e.getMessage() + " ***\n");
        }
        
    }
   
}

