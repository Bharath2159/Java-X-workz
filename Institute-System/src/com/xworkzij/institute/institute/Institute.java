package com.xworkzij.institute.institute;

import com.xworkzij.institute.Trainer.Trainee;
import com.xworkzij.institute.Validate.TrainerValidation;

public class Institute {
    Trainee trainee;

    public  boolean  addTrainer(Trainee trainee){
        boolean  isTrainerAdded=false;
        TrainerValidation trainerValidation=new TrainerValidation();
        boolean result=trainerValidation.validateTrainer(trainee);

        if(result){
            isTrainerAdded=true;
        }else {
            System.out.println("not valid");
        }
        return isTrainerAdded;
    }

    public void printTrainer(Trainee trainee){

        System.out.println("Trainer id is:"+trainee.getTrainerId());
        System.out.println("Trainer name is:"+trainee.getTrainerName());
        System.out.println("specialization:"+trainee.getSpecialization());
        System.out.println("experience level:"+trainee.getExpertiseLevel());
        System.out.println("year of experience:"+trainee.getExperienceYears());
        System.out.println("contact number:"+trainee.getContactNumber());

    }

    }
