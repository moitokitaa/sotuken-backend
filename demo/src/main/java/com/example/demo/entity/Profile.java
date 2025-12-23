package com.example.demo.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;

import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;

@Entity

public class Profile {

   @Id

   @GeneratedValue(strategy = GenerationType.IDENTITY)

   private Long id;

   private String introduction;

   public Long getId() {

      return id;

   }

   public String getIntroduction() {

      return introduction;

   }

   public void setIntroduction(String introduction) {

      this.introduction = introduction;

   }

}
