package com.xorkz.hospital.run;

import com.xorkz.hospital.hospital.Hospital;
import com.xorkz.hospital.patient.PatientDetails;

public class HospitalRunner {
    public static void main(String[] args) {
        PatientDetails patientDetails=new PatientDetails();
                       patientDetails.setPatientName("darshan");
                       patientDetails.setPatientDob("12-09-2002");
                       patientDetails.setPatientAge(78);
                       patientDetails.setAddress("benglore");
                       patientDetails.setPhoneNumber(901982925L);
                       patientDetails.setPatientProblem("fiver");

        Hospital hospital=new Hospital();
       boolean result= hospital.hospitalValidation(patientDetails);
       if (result){
           hospital.getPatientDetails();
       }




    }
}
