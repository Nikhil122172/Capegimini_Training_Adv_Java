package com.example.demo.controller;

public class EmployeeNotFoundException extends RuntimeException{
    EmployeeNotFoundException(String message){
        super(message);
    }
}
