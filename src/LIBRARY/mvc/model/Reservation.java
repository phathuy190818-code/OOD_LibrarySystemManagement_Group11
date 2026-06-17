package LIBRARY.mvc.model;

import java.util.Date;

import LIBRARY.util.DateUtil;

public class Reservation {
	private String reservationID;
	private Book book;
	private Customer customer;
	private Date createdDate;
	private boolean active;

	public Reservation(String id, Book book, Customer customer, Date createdDate) {
		this.reservationID = id;
		this.book = book;
		this.customer = customer;
		this.createdDate = createdDate;
		this.active = true;
	}

	
	public String getReservationID() {
		return reservationID;
	}

	
	public void setReservationID(String reservationID) {
		this.reservationID = reservationID;
	}

	
	public Book getBook() {
		return book;
	}

	
	public Customer getCustomer() {
		return customer;
	}

	
	public Date getCreatedDate() {
		return createdDate;
	}

	
	public boolean isActive() {
		return active;
	}

	
	public void cancel() {
		this.active = false;
	}

	@Override
	public String toString() {
		return customer.getName() + " dat truoc sach " + book.getTitle() + " ngay " + DateUtil.format(createdDate);
	}
}
