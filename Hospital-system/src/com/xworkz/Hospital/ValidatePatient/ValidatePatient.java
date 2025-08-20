package com.xworkz.Hospital.ValidatePatient;

import com.xworkz.Hospital.Patient.Patient;

import java.nio.file.Path;

public class ValidatePatient {

    Patient patient;

    public boolean validatePatient(Patient patient){
        boolean isPatientValid=true;

        boolean isPatientIdValid=false;
        boolean isNameValid=false;
        boolean isPatientProblemValid=false;
        boolean isPatientAddressValid=false;
        boolean isPatientGenderValid=false;
        boolean isAgeValid=false;
        boolean isContactNumberValid=false;


        if(patient.getPatientId()!=0){
            isPatientIdValid=true;
        }else {
            System.out.println("not valid");
        }

        if(patient.getPatientAddress()!=null){
            isPatientAddressValid=true;
        }else {
            System.out.println("not valid");
        }

        if(patient.getPatientGender()!=null){
            isPatientGenderValid=true;
        }else {
            System.out.println("not valid");
        }

        if(patient.getPatientProblem()!=null && !patient.getPatientProblem().isEmpty()){

            isPatientProblemValid=true;
        }else {
            System.out.println("not valid");
        }

        if(patient.getContactNumber()!=0){
            isContactNumberValid=true;
        }else {
            System.out.println("not valid");
        }

        if(patient.getPatientName()!=null){
            isNameValid=true;
        }else {
            System.out.println("not valid");
        }

        if(patient.getAge()!=0){
            isAgeValid=true;
        }
        else {
            System.out.println("not valid");
        }
        return isPatientValid;
    }


}
