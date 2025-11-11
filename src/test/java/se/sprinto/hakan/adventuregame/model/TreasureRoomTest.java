package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.FakeUI;

import static org.junit.jupiter.api.Assertions.*;

class TreasureRoomTest {
    private FakeUI fakeUI;
    private Player player;
    private TreasureRoom treasureRoom;

    @BeforeEach
    public void setUp() {
        fakeUI = new FakeUI();
        player = new Player.Builder()
                .setName("Player")
                .setName("Player")
                .setHealth(100)
                .setScore(0)
                .setStrength(10)
                .setFoundKey(true)
                .build();
        treasureRoom = new TreasureRoom();
    }

    @Test
    void hasOpenedChest() {
        fakeUI.setInput("ja");
        treasureRoom.enterRoom(player, fakeUI);
        assertTrue(player.hasOpenedChest(), "Spelaren har öppnat kistan");
    }
}