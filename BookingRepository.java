package com.example.eventmanagement.repository;
import com.example.eventmanagement.model.Booking;
import com.example.eventmanagement.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BookingRepository extends JpaRepository<Booking,Long> {
    long countByEvent(Event event);
    long countByEventId(Long eventId);
}
