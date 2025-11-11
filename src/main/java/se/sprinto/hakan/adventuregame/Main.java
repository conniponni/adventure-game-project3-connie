package se.sprinto.hakan.adventuregame;

import se.sprinto.hakan.adventuregame.dao.FileStatisticsDao;
import se.sprinto.hakan.adventuregame.dao.StatisticsDao;
import se.sprinto.hakan.adventuregame.model.AppInfo;
import se.sprinto.hakan.adventuregame.model.Player;
import se.sprinto.hakan.adventuregame.model.StartRoom;
import se.sprinto.hakan.adventuregame.model.Statistics;
import se.sprinto.hakan.adventuregame.service.StatisticsService;
import se.sprinto.hakan.adventuregame.view.ScannerUI;
import se.sprinto.hakan.adventuregame.view.UI;


public class Main {

    public static void main(String[] args) {
        UI ui = new ScannerUI();
        AppInfo appInfo = AppInfo.getInstance();
        ui.showMessage("Välkommen till Äventyrsspelet!");
        ui.showMessage("Författare: " + appInfo.getAuthor() + ", Version: " + appInfo.getVersion());
        String name = ui.getInput("Ange ditt namn:");
        Player player = new Player.Builder()
                .setName(name)
                .setHealth(100)
                .setScore(0)
                .setStrength(15)
                .build();

        System.out.println("Spelare skapad: " + player.getName());

        new StartRoom().enterRoom(player, ui);

        StatisticsDao dao = new FileStatisticsDao();
        dao.save(new Statistics(player.getName(), player.getScore()));

        StatisticsService service = new StatisticsService(dao);
        ui.showMessage("\n--- Topplista ---");
        for (Statistics s : service.getSortedStatistics()) {
            ui.showMessage(s.getPlayerName() + " - " + s.getScore() + " poäng");
        }
    }
}