package se.sprinto.hakan.adventuregame.model;

public class Dognama extends AbstractCharacter {
    public Dognama(String name, int health, int score, int strength) {
        super(name, health, score, strength);
    }

    @Override
    public void attack(AbstractCharacter target) {
    }
    @Override
    public void psychicStrengthAttack(AbstractCharacter target) {
        target.setStrength(target.getStrength() - this.getStrength());
        if (!target.isAlive()) {
            addScore(100);
        }
    }
}


