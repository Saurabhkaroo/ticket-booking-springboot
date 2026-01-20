
	package com.tcs.demo.entity;

	import jakarta.persistence.*;

	@Entity
	@Table(name = "tickets")
	public class Ticket {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer ticketId;

	    private String status;
	    private Double ticketPrice;

	    @Embedded
	    private Passenger passenger;

	    public Ticket() {}

	    public Integer getTicketId() { return ticketId; }
	    public String getStatus() { return status; }
	    public Double getTicketPrice() { return ticketPrice; }
	    public Passenger getPassenger() { return passenger; }

	    public void setTicketId(Integer ticketId) { this.ticketId = ticketId; }
	    public void setStatus(String status) { this.status = status; }
	    public void setTicketPrice(Double ticketPrice) { this.ticketPrice = ticketPrice; }
	    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
	}


