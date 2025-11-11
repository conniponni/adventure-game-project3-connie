package se.sprinto.hakan.adventuregame.model;

import se.sprinto.hakan.adventuregame.view.UI;


public class HellRoom implements Room {
    @Override
    public void enterRoom(Player player, UI ui) {
        ui.showMessage("Du kommer in i ett brinnande inferno... något i elden måste räddas.....");
        ui.showMessage("En röst bakom elden säger till dig... \"För att rädda din själ måste du besvara en gammal fråga...\"");
        Dognama dognama = new Dognama("Dognama", 20, 0, 15);

        while (player.isAlive() && dognama.isAlive()) {
            String choice = ui.getInput("Vad är verklighetens natur?.... (a)Verklighetens natur kan inte definieras (b)Verklighetens natur är vad än jag tror den är (c)Få mig veck härifrån så fort som möjligt");
            if (choice.equalsIgnoreCase("a")) {
                player.psychicStrengthAttack(dognama);
                ui.showMessage("Ditt val har försvagad rösten! Röstens styrka: " + dognama.getStrength());
                if (dognama.getStrength() <= 0) {
                    ui.showMessage("Du var starkare än rösten..");
                    player.setDefeatedEnemy(true);
                    return;
                } else if (choice.equalsIgnoreCase("b")) {
                    ui.showMessage("Då trodde du fel...");
                    break;
                } else if (choice.equalsIgnoreCase("c")) {
                    ui.showMessage("Du returnerar till där du kom ifrån..");
                    break;
                }
            }
        }
    }
}

