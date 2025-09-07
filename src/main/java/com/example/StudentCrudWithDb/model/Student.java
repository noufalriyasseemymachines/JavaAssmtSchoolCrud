package com.example.StudentCrudWithDb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
@Document(collection = "students")
public class Student {
    @Id
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String id;
    private String name;
    private Address address ;
    private List<String> skills;
    private String gender;

    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public Address getAddress(){
        return address;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public List<String> getSkills(){
        return skills;
    }
    public String getGender(){
        return gender;
    }
    public Student(){}
    public Student(Builder builder){
        this.id=builder.id;
        this.name= builder.name;
        this.address=builder.address;
        this.skills=builder.skills;
        this.gender=builder.gender;
    }
    public static class Builder{
        private String id;
        private String name;
        private Address address;
        private List<String> skills;
        private String gender;

        public Builder id(String id){
             this.id=id;
             return this;
        }
        public Builder name(String name){
            this.name=name;
            return this;
        }
        public Builder address(Address address){
            this.address=address;
            return this;
        }
        public Builder skills(List<String> skills){
            this.skills=skills;
            return this;
        }
        public Builder gender(String gender){
            this.gender=gender;
            return this;
        }
        public Student build(){
            return new Student(this);
        }
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", address=" + address +
                ", skills=" + skills +
                ", gender='" + gender + '\'' +
                '}';
    }
}
