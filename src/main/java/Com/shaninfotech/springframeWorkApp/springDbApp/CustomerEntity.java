package Com.shaninfotech.springframeWorkApp.springDbApp;

import javax.persistence.*;

@Entity
@Table(name = "customer")
public class CustomerEntity {
	@Id
	@Column(name="customer_id")
	private String customerid;
	
	@Column(nullable = false)
	private String name;
	
	@Column(nullable = false)
	private String city;
	
	@Column(name="account_number",nullable=false)
	private String accountnumber;
	
	public CustomerEntity() {
		// TODO Auto-generated constructor stub
	}

	public CustomerEntity(String customerid, String name, String city, String accountnumber) {
		this.customerid = customerid;
		this.name = name;
		this.city = city;
		this.accountnumber = accountnumber;
	}

	public String getCustomerid() {
		return customerid;
	}

	public void setCustomerid(String customerid) {
		this.customerid = customerid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getAccountnumber() {
		return accountnumber;
	}

	public void setAccountnumber(String accountnumber) {
		this.accountnumber = accountnumber;
	}

	@Override
	public String toString() {
		return "CustomerEntity [customerid=" + customerid + ", name=" + name + ", city=" + city + ", accountnumber="
				+ accountnumber + "]";
	}
	
	

}
