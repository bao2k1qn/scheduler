package com.sbs.user_service.controllers;

import com.sbs.user_service.dtos.requests.ApiResponse;
import com.sbs.user_service.dtos.requests.BookingRequest;
import com.sbs.user_service.dtos.responses.BookingResponse;
import com.sbs.user_service.services.BookingService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bookings")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Tag(name = "Booking Management", description = "APIs for booking management")
public class BookingController {
    BookingService bookingService;

    @PostMapping
    ApiResponse<BookingResponse> createBooking(@RequestBody @Valid BookingRequest bookingRequest) {
        return ApiResponse.<BookingResponse>builder()
                .result(bookingService.createBooking(bookingRequest))
                .build();
    }

    @GetMapping
    ApiResponse<List<BookingResponse>> findAllBookings() {
        return ApiResponse.<List<BookingResponse>>builder()
                .result(bookingService.getAllBookings())
                .build();
    }

    @GetMapping("/{bookingId}")
    ApiResponse<BookingResponse> findBookingById(@PathVariable("bookingId") String bookingId) {
        return ApiResponse.<BookingResponse>builder()
                .result(bookingService.getBooking(bookingId))
                .build();
    }
}
