package com.urlshortener.url_shortener.service;

import com.urlshortener.url_shortener.dto.response.GetUrlResponse;
import com.urlshortener.url_shortener.dto.response.UrlResponse;
import com.urlshortener.url_shortener.entity.Url;
import com.urlshortener.url_shortener.repository.UrlRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigInteger;
import java.time.LocalDateTime;

@Service
public class UrlService {
    private final UrlRepository urlRepository;

    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    private static final String ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final long MULTIPLICATIVE_KEY = 17349512913L;
    private static final long ADDITIVE_KEY = 53934210123L;
    private static final long MODULE = 56800235584L;

    public long affineCipherObfuscation(long id) {
        // apply the affine cipher formula to obfuscate the URL's id
        return BigInteger.valueOf(MULTIPLICATIVE_KEY)
                .multiply(BigInteger.valueOf(id))
                .add(BigInteger.valueOf(ADDITIVE_KEY))
                .mod(BigInteger.valueOf(MODULE))
                .longValueExact();
    }

    public String base62Encoding(Long id) {

        if (id == null || id < 0) throw new IllegalArgumentException("Invalid ID");

        long obfuscatedId = affineCipherObfuscation(id);

        if (obfuscatedId == 0L) return "0";

        StringBuilder sb = new StringBuilder();

        while (obfuscatedId > 0) {
            long remainder = obfuscatedId % 62;
            int index = (int) remainder;
            char character = ALPHABET.charAt(index);
            sb.append(character);
            obfuscatedId /= 62;
        }
        return sb.reverse().toString();
    }

    public UrlResponse shortenUrl(String url) {

        Url existingUrl = urlRepository.findByUrl(url)
                .orElseGet(() -> {
                    Url newUrl = urlRepository.save(new Url(url));
                    String hashValue = base62Encoding(newUrl.getId());
                    newUrl.setShortCode(hashValue);
                    return urlRepository.save(newUrl);
                });

        return new UrlResponse(
                existingUrl.getUrl(),
                existingUrl.getShortCode(),
                existingUrl.getTimesAccessed(),
                existingUrl.getCreatedAt(),
                existingUrl.getUpdatedAt(),
                existingUrl.getLastAccessedAt()
        );
    }

    public GetUrlResponse getUrlByShorCode(String shortCode) {

        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "URL not found"));

        return new GetUrlResponse(
                url.getUrl()
        );
    }

    public UrlResponse updateUrl(String shortCode, String url) {
        Url existingUrl = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "URL not found"));

        if (!existingUrl.getUrl().equals(url) && urlRepository.existsByUrl(url)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "URL already exists");
        }

        String newUrl = url;

        existingUrl.setUrl(newUrl);
        existingUrl.setUpdatedAt(LocalDateTime.now());
        urlRepository.save(existingUrl);

        return new UrlResponse(
                existingUrl.getUrl(),
                existingUrl.getShortCode(),
                existingUrl.getTimesAccessed(),
                existingUrl.getCreatedAt(),
                existingUrl.getUpdatedAt(),
                existingUrl.getLastAccessedAt()
        );
    }

    public void deleteUrl(String shortCode) {
        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "URL not found"));

        urlRepository.delete(url);
    }

    public String redirectToUrl(String shortCode) {
        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "URL not found"));

        url.setTimesAccessed(url.getTimesAccessed() + 1);
        url.setLastAccessedAt(LocalDateTime.now());
        urlRepository.save(url);

        return url.getUrl();
    }
}