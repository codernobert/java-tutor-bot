package com.tutorbot.pdf.controller;


import com.tutorbot.pdf.service.SearchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
//import org.springframework.web.bind.annotation.*;
//import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping
    public Flux<String> search(@RequestParam String query) {
        List<String> results = searchService.search(query);
        return Flux.fromIterable(results);
    }
}
