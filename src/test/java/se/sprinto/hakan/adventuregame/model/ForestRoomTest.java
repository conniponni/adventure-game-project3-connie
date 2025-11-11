package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.FakeUI;
import static org.junit.jupiter.api.Assertions.*;

class ForestRoomTest {
    private FakeUI fakeUI;
    private Player player;
    private ForestRoom forestRoom;

    @BeforeEach
    public void setUp() {
        fakeUI = new FakeUI();
        player = new Player.Builder()
                .setName("Player")
                .setHealth(100)
                .setScore(0)
                .setStrength(5)
                .setFoundKey(false)
                .build();
        forestRoom = new ForestRoom();
    }

    @Test
    void testHasFoundKey() {
        fakeUI.setInput("ja");
        forestRoom.enterRoom(player, fakeUI);
        assertTrue(player.hasFoundKey(), "Spelaren hittar nyckeln när användaren säger (ja)");
    }
}
