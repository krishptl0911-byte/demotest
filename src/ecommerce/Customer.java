package ecommerce;

public class Customer {
    private String name;
    private String email;
    private boolean isVip;
    private String country;

    public Customer(String name, String email, boolean isVip, String country) {
        this.name = name;
        this.email = email;
        this.isVip = isVip;
        this.country = country;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public boolean isVip() { return isVip; }
    public String getCountry() { return country; }
}
