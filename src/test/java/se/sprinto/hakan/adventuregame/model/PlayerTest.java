package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {
    private Player player;
    private Enemy enemy;

    @BeforeEach
    public void setUp() {
        player = new Player.Builder()
                .setName("Player")
                .setStrength(10)
                .setHealth(100)
                .setScore(0)
                .build();
        enemy = new Enemy("Goblin", 50, 0, 5);

    }

    @Test
    void testAttackReducesEnemyHealth() {
        int initialHealth = enemy.getHealth();
        player.attack(enemy);
        int expectedHealth = initialHealth - player.getStrength();
        assertEquals(expectedHealth, enemy.getHealth(), "Fiendens hälsa borde reduceras med spelarens styrka.");

    }
}
