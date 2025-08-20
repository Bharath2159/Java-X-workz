package com.xworkz.Hospital.Hospital;

import com.xworkz.Hospital.Patient.Patient;
import com.xworkz.Hospital.ValidatePatient.ValidatePatient;

public class Hospital {

    Patient patient;

    public boolean addPatient(Patient patient){
        boolean isPatientAdded =false;

        ValidatePatient validatePatient=new ValidatePatient();

        boolean isPatientValid=validatePatient.validatePatient(patient);

        if(isPatientValid){
        this.patient=patient;
        isPatientAdded=true;
        }else {
            System.out.println("not valid");
        }

        return isPatientAdded;
    }

    public void printPatientInfo(){

        System.out.println("id:"+patient.getPatientId());
        System.out.println("name:"+patient.getPatientName());
        System.out.println("patient problem:"+patient.getPatientProblem());
        System.out.println("patient address:"+patient.getPatientAddress());
        System.out.println("gender:"+patient.getPatientGender());
        System.out.println("age:"+patient.getAge());
        System.out.println("contact number:"+patient.getContactNumber());


    }


}
