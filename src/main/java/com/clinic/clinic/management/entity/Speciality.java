/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.clinic.clinic.management.entity;

/**
 *
 * @author mhlul
 */

import jakarta.persistence.*;

@Entity
@Table(name = "Specialities")
public class Speciality {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(name = "speciality_id")
    private Integer specialityId;

    @Column(name = "name")
    private String name;

    @Column(name = "years_operating")
    private Integer yearsOperating;

    public Integer getSpecialityId() {
        return specialityId;
    }

    public void setSpecialityId(Integer specialityId) {
        this.specialityId = specialityId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getYearsOperating() {
        return yearsOperating;
    }

    public void setYearsOperating(Integer yearsOperating) {
        this.yearsOperating = yearsOperating;
    }
}
