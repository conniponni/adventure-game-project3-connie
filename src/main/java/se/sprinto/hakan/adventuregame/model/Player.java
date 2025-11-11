package se.sprinto.hakan.adventuregame.model;

public class Player extends AbstractCharacter {
    public static Builder Builder;
    private boolean foundKey;
    private boolean defeatedEnemy;
    private boolean openedChest;
    private boolean movedThings;
    private boolean trickedGod;

    public Player (Builder builder) {
    super(builder.name,builder.health,builder.score,builder.strength);
    this.foundKey = builder.foundKey;
    this.defeatedEnemy = builder.defeatedEnemy;
    this.openedChest = builder.openedChest;
    this.movedThings = builder.movedThings;
    this.trickedGod = builder.trickedGod;

    }

    public static class Builder {
        private String name;
        private int health;
        private int score;
        private int strength;

        private boolean foundKey = false;
        private boolean defeatedEnemy = false;
        private boolean openedChest = false;
        private boolean movedThings = false;
        private boolean trickedGod = false;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setHealth(int health) {
            this.health = health;
            return this;
        }

        public Builder setScore(int score) {
            this.score = score;
            return this;
        }

        public Builder setStrength(int strength) {
            this.strength = strength;
            return this;
        }

        public Builder setFoundKey(boolean foundKey) {
            this.foundKey = foundKey;
            return this;
        }

        public Builder setDefeatedEnemy(boolean defeatedEnemy) {
            this.defeatedEnemy = defeatedEnemy;
            return this;
        }

        public Builder setOpenedChest(boolean openedChest) {
            this.openedChest = openedChest;
            return this;
        }
        public Builder setMovedThings(boolean movedThings) {
            this.movedThings = movedThings;
            return this;
        }
        public Builder setTrickedGod(boolean trickedGod) {
            this.trickedGod = trickedGod;
            return this;
        }

        public Player build() {
            return new Player(this);
        }

    }

    public boolean hasFoundKey() {
        return foundKey;
    }

    public boolean hasDefeatedEnemy() {
        return defeatedEnemy;
    }
    public boolean hasMovedThings() {
        return movedThings;
    }
    public boolean hasTrickedGod() {
        return trickedGod;
    }

    public void setDefeatedEnemy(boolean defeatedEnemy) {
        this.defeatedEnemy = defeatedEnemy;
    }

    public void setFoundKey(boolean foundKey) {
        this.foundKey = foundKey;
    }

    public void setOpenedChest(boolean openedChest) {
        this.openedChest = openedChest;
    }

    public void setMovedThings(boolean movedThings) {
        this.movedThings = movedThings;
    }
    public void setTrickedGod(boolean trickedGod) {
        this.trickedGod = trickedGod;
    }

    public boolean hasOpenedChest() {
        return openedChest;
    }

    public boolean hasWon() {
        return foundKey && defeatedEnemy && openedChest;
    }

    public boolean hasSuperWon() {
        return movedThings && defeatedEnemy && trickedGod;
    }


    @Override
    public void psychicStrengthAttack(AbstractCharacter target) {
        target.setStrength(target.getStrength() - this.getStrength());
        if (!target.isAlive()) {
            addScore(100);
        }
    }

    @Override
    public void attack(AbstractCharacter target) {
        target.setHealth(target.getHealth() - this.getStrength());

        if (!target.isAlive()) {
            addScore(50);
        }
    }
}
