package com.example.tp13webservicesoapjaxwsspringboot.repositories;

import org.springframework.stereotype.Repository;
import com.example.tp13webservicesoapjaxwsspringboot.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {
}