package se.sprinto.hakan.adventuregame.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.FakeUI;


class HellRoomTest {
    private FakeUI fakeUI;
    private Player player;
    private HellRoom hellRoom;

    @BeforeEach
    public void setUp() {
        fakeUI = new FakeUI();
        hellRoom = new HellRoom();
        player = new Player.Builder()
                .setName("Player")
                .setHealth(100)
                .setScore(0)
                .setStrength(15)
                .setDefeatedEnemy(false)
                .build();
    }
    @Test
    void testDefeatEnemy() {
        fakeUI.setInput("a");
        hellRoom.enterRoom(player, fakeUI);
        assertTrue(player.hasDefeatedEnemy(), "Spelaren har besegrat rösten");
    }
}
