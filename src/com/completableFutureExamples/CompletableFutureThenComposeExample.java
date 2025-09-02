package com.completableFutureExamples;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureThenComposeExample {

    public static CompletableFuture<String> asyncTask1(){
        return CompletableFuture.supplyAsync(()->{
            return "hello";
        });
    }

    public static CompletableFuture<String> asyncTask2(String msg){
        return CompletableFuture.supplyAsync(()->{
            return msg+ "+ "+"world";
        });
    }


    public static void main(String[] args) throws ExecutionException, InterruptedException {

        CompletableFuture<String> stringCompletableFuture = asyncTask1().thenCompose(str -> asyncTask2(str));

        System.out.println(stringCompletableFuture.join());
    }
}
