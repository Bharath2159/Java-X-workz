package com.xworkz.Hospital;

import com.xworkz.Hospital.Hospital.Hospital;
import com.xworkz.Hospital.Patient.Patient;

public class HospitalRunner {

    public static void main(String[] args) {
        Patient patient=new Patient();

        patient.setPatientId(1);
        patient.setPatientName("suresh");
        patient.setAge(22);
        patient.setPatientAddress("bengaluru");
        patient.setContactNumber(767787867);
        patient.setPatientProblem("cold");
        patient.setPatientGender("male");

        Hospital hospital=new Hospital();

        boolean result=hospital.addPatient(patient);

        if(result){
            hospital.printPatientInfo();
        }


    }



}
