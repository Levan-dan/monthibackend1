package com.example.baithibend1.service;


import com.example.baithibend1.model.City;
import com.example.baithibend1.repository.ICityRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CityService {
    private final ICityRepository cityRepository;

    public List<City> cityList()
    {
        return cityRepository.findAll();
    }

}
