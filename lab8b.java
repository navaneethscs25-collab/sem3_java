import java.io.*;
// Generic class: T1 = Patient ID, T2 = Doctor assigned
class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctor;
    
    void addRecord(T1 patientID, T2 doctor) {
        this.patientID = patientID;
        this.doctor = doctor;
        System.out.println("Record added.");
    }
    
    void displayRecord() {
        System.out.println("Patient ID: " + patientID + " Doctor: " + doctor);
    }
}


class lab8b {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // Record 1: alphanumeric Patient ID
        PatientRecord<String, String> p1 = new PatientRecord<>();
        System.out.print("Enter alphanumeric Patient ID: ");
        String id1 = br.readLine();
        System.out.print("Enter Doctor name: ");
        String doc1 = br.readLine();
        p1.addRecord(id1, doc1);
        
        // Record 2: numeric Patient ID entered as a string
        PatientRecord<Integer, String> p2 = new PatientRecord<>();
        System.out.print("Enter numeric Patient ID: ");
        int id2 = Integer.parseInt(br.readLine());
        System.out.print("Enter Doctor name: ");
        String doc2 = br.readLine();
        p2.addRecord(id2, doc2);

        System.out.println("\n--- Patient Records ---");
        
        p1.displayRecord();
        p2.displayRecord();

        // System.out.printf("%-12s");
    }
}