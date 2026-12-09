package project;

public class Tenants {
	
	private String TenantsId;
	private String name;
    private String phone;
    private String roomNumber;
    double balanceDue;
	
	public Tenants(String tenantsId, String name, String phone, String roomNumber, double balanceDue) {
		super();
		TenantsId = tenantsId;
		this.name = name;
		this.phone = phone;
		this.roomNumber = roomNumber;
		this.balanceDue = balanceDue;
	}
	@Override
	public String toString() {
		return "Tenants [TenantsId=" + TenantsId + ", name=" + name + ", phone=" + phone + ", roomNumber=" + roomNumber
				+ ", balanceDue=" + balanceDue + "]";
	}
	
	
    public String getTenantsId() {
		return TenantsId;
	}
	public void setTenantsId(String tenantsId) {
		TenantsId = tenantsId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getRoomNumber() {
		return roomNumber;
	}
	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}
	public double getBalanceDue() {
		return balanceDue;
	}
	public void setBalanceDue(double balanceDue) {
		this.balanceDue = balanceDue;
	}


}
