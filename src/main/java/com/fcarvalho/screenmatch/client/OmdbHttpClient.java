package com.fcarvalho.screenmatch.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fcarvalho.screenmatch.config.OmdbProperties;
import com.fcarvalho.screenmatch.exception.ApiException;
import com.fcarvalho.screenmatch.model.EpisodeDTO;
import com.fcarvalho.screenmatch.model.SeasonDTO;
import com.fcarvalho.screenmatch.model.SerieDTO;
import com.fcarvalho.screenmatch.service.MapperService;
import org.springframework.stereotype.Component;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Component
public class OmdbHttpClient implements MapperService {

    private final RestApiService restApiService;
    private final OmdbProperties properties;

    public OmdbHttpClient(RestApiService restApiService, OmdbProperties properties) {
        this.restApiService = restApiService;
        this.properties = properties;
    }

    public SerieDTO getSeriesByTitle(String title) {
        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);
        String uri = String.format("%s?t=%s&apikey=%s",
                properties.getBaseUrl(), encodedTitle, properties.getApiKey());

        var json = restApiService.get(uri);

        SerieDTO serieDTO = mapperJson(json, SerieDTO.class);

        if (serieDTO == null) {
            throw new ApiException("Serie not found: " + title);
        }

        return serieDTO;
    }

    public EpisodeDTO getEpisodeByTitleSeasonNumber(String title, Integer season, Integer episode) {
        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);
        String uri = String.format("%s?t=%s&season=%d&episode=%d&apikey=%s",
                properties.getBaseUrl(),
                encodedTitle,
                season,
                episode,
                properties.getApiKey());

        var json = restApiService.get(uri);

        EpisodeDTO episodeDTO = mapperJson(json, EpisodeDTO.class);

        if (episodeDTO == null) {
            throw new ApiException("Episode not found. [Title: "+ title +" - S"+ season +"E"+ episode +"]");
        }

        return episodeDTO;
    }

    public SeasonDTO getEpisodesByTitleSeason(String title, Integer season) {
        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);
        String uri = String.format("%s?t=%s&season=%d&apikey=%s",
                properties.getBaseUrl(),
                encodedTitle,
                season,
                properties.getApiKey());

        var json = restApiService.get(uri);

        SeasonDTO seasonDTO = mapperJson(json, SeasonDTO.class);

        if (seasonDTO == null) {
            throw new ApiException("Episodes not found. [Title: "+ title +" - S"+ season +"]");
        }

        return seasonDTO;
    }

    @Override
    public <T> T mapperJson(String json, Class<T> tClass) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, tClass);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
