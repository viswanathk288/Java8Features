package com.completableFutureExamples;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class CompletableFutureBasics {

    //SupplyAsync
    //runAsync
    //callback functions -- thenRun(),thenAccept(),thenApply()

    public static CompletableFuture<String> supplyAsyncExample(){
        return  CompletableFuture.supplyAsync(()->{
            // call remote service or an external API
            sleep(2);
            return "Hello World";
        });
    }

    public static CompletableFuture runAsync(){
        return  CompletableFuture.runAsync(()->{
            // perform some action and it doesnt return any response
            System.out.println("Running Async task");
        });
    }

    public static  void sleep(int time){
        try {
            TimeUnit.SECONDS.sleep(time);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static void main(String[] args) {

        supplyAsyncExample().thenRun(()->{
            System.out.println("Call back function that doesnt take response of Async task execution it just performs an action");
        });
        supplyAsyncExample().thenAccept((respose)->{
            System.out.println("Response from Async task"+respose);
            System.out.println("this call back function gets the response of async task and performs some action");
        });
        CompletableFuture<String> stringCompletableFuture = supplyAsyncExample().thenApply((response) -> {
            System.out.println("Response from Async task"+response);
            System.out.println("call back function that gets the response of async task and performs an action and again this call back function returns some return value");
            return response.toUpperCase();
        });
        System.out.println(stringCompletableFuture.join());


    }
}
