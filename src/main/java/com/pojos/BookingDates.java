package com.pojos;

import java.util.Date;

public class BookingDates {

	private Date checkin;
	private Date checkout;
	
	public BookingDates() {
		
	}
	
	public BookingDates(Date cin,Date cout) {
		setCheckin(cin);
		setCheckout(cout);
	}

	public Date getCheckin() {
		return checkin;
	}

	public void setCheckin(Date checkin) {
		this.checkin = checkin;
	}

	public Date getCheckout() {
		return checkout;
	}

	public void setCheckout(Date checkout) {
		this.checkout = checkout;
	}

}
