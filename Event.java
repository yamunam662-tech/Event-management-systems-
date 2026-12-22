package com.example.eventmanagement.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@Table(name="events")
public class Event {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String name;
    @NotBlank private String location;
    @NotNull private LocalDate eventDate;
    @NotNull private LocalTime eventTime;
    @NotBlank @Column(length=1500) private String description;
    @Min(1) private int ticketPrice;
    @Min(1) private int totalTickets;
    public Event() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getLocation(){return location;} public void setLocation(String location){this.location=location;}
    public LocalDate getEventDate(){return eventDate;} public void setEventDate(LocalDate eventDate){this.eventDate=eventDate;}
    public LocalTime getEventTime(){return eventTime;} public void setEventTime(LocalTime eventTime){this.eventTime=eventTime;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public int getTicketPrice(){return ticketPrice;} public void setTicketPrice(int ticketPrice){this.ticketPrice=ticketPrice;}
    public int getTotalTickets(){return totalTickets;} public void setTotalTickets(int totalTickets){this.totalTickets=totalTickets;}
}
