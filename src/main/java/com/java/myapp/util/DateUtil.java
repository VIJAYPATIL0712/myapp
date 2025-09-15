package com.java.myapp.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;



    public class DateUtil {
        public static String format(LocalDateTime date) {
            return date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        }
    }


