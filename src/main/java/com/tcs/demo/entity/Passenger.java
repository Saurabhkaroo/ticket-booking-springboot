package com.tcs.demo.entity;


	import jakarta.persistence.Embeddable;

	@Embeddable
	public class Passenger {

	    private String name;
	    private String email;
	    private String source;
	    private String destination;

	    public Passenger() {}

	    public String getName() { return name; }
	    public String getEmail() { return email; }
	    public String getSource() { return source; }
	    public String getDestination() { return destination; }

	    public void setName(String name) { this.name = name; }
	    public void setEmail(String email) { this.email = email; }
	    public void setSource(String source) { this.source = source; }
	    public void setDestination(String destination) { this.destination = destination; }
	}


