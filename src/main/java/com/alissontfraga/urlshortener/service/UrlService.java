package com.alissontfraga.urlshortener.service;

import org.springframework.stereotype.Service;

import com.alissontfraga.urlshortener.repository.UrlRepository;

@Service
public class UrlService {

    private final UrlRepository urlRepository;

    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    
}
