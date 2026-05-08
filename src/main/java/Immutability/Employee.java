package Immutability;

public final class Employee {

    private final int id;
    private final Address address;

    public Employee(int id , Address address){
        this .id = id;
        this.address = new Address(address.getHouseNumber(), address.getAddress());
    }

    public int getId() {
        return id;
    }

    public Address getAddress() {
        return new Address(address.getHouseNumber(),address.getAddress());
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", address=" + address +
                '}';
    }
}
