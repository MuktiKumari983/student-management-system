package com.example.student_api_demo;

public class PerformanceExample {
    public static void main(String[] args){
        int totalRequests=1000;
        long startTime=System.nanoTime();
        for(int i=1;i<=totalRequests;i++){
            processRequests(i);
        }
        long endTime=System.nanoTime();
        long totalTime=endTime-startTime;
        double timeInSeconds=totalTime/1_000_000_000.0;
        double throughput=totalRequests/timeInSeconds;
        System.out.println("Total Requests: " + totalRequests);
        System.out.println("Total Time: " + timeInSeconds + " seconds");
        System.out.println("Throughput: " + throughput + " requests/second");
    }
    static void processRequests(int requestId){
        int result=requestId*2;
        try { Thread.sleep(1);
        } catch (InterruptedException ignored) {}
    }
}
