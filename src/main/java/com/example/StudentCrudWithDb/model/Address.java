package com.example.StudentCrudWithDb.model;

public class Address {
    private String houseNumber;
    private String landMark;
    private String city;
    private Integer pinCode;

    public Address(){}
    public void setHouseNumber(String houseNumber) {
        this.houseNumber = houseNumber;
    }

    public void setLandMark(String landMark) {
        this.landMark = landMark;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setPinCode(Integer pinCode) {
        this.pinCode = pinCode;
    }


    public String getHouseNumber(){
        return houseNumber;
    }
    public String getLandMark(){
        return landMark;
    }

    public String getCity(){
        return city;
    }
    public Integer getPinCode(){
        return pinCode;
    }

    public Address(Builder builder){
        this.houseNumber= builder.houseNumber;
        this.landMark= builder.landMark;
        this.city=builder.city;
        this.pinCode= builder.pinCode;

    }

    public static class Builder{
        private String houseNumber;
        private String landMark;
        private String city;
        private Integer pinCode;

        public Builder houseNumber(String houseNumber){
            this.houseNumber=houseNumber;
            return this;
        }
        public Builder landMark(String landMark){
            this.landMark=landMark;
            return this;
        }
        public Builder city(String city){
            this.city=city;
            return this;
        }
        public Builder pinCode(Integer pinCode){
            this.pinCode=pinCode;
            return this;
        }
        public Address build(){
            return new Address(this);
        }
    }

    @Override
    public String toString() {
        return "Address{" +
                "houseNumber='" + houseNumber + '\'' +
                ", landMark='" + landMark + '\'' +
                ", city='" + city + '\'' +
                ", pinCode=" + pinCode +
                '}';
    }
}
