package com.urlshortener.url_shortener.controller;

import com.urlshortener.url_shortener.dto.request.UrlRequest;
import com.urlshortener.url_shortener.dto.response.GetUrlResponse;
import com.urlshortener.url_shortener.dto.response.UrlResponse;
import com.urlshortener.url_shortener.service.UrlService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@RestController
@Validated
@RequestMapping("/api/url")
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UrlResponse shortenUrl(@Valid @RequestBody UrlRequest request) {
        return urlService.shortenUrl(request.url());
    }

    @GetMapping("/{shortCode}")
    @ResponseStatus(HttpStatus.OK)
    public GetUrlResponse getUrl(@PathVariable String shortCode) {
        return urlService.getUrlByShorCode(shortCode);
    }

    @PatchMapping("/{shortCode}")
    @ResponseStatus(HttpStatus.OK)
    public UrlResponse updateUrl(@PathVariable @NotBlank String shortCode, @Valid @RequestBody UrlRequest request) {
        return urlService.updateUrl(shortCode, request.url());
    }

    @DeleteMapping("/{shortCode}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUrl(@PathVariable @NotBlank String shortCode) {
        urlService.deleteUrl(shortCode);
    }

    @GetMapping("/redirect/{shortCode}")
    @ResponseStatus(HttpStatus.FOUND)
    public RedirectView redirectToUrl(@PathVariable @NotBlank String shortCode) {
        String originalUrl = urlService.redirectToUrl(shortCode);
        return new RedirectView(originalUrl);
    }

}
