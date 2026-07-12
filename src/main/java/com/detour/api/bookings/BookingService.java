package com.detour.api.bookings;

// 🔗 High-level explicit connections directly to your actual users package files
import com.detour.api.users.User;
import com.detour.api.users.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public Booking processBookingAndPayouts(Booking booking) {
        // Saves booking directly into your local PostgreSQL instance
        Booking savedBooking = bookingRepository.save(booking);

        // 1. Process Platform Admin Share (15%)
        Optional<User> adminOpt = userRepository.findFirstByRole("ADMIN");
        if (adminOpt.isPresent()) {
            User admin = adminOpt.get();
            admin.setWalletBalance(admin.getWalletBalance().add(booking.getCommissionRetained()));
            userRepository.save(admin);
        }

        // 2. Process Guide Share (85%)
        Optional<User> guideOpt = userRepository.findFirstByRole("GUIDE");
        if (guideOpt.isPresent()) {
            User guide = guideOpt.get();
            guide.setWalletBalance(guide.getWalletBalance().add(booking.getGuidePayout()));
            guide.setEarnings(guide.getEarnings().add(booking.getGuidePayout()));
            guide.setTouristsEnrolled(guide.getTouristsEnrolled() + 1);
            userRepository.save(guide); // 👈 This will now save flawlessly!
        }

        return savedBooking;
    }
}