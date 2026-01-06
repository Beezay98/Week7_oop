public class Appointment {

        private int appointmentID;
        private String appointmentDate;
        private String appointmentTime;
        private Patient patient;
        private Doctor doctor;

        public void setAppointmentID(int appointmentID) {
            this.appointmentID = appointmentID;
        }

        public int getAppointmentID() {
            return appointmentID;
        }

        public void viewAppointmentDetails() {
            System.out.println("Appointment ID: " + appointmentID);
            System.out.println("Date: " + appointmentDate);
            System.out.println("Time: " + appointmentTime); System.out.println("Patient: " + patient.name);
            System.out.println("Doctor: " + doctor.name);
        }

        public void rescheduleAppointment(String newDate, String newTime) {
            this.appointmentDate = newDate;
            this.appointmentTime = newTime;
        }

        public void cancelAppointment() {
            System.out.println("Appointment cancelled.");
        }

        public void setAppointmentDate(String appointmentDate) {
            this.appointmentDate = appointmentDate;
        }

        public void setAppointmentTime(String appointmentTime) {

            this.appointmentTime = appointmentTime;
        }
        public void setPatient(Patient patient) {
            this.patient = patient;
        }

        public void setDoctor(Doctor doctor) {
            this.doctor = doctor;
        }
    }

    public class Doctor extends Person {

        private int doctorID;
        private String department;

        public void setDoctorID(int doctorID) {
            this.doctorID = doctorID;
        }
        public int getDoctorID() {
            return doctorID;
        }
        public void setDepartment(String department) {
            this.department = department;
        }

        public String getDepartment() {
            return department;
        }

        public void seePatientDetails(Patient patient) {
            patient.viewPersonalDetails();
            System.out.println("Department: " + department);
        }

        public Treatment prescribeTreatment(String type, String description) {
            Treatment treatment = new Treatment();
            treatment.setType(type);
            treatment.setDescription(description);
            return treatment;
        }
    }
public class Main {

    public static void main(String[] args) {

        Patient patient = new Patient();
        patient.personID = 1;
        patient.name = "Kushal";
        patient.age = 20;
        patient.gender = "Male";
        patient.address = "Kathmandu";
        patient.contactDetails = "9869300005";

        Doctor doctor = new Doctor();
        doctor.personID = 2;
        doctor.name = "Dr.Babu Rao";
        doctor.age = 40;
        doctor.gender = "Male";
        doctor.address = "Lalitpur";
        doctor.contactDetails = "9874578961";

        Appointment appointment = patient.bookAppointment(doctor, "2026-01-05", "10:30 AM");         appointment.viewAppointmentDetails();

        Treatment treatment = doctor.prescribeTreatment("Medication", "Paracetamol
                500mg");         treatment.viewTreatmentDetails();
    }
}


