public class Customer {
  private String name;
  private boolean isVIP;
  private String email;

  public Customer(String name, boolean isVIP, String email) {
    this.name = name;
    this.isVIP = isVIP;
    this.email = email;
  }

  public boolean isVIP() {
    return isVIP;
  }

  public String getName() {
    return name;
  }

  public String getEmail() {
    return email;
  }
}

