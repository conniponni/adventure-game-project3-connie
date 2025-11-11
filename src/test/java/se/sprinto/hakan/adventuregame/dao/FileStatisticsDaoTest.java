package se.sprinto.hakan.adventuregame.dao;
import se.sprinto.hakan.adventuregame.model.Statistics;

import java.util.ArrayList;
import java.util.List;


class FileStatisticsDaoTest implements StatisticsDao {
   private FileStatisticsDaoTest fileStatisticsDaoTest;

    @Override
    public void save(Statistics stat) {
    }

    @Override
    public List<Statistics> loadAll() {
        List<Statistics> fakeStats = new ArrayList<>();
        fakeStats.add(new Statistics("Player1", 100));
        fakeStats.add(new Statistics("Player2", 200));
        fakeStats.add(new Statistics("Player3", 300));
        return fakeStats;
    }
}
