package com.sbs.user_service.services;

import com.sbs.user_service.dtos.requests.BookingRequest;
import com.sbs.user_service.dtos.responses.BookingResponse;
import com.sbs.user_service.entities.Booking;
import com.sbs.user_service.enums.BookingStatus;
import com.sbs.user_service.exceptions.AppException;
import com.sbs.user_service.exceptions.ErrorCode;
import com.sbs.user_service.mappers.BookingMapper;
import com.sbs.user_service.repositories.BookingRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BookingService {

    BookingRepository bookingRepository;
    BookingMapper bookingMapper;

    public BookingResponse createBooking(BookingRequest bookingRequest) {
        Booking newBooking = bookingMapper.toBooking(bookingRequest);
        newBooking.setStatus(BookingStatus.PENDING);

        BookingResponse bookingResponse = bookingMapper.toBookingResponse(bookingRepository.save(newBooking));
        return bookingResponse;
    };

    public List<BookingResponse> getAllBookings() {
        List<Booking> bookings = bookingRepository.findAll();
        return bookings.stream()
                .map(bookingMapper::toBookingResponse)
                .toList();
    }

    public BookingResponse getBooking(String bookingId) {
        Booking foundBooking = bookingRepository.findByBookingId(bookingId)
                .orElseThrow(() -> new AppException(ErrorCode.BOOKING_NOT_EXISTED));
        return bookingMapper.toBookingResponse(foundBooking);
    }


}