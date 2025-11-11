package se.sprinto.hakan.adventuregame.model;

import se.sprinto.hakan.adventuregame.view.UI;

public class StartRoom implements Room {

    @Override
    public void enterRoom(Player player, UI ui) {
        ui.showMessage("Du befinner dig i start-rummet. Du ser sex dörrar framför dig.");
        boolean exit = false;
        while (!exit) {
            String choice = ui.getInput("Vilken dörr vill du ta? (1=Skog, 2=Fängelse, 3=Skattkammare, 4=Absurdism, 5=Himmel, 6=Helvete q=avsluta)");
            switch (choice) {
                case "1":
                    if (!player.hasFoundKey()) {
                        new ForestRoom().enterRoom(player, ui);
                    } else {
                        System.out.println("Du har redan hittat och plockat upp nyckeln.");
                    }
                    break;
                case "2":
                    new DungeonRoom().enterRoom(player, ui);
                    break;
                case "3":
                    if (!player.hasOpenedChest()) {
                        new TreasureRoom().enterRoom(player, ui);
                    } else {
                        System.out.println("Du har redan hittat och öppnat kistan");
                    }
                    break;
                case "4":
                    if (!player.hasMovedThings()) {
                        new AbsurdismRoom().enterRoom(player, ui);
                    } else {
                        System.out.println("Du har redan flyttat på saker...");
                    }
                    break;
                case "5":
                    if (!player.hasTrickedGod()) {
                        new HeavenRoom().enterRoom(player, ui);
                    } else {
                        System.out.println("Du har redan lurat gud....");
                    }
                    break;
                case "6":
                    new HellRoom().enterRoom(player, ui);
                    break;
                case "q":
                    exit = true;
                    break;
                default:
                    ui.showMessage("Ogiltigt val.");
            }
            if (player.hasWon()) {
                ui.showMessage("Grattis! Du har klarat spelet!");
                exit = true;
            } else if (player.getHealth() <= 0) {
                ui.showMessage(("Din hälsa är kritisk, du vacklar till och dör!"));
                exit = true;
            } else if (player.hasSuperWon()) {
                ui.showMessage("Grattis! Du har klarat spelet!");
                exit = true;
            }
        }
    }
}

