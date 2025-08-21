package com.project.Telecom.Entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table

public class Recharge {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Long id;
	
	@Column(nullable=false)
	Date date;
	@Column(nullable=false)
	int amount;
	@Column(nullable=false)
	Status status;
	 @ManyToOne
	    @JoinColumn(name = "user_id")
	    private User user;

	    @ManyToOne()
	    @JoinColumn(name = "plan_id")
	    private Plan plan;

		@Override
		public String toString() {
			return "Recharge [id=" + id + ", date=" + date + ", amount=" + amount + ", status=" + status + ", user="
					+ user + ", plan=" + plan + "]";
		}

		public Recharge(Long id, Date date, int amount, Status status, User user, Plan plan) {
			super();
			this.id = id;
			this.date = date;
			this.amount = amount;
			this.status = status;
			this.user = user;
			this.plan = plan;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Date getDate() {
			return date;
		}

		public void setDate(Date date) {
			this.date = date;
		}

		public int getAmount() {
			return amount;
		}

		public void setAmount(int amount) {
			this.amount = amount;
		}

		public Status getStatus() {
			return status;
		}

		public void setStatus(Status status) {
			this.status = status;
		}

		public User getUser() {
			return user;
		}

		public void setUser(User user) {
			this.user = user;
		}

		public Plan getPlan() {
			return plan;
		}

		public void setPlan(Plan plan) {
			this.plan = plan;
		}

		public Recharge() {
			//super();
			// TODO Auto-generated constructor stub
		}
}
