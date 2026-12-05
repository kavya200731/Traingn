package com.example.Student.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import com.example.Student.Model.TrainingEntity;
import com.example.Student.Service.TrainingService;

@CrossOrigin (origins = "*")
@RestController 
@RequestMapping ("/api/Trainings")
public class TrainingController {
    
    private TrainingService service;

    public TrainingController(TrainingService service){
        this.service = service;
    }

    @GetMapping("/Test")
    public String getMethodName() {
        return "Working";
    }
    
    //post single service
    @PostMapping("/add")
    public TrainingEntity postService(@RequestBody TrainingEntity entity) {
        
        return service.PostService(entity);
    }

    //get all
    @GetMapping("/Total-training")
    public List<TrainingEntity> getAllServices() {
        return service.Getservices();
    }
    
    //get by id
    @GetMapping("/Training/{id}")
    public TrainingEntity getMethodName(@PathVariable int id) {
        return service.GetById(id);
    }

    //update bu id
    @PutMapping("/Update-training/{id}")
    public TrainingEntity Update(@PathVariable int id, @RequestBody TrainingEntity entity) {
        
        return service.updateItem(id,entity);
    }
    

    //deteke by id
    @DeleteMapping("/Delete-training/{id}")
    public void DeleteById(@PathVariable int id){
        service.DeleteById(id);
    }


}
