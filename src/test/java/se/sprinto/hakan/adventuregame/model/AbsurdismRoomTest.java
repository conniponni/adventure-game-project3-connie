package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.FakeUI;

import static org.junit.jupiter.api.Assertions.*;

class AbsurdismRoomTest {
    private FakeUI fakeUI;
    private Player player;
    private AbsurdismRoom absurdismRoom;

    @BeforeEach
    public void setUp() {
        fakeUI = new FakeUI();
        absurdismRoom= new AbsurdismRoom();
        player = new Player.Builder()
                .setName("Player")
                .setHealth(100)
                .setScore(0)
                .setScore(15)
                .setMovedThings(false)
                .build();
    }
    @Test
    void testMovedThings() {
        fakeUI.setInput("ja");
        absurdismRoom.enterRoom(player, fakeUI);
        assertTrue(player.hasMovedThings(), "Spelaren har flyttat sakerna");
    }
}

