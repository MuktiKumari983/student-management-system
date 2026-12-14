package com.example.student_api_demo;

public class FailoverExample {
    public static void main(String[] args){
        boolean primaryServerAvailable=false;
        boolean backupServerAvailable=true;
        if(primaryServerAvailable){
            System.out.println("Request handled by Primary Server");
        } else if (backupServerAvailable) {
            System.out.println("Primary failed. Switching to Backup Server");
            System.out.println("Request handled by Backup Server");
        }
        else{
            System.out.println("All servers are unavailable");
        }
        }
    }
