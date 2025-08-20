package com.xworkzij.institute;

import com.xworkzij.institute.Trainer.Trainee;
import com.xworkzij.institute.Validate.TrainerValidation;
import com.xworkzij.institute.institute.Institute;

public class InstituteRunner {

    public static void main(String[] args) {
        Trainee trainee = new Trainee();

        trainee.setContactNumber("8778685989");
        trainee.setExperienceYears(20);
        trainee.setExpertiseLevel("4*");
        trainee.setSpecialization("web design");
        trainee.setTrainerId(23);
        trainee.setTrainerName("Basu");

        Institute institute=new Institute();
        boolean result=institute.addTrainer(trainee);

        if(result){
            institute.printTrainer(trainee);

        }else {
            System.out.println("not valid");
        }
    }
}