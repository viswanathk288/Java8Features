package com.completableFutureExamples;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureThencombine {
    public static CompletableFuture<String> asyncTask1(){
        return CompletableFuture.supplyAsync(()->{
            return "hello";
        });
    }

    public static CompletableFuture<String> asyncTask2(){
        return CompletableFuture.supplyAsync(()->{
            return "world";
        });
    }


    public static void main(String[] args) {
        CompletableFuture<String> stringCompletableFuture = asyncTask1().thenCombine(asyncTask2(), (str1, str2) -> str1 + " + " + str2);
        System.out.println(stringCompletableFuture.join());
    }
}
