package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.FakeUI;

import static org.junit.jupiter.api.Assertions.*;

class HeavenRoomTest {
    private FakeUI fakeUI;
    private Player player;
    private HeavenRoom heavenRoom;

    @BeforeEach
    public void setUp() {
        fakeUI = new FakeUI();
        heavenRoom = new HeavenRoom();
        player = new Player.Builder()
                .setName("Player")
                .setHealth(100)
                .setScore(0)
                .setStrength(15)
                .setTrickedGod(false)
                .build();
    }

    @Test
    void testHasTrickedGod() {
        fakeUI.setInput("ja");
        heavenRoom.enterRoom(player, fakeUI);
        assertTrue(player.hasTrickedGod(), "Spelaren har lurat gud");
    }
}
