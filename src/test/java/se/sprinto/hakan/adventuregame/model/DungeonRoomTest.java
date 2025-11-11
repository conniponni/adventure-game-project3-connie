package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.FakeUI;

import static org.junit.jupiter.api.Assertions.*;

class DungeonRoomTest {
    private FakeUI fakeUI;
    private Player player;
    private DungeonRoom dungeonRoom;

    @BeforeEach
    public void setUp() {
        fakeUI = new FakeUI();
        dungeonRoom = new DungeonRoom();
        player = new Player.Builder()
                .setName("Player")
                .setHealth(100)
                .setScore(0)
                .setStrength(5)
                .setDefeatedEnemy(false)
                .build();

    }

    @Test
    void testDefeatEnemy() {
        fakeUI.setInput("a");
        dungeonRoom.enterRoom(player, fakeUI);
        assertTrue(player.hasDefeatedEnemy(), "Spelaren har besegrat fienden.");
    }
}

