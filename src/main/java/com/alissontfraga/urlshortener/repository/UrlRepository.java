package com.alissontfraga.urlshortener.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alissontfraga.urlshortener.entity.Url;

import java.util.Optional;


public interface UrlRepository extends JpaRepository<Url, UUID> {

    Optional<Url> findByShortCode(String shortCode);
    boolean existsByShortCode(String shortCode);

}
