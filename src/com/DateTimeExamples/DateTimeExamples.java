package com.DateTimeExamples;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateTimeExamples {

    //LocalDate,LocalDateTime
    //ZonalDate
    //DateTimeFormatter
    //ChronoUnit
    //Instant,Duration,Period
    public static void main(String[] args) {

        ZonedDateTime asia = ZonedDateTime.now(ZoneId.of("Asia/Aden"));
        ZonedDateTime zdate2 = ZonedDateTime.now(ZoneId.systemDefault());
        System.out.println(zdate2);

        //DateTimeFormatter
        String time="11-02-2024 12:23:34";
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        LocalDateTime ldt = LocalDateTime.parse(time, dateTimeFormatter);
        System.out.println(ldt);

        LocalDate localDate = LocalDate.of(2024, 02, 22);
        LocalDate localDate1 = LocalDate.of(2022, 04, 22);
        long between = ChronoUnit.MONTHS.between(localDate, localDate1);
        System.out.println(between);


    }
}
