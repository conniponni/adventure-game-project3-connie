package se.sprinto.hakan.adventuregame.model;

import se.sprinto.hakan.adventuregame.view.UI;

public class HeavenRoom implements Room {
    @Override
    public void enterRoom(Player player, UI ui) {
        ui.showMessage("Du kommer in i en vit plats, där du måste balansera framåt på ett moln mot en stor port gjord av pärlor...");
        Dognama dognama = new Dognama("Dognama", 20, 0, 15);

        while (player.isAlive() && dognama.isAlive()) {
            String choice = ui.getInput("En röst bakom molnet säger till dig... \"Är du redo att upptäcka vad som finns bakom porten?\" (ja/nej/kanske)");

            if (choice.equalsIgnoreCase("ja")) {
                player.psychicStrengthAttack(dognama);
                ui.showMessage("Ditt ja skickar chockvågor som skadar rösten...");
                    ui.showMessage("Du har bekämpat rösten och kan gå genom porten..");
                    player.setTrickedGod(true);
                    player.addScore(100);
                    break;
            } else if (choice.equalsIgnoreCase("kanske")) {
                ui.showMessage("Du tvekar och rösten blir otålig. Du lyckas smita bak porten utan att tappa din mänsklighet..");
                break;
            } else if (choice.equalsIgnoreCase("nej")) {
                ui.showMessage("Det är inte dags att upptäcka vad som finns bakom porten nu.. tillbaka med dig..");
                break;
            }
        }
        if (!player.isAlive()) {
            ui.showMessage("Du existerar inte längre som människa...");
        }
    }
}

