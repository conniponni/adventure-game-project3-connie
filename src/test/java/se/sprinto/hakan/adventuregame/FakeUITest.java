package se.sprinto.hakan.adventuregame;

import org.junit.Before;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FakeUITest {
    private FakeUI fakeUI;

    @Before
    public void setUp() {
        fakeUI = new FakeUI();
    }

    @Test
    public void testUserInput() {
        fakeUI.setInput("a");
        String result = fakeUI.getInput("a");
        assertEquals("a", result);
    }
}


