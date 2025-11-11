package se.sprinto.hakan.adventuregame.dao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import se.sprinto.hakan.adventuregame.model.Statistics;
import se.sprinto.hakan.adventuregame.service.StatisticsService;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

    public class MockStatisticsServiceTest {
        private StatisticsService statisticsService;
        private FileStatisticsDao fileStatisticsDao;

        @BeforeEach
        public void setUp () {
            fileStatisticsDao = Mockito.mock(FileStatisticsDao.class);
            statisticsService = new StatisticsService(fileStatisticsDao);
        }
        @Test
        void testGetSortedStatsWithMockLoadedFromDao() {
            List<Statistics> mockStats = Arrays.asList(
                    new Statistics("Player1", 100),
                    new Statistics("Player2", 200),
                    new Statistics("Player3", 300));

            when(fileStatisticsDao.loadAll()).thenReturn(mockStats);

            List<Statistics> sortedStatistics = statisticsService.getSortedStatistics();

            assertEquals("Player3", sortedStatistics.get(0).getPlayerName());
            assertEquals(300, sortedStatistics.get(0).getScore());

            assertEquals("Player2", sortedStatistics.get(1).getPlayerName());
            assertEquals(200, sortedStatistics.get(1).getScore());

            assertEquals("Player1", sortedStatistics.get(2).getPlayerName());
            assertEquals(100, sortedStatistics.get(2).getScore());

            Mockito.verify(fileStatisticsDao).loadAll();

        }
    }
