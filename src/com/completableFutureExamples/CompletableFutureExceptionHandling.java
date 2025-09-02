package com.completableFutureExamples;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExceptionHandling {

    public static void main(String[] args) {

        CompletableFuture<String> stringCompletableFuture = CompletableFuture.supplyAsync(() -> {
           // int i = 2/0;
            return "hello world";
        }).exceptionally(ex->{
            return "exception raised during processing of Async Task";
        });

       // System.out.println(stringCompletableFuture.join());

        CompletableFuture<String> stringCompletableFuture1 = CompletableFuture.supplyAsync(() -> {
            //int i = 2 / 0;
            return "hello world";
        }).handle((result,ex)->{
            if(ex!=null){
                return "exception raised ";
            }
            else{
                return result;
            }
        });

        System.out.println(stringCompletableFuture1.join());
    }
}
