package Com.shaninfotech.springframeWorkApp.beanLifecycleScope;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class PaymentTransaction {
	
	private static final AtomicInteger COUNTER = new AtomicInteger(1000);
	
	private final String transactionId;
	private Customer customer;
	private BigDecimal amount;
	private String status;
	
	public PaymentTransaction() {
	this.transactionId="TXN"+ COUNTER.incrementAndGet();
	this.status="CREATED";
	System.out.println("-> new PaymentTransaction Created:"+transactionId);
	}
	
	// Init callbacks DO run for prototype beans, on every creation
    @PostConstruct
    public void init() {
        System.out.println(" --> @PostConstruct on " + transactionId);
    }

    // The container NEVER calls this for a prototype bean
    @PreDestroy
    public void cleanup() {
        System.out.println(" --> @PreDestroy on " + transactionId);
    }

    public void markCompleted() {
        this.status = "COMPLETED";
    }

    public String getTransactionId() {
        return transactionId;
    }

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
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
		return "PaymentTransaction [transactionId=" + transactionId + ", customer=" + customer + ", amount=" + amount
				+ ", status=" + status + "]";
	}

	
	

    
}
	


