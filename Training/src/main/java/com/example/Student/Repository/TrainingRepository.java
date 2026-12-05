package com.example.Student.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Student.Model.TrainingEntity;

public interface TrainingRepository  extends JpaRepository<TrainingEntity,Integer>{

    
}