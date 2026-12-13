package com.karinderya.KarinderyaApi.model.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.security.Identity;

@Entity
@Table(name = "tb_meal")
public class Meal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mealId;

    @Column(name = "mealName",nullable = false)
    private String mealName;

    @NotBlank(message = "Meal name cannot be empty")
    @Column(name = "price", nullable=false)
    private BigDecimal price;


    public Meal(){}
    public Meal(String mealName, BigDecimal price){
        this.mealName = mealName;
        this.price= price;
    }

    public Long getMealId() {
        return mealId;
    }

    public String getMealName() {
        return mealName;
    }

    public void setMealName(String mealName) {
        this.mealName = mealName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
