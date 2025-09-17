package com.example.lap_advcompro;

import androidx.room.TypeConverter;

import java.util.Date;

public class Converters {
    public static class converters {
        @TypeConverter
        public static Date fromTimestamp(Long value) {
            return value == null ? null : new Date(value);
        }

        @TypeConverter
        public static Long dateToTimestamp(Date date) {
            return date == null ? null : date.getTime();
        }
    }
}
