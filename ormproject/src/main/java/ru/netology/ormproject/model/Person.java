package ru.netology.ormproject.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class Person {

    @Column(name = "phone_number")
    protected long phone_number;

    @Column(name = "city_of_living")
    protected String city_of_living;

    @EmbeddedId
    protected PersonPrKey key;


    public Person(){}

    public long getPhone_number() {
        return phone_number;
    }

    public PersonPrKey getKey() {
        return key;
    }

    public String getCity_of_living() {
        return city_of_living;
    }

    public void setPhone_number(long phone_number) {
        this.phone_number = phone_number;
    }

    public void setCity_of_living(String city_of_living) {
        this.city_of_living = city_of_living;
    }

    public void setKey(PersonPrKey key) {
        this.key = key;
    }
}

