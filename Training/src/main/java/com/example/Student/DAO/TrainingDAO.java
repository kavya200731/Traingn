package com.example.Student.DAO;

import java.util.*;
import org.springframework.stereotype.Component;

import com.example.Student.Model.TrainingEntity;
import com.example.Student.Repository.TrainingRepository;

@Component 
public class TrainingDAO {
    
    private TrainingRepository repo;

    public TrainingDAO(TrainingRepository repo){
        this.repo = repo;
    }

    //add
    public TrainingEntity addPost(TrainingEntity entity){
        return repo.save(entity);
    }

    //delete 
    public void DeleteById(int id){
        repo.deleteById(id);
    }

    //getall
    public List<TrainingEntity> GetALL(){
        return repo.findAll();
    }

    public TrainingEntity getBYID(int id){
        return repo.findById(id).get();
    }

    //update
     public TrainingEntity updateEntity(int id, TrainingEntity entity){
        TrainingEntity olData = repo.findById(id).orElseThrow();

        olData.setProgramName(entity.getProgramName());
        olData.setTechnology(entity.getTechnology());
        olData.setCourseLevel(entity.getCourseLevel());
        olData.setDurationWeeks(entity.getDurationWeeks());
        olData.setTotalHours(entity.getTotalHours());
        olData.setCourseFee(entity.getCourseFee());
        olData.setTrainerName(entity.getTrainerName());
        olData.setProgramStatus(entity.getProgramStatus());

        return repo.save(olData);
    }
}
