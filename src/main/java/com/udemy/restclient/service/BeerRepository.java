package com.udemy.restclient.service;

import com.udemy.restclient.model.Beer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface BeerRepository extends JpaRepository<Beer, UUID> {
}
