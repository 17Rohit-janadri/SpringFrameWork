package Com.shaninfotech.springframeWorkApp.beanLifecycleScope;

public class Customer {

	private String customerId;
	private String name;
	private String city;
	private String accountNumber;

	public Customer(String customerId, String name, String city, String accountNumber) {
		this.customerId = customerId;
		this.name = name;
		this.city = city;
		this.accountNumber = accountNumber;
	}

	public String getCustomerId() {
		return customerId;
	}

	public String getName() {
		return name;
	}

	public String getCity() {
		return city;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", name=" + name + ", city=" + city + ", accountNumber="
				+ accountNumber + "]";
	}

}
