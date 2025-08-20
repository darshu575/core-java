package com.xorkz.hospital.hospital;

import com.xorkz.hospital.patient.PatientDetails;
import com.xorkz.hospital.validation.PatientValidation;

public class Hospital {

    PatientDetails patientDetails;
    public boolean hospitalValidation(PatientDetails patientDetails){
        boolean isAllDetailsValid=false;
        PatientValidation patientValidation=new PatientValidation();
        boolean valid=patientValidation.patientValidation(patientDetails);

         if (valid){
             this.patientDetails=patientDetails;
             isAllDetailsValid=true;
         }
         return isAllDetailsValid;



        }
        public void getPatientDetails(){
            System.out.println(patientDetails.getPatientName());
            System.out.println(patientDetails.getPatientAge());
            System.out.println(patientDetails.getPatientDob());
            System.out.println(patientDetails.getAddress());
            System.out.println(patientDetails.getPhoneNumber());
            System.out.println(patientDetails.getPatientProblem());
        }


}
