package com.example.StudentCrudWithDb.response;

public class StudentResponse {
    private boolean success;
    private String message;
    private Object data;

    public StudentResponse(Builder builder){
        this.message=builder.message;
        this.success=builder.success;
        this.data=builder.data;
    }
    public boolean isSuccess(){
        return success;
    }
    public String getMessage(){
        return message;
    }
    public Object getData(){
        return data;
    }
    public static class Builder{
        private boolean success;
        private String message;
        private Object data;

        public Builder success(boolean success){
            this.success=success;
            return this;
        }
        public Builder message(String message){
            this.message=message;
            return this;
        }
        public Builder data(Object data){
            this.data=data;
            return this;
        }
        public StudentResponse build(){
            return new StudentResponse(this);
        }


    }
}
