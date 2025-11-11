package se.sprinto.hakan.adventuregame.model;

import se.sprinto.hakan.adventuregame.view.UI;

public class AbsurdismRoom implements Room {
    @Override
    public void enterRoom(Player player, UI ui) {
        ui.showMessage("Du kommer in i ett rum där en trollkarl med namnet Daliano, kastar en besvärjelse som vänder upp och ner på allt...");
        Daliano daliano = new Daliano("Daliano", 20, 0, 15);

        while (player.isAlive() && daliano.isAlive()) {
            String choice = ui.getInput("Kommer du att försöka flytta sakerna i rätt ordning? (ja/nej)");

            if (choice.equalsIgnoreCase("ja")) {
                player.psychicStrengthAttack(daliano);
                ui.showMessage("Du kastar en besvärjelse tillbaka på Daliano! Dalianos styrka: " + daliano.getStrength());

                if (daliano.isAlive()) {
                    daliano.psychicStrengthAttack(player);
                    ui.showMessage("Daliano kastar en ny besvärjelse på dig! Din stryka: " + player.getStrength());
                    ui.showMessage("Du var stark nog att övervinna Daliano och han försvann när du flyttade sakerna!");
                    player.setMovedThings(true);
                    player.addScore(20);
                    break;
                }
            } else if (choice.equalsIgnoreCase("nej")) {
                ui.showMessage("Du undviker trollkarlen totalt och flyger därifrån!");
                break;
            } else {
                ui.showMessage("Ogiltigt val. Försök igen.");
            }
        }
        if (!player.isAlive()) {
            ui.showMessage("Du har fallit för Dalianos besvärjelser. Din resa är över.");
        }
    }
}

