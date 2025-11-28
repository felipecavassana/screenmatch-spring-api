package com.fcarvalho.screenmatch.controller;

import com.fcarvalho.screenmatch.model.SerieDTO;
import com.fcarvalho.screenmatch.service.SerieService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/series")
public class SerieController {
    private final SerieService serieService;

    public SerieController(SerieService serieService) {
        this.serieService = serieService;
    }

    @GetMapping
    public SerieDTO getSerieByTitle(@RequestParam("title") String title) {
        return serieService.getSerieByTitle(title);
    }
}
