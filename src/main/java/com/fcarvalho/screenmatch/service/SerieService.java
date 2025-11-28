package com.fcarvalho.screenmatch.service;

import com.fcarvalho.screenmatch.client.OmdbHttpClient;
import com.fcarvalho.screenmatch.model.EpisodeDTO;
import com.fcarvalho.screenmatch.model.SeasonDTO;
import com.fcarvalho.screenmatch.model.SerieDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SerieService {

    @Autowired
    public OmdbHttpClient omdbHttpClient;

    public SerieDTO getSerieByTitle(String title) {
        SerieDTO serieByTitle = omdbHttpClient.getSeriesByTitle(title);
        return serieByTitle;
    }

    public EpisodeDTO getEpisodeByTitleSeasonNumber(String title, Integer season, Integer number) {
        EpisodeDTO episodeDTO = omdbHttpClient.getEpisodeByTitleSeasonNumber(title, season, number);
        return episodeDTO;
    }

    public SeasonDTO getEpisodesByTitleSeason(String title, Integer season) {
        SeasonDTO seasonDTO = omdbHttpClient.getEpisodesByTitleSeason(title, season);
        return seasonDTO;
    }

}
