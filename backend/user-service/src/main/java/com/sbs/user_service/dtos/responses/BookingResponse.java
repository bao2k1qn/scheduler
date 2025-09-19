package com.sbs.user_service.dtos.responses;

import com.sbs.user_service.enums.BookingStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalTime;
import java.util.Locale;

@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookingResponse {
    String bookingId;
    String userId;
    String venueId;
    String fieldId;
    Locale date;
    LocalTime startTime;
    LocalTime endTime;
    BookingStatus status;
}
