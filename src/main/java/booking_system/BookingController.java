package booking_system;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // 1. ყველა ჯავშნის წამოღება
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // 2. ახალი ჯავშნის შექმნა
    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {
        if (booking.getStatus() == null || booking.getStatus().isEmpty()) {
            booking.setStatus("მოლოდინში");
        }
        return bookingRepository.save(booking);
    }

    // 3. ჯავშნის დადასტურება (PUT /api/bookings/{id}/confirm)
    @PutMapping("/{id}/confirm")
    public Booking confirmBooking(@PathVariable Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ჯავშანი ვერ მოიძებნა"));
        booking.setStatus("დადასტურებული");
        return bookingRepository.save(booking);
    }

    // 4. ჯავშნის წაშლა
    @DeleteMapping("/{id}")
    public void deleteBooking(@PathVariable Long id) {
        bookingRepository.deleteById(id);
    }
}