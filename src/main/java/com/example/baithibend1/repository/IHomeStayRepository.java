package com.example.baithibend1.repository;


import com.example.baithibend1.model.HomeStay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IHomeStayRepository extends JpaRepository<HomeStay,Long> {
}
