package com.example.demo.service;

import com.example.demo.exception.PhonesNotFoundException;
import com.example.demo.model.Phones;
import com.example.demo.repository.PhonesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class PhonesServiceImpl implements PhonesService {
    private PhonesRepository phonesRepository;

    @Autowired
    PhonesServiceImpl(PhonesRepository phonesRepository) {
        this.phonesRepository = phonesRepository;
    }


    @Override
    public Phones save(Phones phone) {
        return phonesRepository.save(phone);
    }

    @Override
    public List<Phones> findPhones() {
        return phonesRepository.findAll();
    }

    @Override
    public List<Phones> findPhonesWithTwoOne() {

        List<Phones> allPhones = phonesRepository.findAll();
        ArrayList<Phones> filteredPhones = new ArrayList<>();

        for (Phones phone : allPhones) {
            if (phone.getModelName() != null && phone.getModelName().contains("11")) {
                filteredPhones.add(phone);
            }
        }

        return filteredPhones;
    }

    /**
     * Find max Phone price
     *
     * @return The phone with max price
     */
    @Override
    public Phones getMaxPricePhone() {
        Phones max = phonesRepository.findAll().stream()
                .max(Comparator.comparing(e -> e.getPrice()))
                .orElseThrow(() -> new PhonesNotFoundException("Phone not found"));
        return max;
    }

    @Override
    public List<Phones> findUsedPhones(Boolean isUsed) {
        List<Phones> allPhones = phonesRepository.findAll();
        if (isUsed == null) {
            return allPhones;
        }
        List<Phones> filteredPhones = new ArrayList<>();
        for (Phones phone : allPhones) {

            if (phone.getIsUsed() == isUsed) {
                filteredPhones.add(phone);
            }
        }
        return filteredPhones;
    }

    /**
     * Find minus price and fix it to plus price
     *
     * @return The Phone with plus price
     */
    @Override
    public List<Phones> getPlusPrice() {
        List<Phones> allPhones = phonesRepository.findAll();
        ArrayList<Phones> phonesArrayList = new ArrayList<>();

        for (Phones phones : allPhones) {
            if (phones.getPrice() < 0) {
                phones.setPrice(phones.getPrice() * -1);
                phonesArrayList.add(phones);
            }
        }
        return phonesArrayList;
    }

    @Override
    public Phones getMaxWithMin() {
        List<Phones> allPhones = phonesRepository.findAll();

        Phones maxPhonePrice = null;
        Phones minPhonePrice = allPhones.get(0);
        int max = 0;
        int min = allPhones.get(0).getPrice();

        for (Phones phone : allPhones) {
            if (phone.getPrice() > max) {
                maxPhonePrice = phone;
                max = phone.getPrice();
            }

            if (phone.getPrice() < min) {
                minPhonePrice = phone;
                min = phone.getPrice();
            }


        }
        int negative = minPhonePrice.getPrice();
        maxPhonePrice.setPrice(-negative);
        return maxPhonePrice;
    }

    @Override
    public List<Phones> usedNegative() {
        List<Phones> allPhones = phonesRepository.findAll();
        ArrayList<Phones> arrayListPhone = new ArrayList<>();
        for (Phones phones : allPhones) {
            if (phones.getPrice() < 0) {
                phones.setUsed(true);
                arrayListPhone.add(phones);
            }
        }
        return arrayListPhone;
    }

    @Override
    public Integer totalSumUsedPhones() {
        List<Phones> allPhones = phonesRepository.findAll();
        int totalSum = 0;

        for (Phones phones : allPhones) {
            if (phones.getIsUsed() == true) {
                totalSum += phones.getPrice();
            }
        }

        return totalSum;
    }

    @Override
    public Integer totalsSumNegativePhones() {
        List<Phones> allPhones = phonesRepository.findAll();
        int totalSumNeg = 0;

        for (Phones phone : allPhones) {
            if (phone.getPrice() < 0) {
                totalSumNeg += phone.getPrice();
            }
        }

        return totalSumNeg;
    }

    @Override
    public List<Phones> reversePrice() {
        List<Phones> allPhones = phonesRepository.findAll();
        ArrayList<Phones> phonesArrayList = new ArrayList<>();
        String emptyPrice = "";
        for (Phones phones : allPhones) {
            String price = phones.getPrice() + "";
            for (int i = price.length() - 1; i >= 0; i--) {
                emptyPrice += price.charAt(i);
            }
            phones.setPrice(Integer.parseInt(emptyPrice));
            phonesArrayList.add(phones);
        }

        return phonesArrayList;
    }

    @Override
    public List<Phones> minMaxReverse() {
        List<Phones> allPhones = phonesRepository.findAll();
        ArrayList<Phones> phonesArrayList = new ArrayList<>();

        String emptyPriceMax = "";
        String emptyPriceMin = "";

        Phones phonesMax = null;
        Phones phonesMin = allPhones.get(0);

        int maxPrice = 0;
        int minPrice = allPhones.get(0).getPrice();

        for (Phones phones : allPhones) {
            if (phones.getPrice() > maxPrice) {
                phonesMax = phones;
                maxPrice = phones.getPrice();
            }

            if (phones.getPrice() < minPrice) {
                phonesMin = phones;
                minPrice = phones.getPrice();
            }
        }
        String priceRevMax = phonesMax.getPrice() + "";
        String priceReVMin = phonesMin.getPrice() + "";
        for (int i = priceRevMax.length() - 1; i >= 0; i--) {
            emptyPriceMax += priceRevMax.charAt(i);
        }

        for (int i = priceReVMin.length() - 1; i >= 0; i--) {
            emptyPriceMin += priceReVMin.charAt(i);
        }

        phonesMax.setPrice(Integer.parseInt(emptyPriceMax));
        phonesMin.setPrice(Integer.parseInt(emptyPriceMin));

        phonesArrayList.add(phonesMax);
        phonesArrayList.add(phonesMin);

        return phonesArrayList;
    }

    @Override
    public Integer totalPhonePrice() {
        List<Phones> allPhones = phonesRepository.findAll();

        Integer total = allPhones.stream()
                .mapToInt(e -> e.getPrice())
                .sum();

        return total;
    }

    @Override
    public Integer getAveragePrice() {
        List<Phones> allPhones = phonesRepository.findAll();
        int total = 0;

        for (Phones phone : allPhones) {
            total += phone.getPrice();
        }

        return total / allPhones.size();
    }

    @Override
    public Integer getTotalMinMax() {
        List<Phones> allPhones = phonesRepository.findAll();

        int min = allPhones.get(0).getPrice();
        int max = 0;

        for (Phones phone : allPhones) {
            if (phone.getPrice() < min) {
                min = phone.getPrice();
            }

            if (phone.getPrice() > max) {
                max = phone.getPrice();
            }
        }

        return min + max;
    }

    @Override
    public Phones findByIdChangePrice(int id, int price) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id is not be negative or zero");
        }
        if (price < 0) {
            throw new IllegalArgumentException("The price cannot have a negative value");
        }

        Optional<Phones> found = phonesRepository.findById((long) id);

        if (found.isEmpty()) {
            throw new PhonesNotFoundException("Phone not found by id " + id);
        }
        found.get().setPrice(price);

        return found.get();
    }

}
