package cz.znakozrout.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import java.math.BigInteger;

@Entity
public class Counter {

    @Id
    private int id = 1;

    @Column(name = "counter_value", precision = 10000)
    private BigInteger value = BigInteger.ZERO;

    public int getId() {
        return id;
    }

    public BigInteger getValue() {
        return value;
    }

    public void setValue(BigInteger value) {
        this.value = value;
    }
}