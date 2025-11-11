package se.sprinto.hakan.adventuregame.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.model.Statistics;
import se.sprinto.hakan.adventuregame.service.StatisticsService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StatisticsServiceTest {
    private StatisticsService statisticsService;

    @BeforeEach
    public void setUp() {
        statisticsService = new StatisticsService(new FileStatisticsDaoTest());
    }

    @Test
    void getSortedStatistics() {
        List<Statistics> sortedStatistics = statisticsService.getSortedStatistics();

        assertEquals("Player3", sortedStatistics.get(0).getPlayerName());
        assertEquals(300, sortedStatistics.get(0).getScore());

        assertEquals("Player2", sortedStatistics.get(1).getPlayerName());
        assertEquals(200, sortedStatistics.get(1).getScore());

        assertEquals("Player1", sortedStatistics.get(2).getPlayerName());
        assertEquals(100, sortedStatistics.get(2).getScore());

    }
}
