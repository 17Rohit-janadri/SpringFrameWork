package Com.shaninfotech.springframeWorkApp.springDbApp;



import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = " payment_txn")
public class PaymentEntity {
	
	@Id
	@Column(name = " txn_id")
	private String transactionId;
	
	@ManyToOne
	@JoinColumn(name="customer",nullable = false)
	private CustomerEntity customerEntity;
	
	@Column(nullable=false)
	private BigDecimal amount;
	
	@Column(nullable=false)
	private String status;
	
	protected PaymentEntity() {
		
	}

	public PaymentEntity(String transactionId, CustomerEntity customerEntity, BigDecimal amount) {
		this.transactionId = transactionId;
		this.customerEntity = customerEntity;
		this.amount = amount;
		this.status = "CREATED";
		
	}
	
	public void markCompleted() {
		this.status="COMPLETED";
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public CustomerEntity getCustomerEntity() {
		return customerEntity;
	}

	public void setCustomerEntity(CustomerEntity customerEntity) {
		this.customerEntity = customerEntity;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "PaymentEntity [transactionId=" + transactionId + ", customerEntity=" + customerEntity + ", amount="
				+ amount + ", status=" + status + "]";
	}
	
	

}
