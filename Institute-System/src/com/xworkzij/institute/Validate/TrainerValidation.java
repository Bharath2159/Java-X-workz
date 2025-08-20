package com.xworkzij.institute.Validate;

import com.xworkzij.institute.Trainer.Trainee;

public class TrainerValidation {

    Trainee trainee;

    public boolean validateTrainer(Trainee trainee){
        boolean isTrainerValid=false;

        boolean isTrainerIdValid=false;
        boolean isTrainerNameValid=false;
        boolean isTrainerSpecializationValid=false;
        boolean isExpertiseLevelValid=false;
        boolean isExperienceValid=false;
        boolean isTrainerConNumValid=false;

        if(trainee.getTrainerId()!=0){
            isTrainerIdValid=true;
        }else {
            System.out.println("not valid");
        }

        if (trainee.getTrainerName()!=null){
            isTrainerNameValid=true;
        }else {
            System.out.println("not valid");
        }

        if(trainee.getContactNumber()!=null){
            isTrainerConNumValid=true;
        }else {
            System.out.println("not valid");
        }
        if(trainee.getExperienceYears()!=0){
            isExperienceValid=true;
        }else {
            System.out.println("not valid");
        }
        if(trainee.getExpertiseLevel()!=null){
            isExpertiseLevelValid=true;
        }else {
            System.out.println("not valid");
        }

        if(trainee.getSpecialization()!=null){
            isTrainerSpecializationValid=true;
        }else {
            System.out.println("not valid");
        }

        if(isExperienceValid  && isTrainerIdValid  && isTrainerSpecializationValid && isTrainerNameValid && isExpertiseLevelValid && isTrainerConNumValid)
        {
            isTrainerValid=true;
        }else {
            System.out.println("not valid");
        }



        return isTrainerValid;
    }

}
