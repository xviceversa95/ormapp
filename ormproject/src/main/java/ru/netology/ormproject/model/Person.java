package ru.netology.ormproject.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class Person {

    @Column(name = "phone_number")
    protected long phoneNumber;

    @Column(name = "city_of_living")
    protected String cityOfLiving;

    @EmbeddedId
    protected PersonPrKey key;


    public Person(){}

    public long getPhone_number() {
        return phoneNumber;
    }

    public PersonPrKey getKey() {
        return key;
    }

    public String getCity_of_living() {
        return cityOfLiving;
    }

    public void setPhone_number(long phone_number) {
        this.phoneNumber = phone_number;
    }

    public void setCity_of_living(String city_of_living) {
        this.cityOfLiving = city_of_living;
    }

    public void setKey(PersonPrKey key) {
        this.key = key;
    }
}

