package com.example.Student.Model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "training_programs")
public class TrainingEntity {

    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "programId")
private Long programId;

@Column(name = "programName")
private String programName;

@Column(name = "technology")
private String technology;

@Column(name = "courseLevel")
private String courseLevel;

@Column(name = "durationWeeks")
private Integer durationWeeks;

@Column(name = "totalHours")
private Integer totalHours;

@Column(name = "courseFee")
private Double courseFee;

@Column(name = "trainerName")
private String trainerName;

@Column(name = "programStatus")
private Boolean programStatus;

    public Long getProgramId() {
        return programId;
    }

    public void setProgramId(Long programId) {
        this.programId = programId;
    }

    public String getProgramName() {
        return programName;
    }

    public void setProgramName(String programName) {
        this.programName = programName;
    }

    public String getTechnology() {
        return technology;
    }

    public void setTechnology(String technology) {
        this.technology = technology;
    }

    public String getCourseLevel() {
        return courseLevel;
    }

    public void setCourseLevel(String courseLevel) {
        this.courseLevel = courseLevel;
    }

    public Integer getDurationWeeks() {
        return durationWeeks;
    }

    public void setDurationWeeks(Integer durationWeeks) {
        this.durationWeeks = durationWeeks;
    }

    public Integer getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(Integer totalHours) {
        this.totalHours = totalHours;
    }

    public Double getCourseFee() {
        return courseFee;
    }

    public void setCourseFee(Double courseFee) {
        this.courseFee = courseFee;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    public Boolean getProgramStatus() {
        return programStatus;
    }

    public void setProgramStatus(Boolean programStatus) {
        this.programStatus = programStatus;
    }
}