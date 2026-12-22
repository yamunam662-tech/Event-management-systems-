Java

package com.example.Event.management.system;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@Controller
public class EventController {

    private final EventRepository eventRepository;
    private final BookingRepository bookingRepository;

    public EventController(EventRepository eventRepository,
                           BookingRepository bookingRepository) {
        this.eventRepository = eventRepository;
        this.bookingRepository = bookingRepository;
    }

    // Display all events
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("events", eventRepository.findAll());
        return "index";
    }

    // Create a new event
    @PostMapping("/events")
    public String createEvent(@ModelAttribute Event event) {
        eventRepository.save(event);
        return "redirect:/";
    }

    // Delete an event
    @PostMapping("/events/{id}/delete")
    public String deleteEvent(@PathVariable Long id) {
        eventRepository.deleteById(id);
        return "redirect:/";
    }

    // Open ticket booking page
    @GetMapping("/book/{id}")
    public String bookingPage(@PathVariable Long id, Model model) {
        Event event = eventRepository.findById(id).orElseThrow();
        model.addAttribute("event", event);
        return "book";
    }

    // Book tickets
    @PostMapping("/book/{id}")
    public String bookTicket(
            @PathVariable Long id,
            @RequestParam String attendeeName,
            @RequestParam String attendeeEmail,
            @RequestParam int ticketCount) {

        Event event = eventRepository.findById(id).orElseThrow();

        if (ticketCount < 1 || ticketCount > event.getTotalTickets()) {
            return "redirect:/book/" + id;
        }

        event.setTotalTickets(
            event.getTotalTickets() - ticketCount
        );
        eventRepository.save(event);

        Booking booking = new Booking();
        booking.setAttendeeName(attendeeName);
        booking.setAttendeeEmail(attendeeEmail);
        booking.setTicketCount(ticketCount);
        booking.setBookedAt(LocalDateTime.now());
        booking.setEvent(event);

        bookingRepository.save(booking);

        return "redirect:/attendees";
    }

    // Display attendees
    @GetMapping("/attendees")
    public String attendees(Model model) {
        model.addAttribute("bookings", bookingRepository.findAll());
        return "attendance";
    }

    // Display event calendar
    @GetMapping("/calendar")
    public String calendar(Model model) {
        model.addAttribute("events", eventRepository.findAll());
        return "calendar";
    }
}
