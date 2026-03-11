package com.nageoffer.onecoupon.merchant.admin.task;

import com.github.javafaker.Address;
import com.github.javafaker.Faker;
import com.github.javafaker.PhoneNumber;
import org.junit.jupiter.api.Test;

import java.util.Locale;

public class FakerTests {

    @Test
    public void testFaker() {
        
        Faker faker = new Faker(Locale.CHINA);

        String chineseName = faker.name().fullName();
        System.out.println("中文名: " + chineseName);

        PhoneNumber phoneNumber = faker.phoneNumber();
        String mobileNumber = phoneNumber.cellPhone();
        System.out.println("手机号: " + mobileNumber);

        String email = faker.internet().emailAddress();
        System.out.println("电子邮箱: " + email);

        Address address = faker.address();
        String fullAddress = address.country() + " " + address.state() + " " + address.city() + " " + address.streetAddress();
        System.out.println("住址: " + fullAddress);
    }
}
