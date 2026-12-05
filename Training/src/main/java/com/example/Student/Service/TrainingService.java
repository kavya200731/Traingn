package com.example.Student.Service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.example.Student.DAO.TrainingDAO;
import com.example.Student.Model.TrainingEntity;

@Service 
public class TrainingService {
    
     
    private TrainingDAO dao;

    public TrainingService(TrainingDAO dao){
        this.dao = dao;
    }

    public TrainingEntity PostService(TrainingEntity entity){
        return dao.addPost(entity);
    }

    public List<TrainingEntity> Getservices(){
        return dao.GetALL();
    }

    public void DeleteById(int id){
        dao.DeleteById(id);
    }

    public TrainingEntity updateItem(int id, TrainingEntity entity){
        return dao.updateEntity(id,entity);
    }

    public TrainingEntity GetById(int id){
        return dao.getBYID(id);
    }

}
