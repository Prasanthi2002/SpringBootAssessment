package com.example.clientapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.clientapp.entity.Client;


public interface ClientRepository extends JpaRepository<Client, Long> {
}