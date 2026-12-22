package com.example.eventmanagement.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
@Entity
@Table(name="bookings")
public class Booking {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private Event event;
    @NotBlank private String attendeeName;
    @Email @NotBlank private String attendeeEmail;
    @Min(1) private int ticketCount;
    private LocalDateTime bookedAt;
    @PrePersist void onCreate(){bookedAt=LocalDateTime.now();}
    public Booking() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Event getEvent(){return event;} public void setEvent(Event event){this.event=event;}
    public String getAttendeeName(){return attendeeName;} public void setAttendeeName(String n){attendeeName=n;}
    public String getAttendeeEmail(){return attendeeEmail;} public void setAttendeeEmail(String e){attendeeEmail=e;}
    public int getTicketCount(){return ticketCount;} public void setTicketCount(int c){ticketCount=c;}
    public LocalDateTime getBookedAt(){return bookedAt;}
}
