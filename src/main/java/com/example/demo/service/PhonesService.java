package com.example.demo.service;

import com.example.demo.model.Phones;

import java.util.List;

public interface PhonesService {

    List<Phones> findPhonesWithTwoOne();

    Phones save(Phones phone);

    List<Phones> findPhones();

    Phones getMaxPricePhone();

    List<Phones> findUsedPhones(Boolean isUsed);

    List<Phones> getPlusPrice();

    Phones getMaxWithMin();

    List<Phones> usedNegative();

    Integer totalSumUsedPhones();

    Integer totalsSumNegativePhones();

    List<Phones> reversePrice();

    List<Phones> minMaxReverse();

    Integer totalPhonePrice();

    Integer getAveragePrice();

    Integer getTotalMinMax();

    Phones findByIdChangePrice(int id, int price);
}
