import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

class PatientRecord<T1, T2> {
    private static class Entry<K, V> {
        final K patientId;
        final V doctorAssigned;

        Entry(K patientId, V doctorAssigned) {
            this.patientId = patientId;
            this.doctorAssigned = doctorAssigned;
        }
    }

    private final String categoryTitle;
    private final List<Entry<T1, T2>> records = new ArrayList<>();

    public PatientRecord(String categoryTitle) {
        this.categoryTitle = categoryTitle;
    }

    public void addRecord(T1 patientID, T2 doctorAssigned) {
        records.add(new Entry<>(patientID, doctorAssigned));
    }

    public void displayRecord() {
        System.out.println("\n=== " + categoryTitle + " ===");
        if (records.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }
        int index = 1;
        for (Entry<T1, T2> entry : records) {
            System.out.println(index++ + ". Patient ID: " + entry.patientId + " | Doctor Assigned: " + entry.doctorAssigned);
        }
    }
}

public class HospitalPatientSystem {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> alphanumericRecords =
                new PatientRecord<>("Alphanumeric Patient ID Records");

        System.out.print("Enter Alphanumeric Patient ID (e.g., PAT-A102): ");
        String alphaId = reader.readLine().trim();

        System.out.print("Enter Assigned Doctor Name: ");
        String alphaDoctor = reader.readLine().trim();

        alphanumericRecords.addRecord(alphaId, alphaDoctor);

        PatientRecord<String, String> numericAsStringRecords =
                new PatientRecord<>("Numeric (String) Patient ID Records");

        System.out.print("\nEnter Numeric Patient ID as String (e.g., 10458): ");
        String numericIdAsString = reader.readLine().trim();

        System.out.print("Enter Assigned Doctor Name: ");
        String numericDoctor = reader.readLine().trim();

        numericAsStringRecords.addRecord(numericIdAsString, numericDoctor);

        alphanumericRecords.displayRecord();
        numericAsStringRecords.displayRecord();
    }
}
