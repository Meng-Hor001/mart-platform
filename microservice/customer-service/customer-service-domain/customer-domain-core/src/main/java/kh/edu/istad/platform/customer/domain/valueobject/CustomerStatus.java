package kh.edu.istad.platform.customer.domain.valueobject;

public enum CustomerStatus {
    ACTIVE,
    SUSPENDED;

    public boolean canOrder(){
        return this == ACTIVE;
    }
}
