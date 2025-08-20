package com.xorkz.hospital.validation;

import com.xorkz.hospital.patient.PatientDetails;

public class PatientValidation {
    PatientDetails patientDetails;
    public boolean patientValidation(PatientDetails details) {
        boolean isNameValid = false;
        boolean isDobValid = false;
        boolean isAgeValid = false;
        boolean isAddressValid = false;
        boolean isNumberValid = false;
        boolean isProblemValid = false;
        boolean isValid = false;
        if (details.getPatientName() != null && !details.getPatientName().isEmpty()) {
            isNameValid = true;

        } else {
            System.out.println("not valid");
        }
        if (details.getPatientDob() != null && !details.getPatientDob().isEmpty()) {
            isDobValid = true;
        } else {
            System.out.println("not valid");
        }
        if (details.getPatientAge() != 0) {
            isAgeValid = true;
        } else {
            System.out.println("not valid");
        }
        if (details.getPatientDob() != null && !details.getPatientDob().isEmpty()) {
            isDobValid = true;
        } else {
            System.out.println("not valid");
        }
        if (details.getAddress() != null && !details.getAddress().isEmpty()) {
            isAddressValid = true;

        } else {
            System.out.println("not valid");
        }
        if (details.getPhoneNumber() != 0) {
            isNumberValid = true;

        } else {
            System.out.println("not valid");
        }
        if (details.getPatientProblem() != null && !details.getPatientProblem().isEmpty()) {
            isProblemValid = true;

        } else {
            System.out.println("not valid");
        }
        if (isNameValid && isAgeValid && isDobValid && isAddressValid && isNumberValid && isProblemValid) {
            isValid = true;

        } else {
            System.out.println("patient not valid");
        }

return isValid;
    }
}
