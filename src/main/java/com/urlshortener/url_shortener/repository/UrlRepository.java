package com.urlshortener.url_shortener.repository;

import com.urlshortener.url_shortener.entity.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<Url, Long> {
    Optional<Url> findByUrl(String url);
    Optional<Url> findByShortCode(String shortUrl);
    boolean existsByUrl(String url);
}