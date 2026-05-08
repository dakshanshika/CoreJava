package Immutability;

public class Address {
    private int houseNumber;
    private String address;

    public Address(int houseNumber, String address) {
        this.houseNumber = houseNumber;
        this.address = address;
    }

    public int getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(int houseNumber) {
        this.houseNumber = houseNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Address{" +
                "houseNumber=" + houseNumber +
                ", address='" + address + '\'' +
                '}';
    }
}
