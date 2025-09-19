package com.sbs.user_service.mappers;

import com.sbs.user_service.dtos.requests.BookingRequest;
import com.sbs.user_service.dtos.responses.BookingResponse;
import com.sbs.user_service.entities.Booking;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingMapper {
    Booking toBooking(BookingRequest request);

    BookingResponse toBookingResponse(Booking booking);
}
