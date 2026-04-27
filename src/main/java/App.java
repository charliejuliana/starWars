import backend.HttpClient;
import backend.services.PeopleService;
import backend.services.PlanetService;
import ui.Gui;
import ui.UIController;

import java.io.IOException;

public class App {
    public static void run() {
        try {

            HttpClient starWarsClient = new HttpClient("https://swapi.info/api/");


            PeopleService peopleService = new PeopleService(starWarsClient, "people/");
            PlanetService planetService = new PlanetService(starWarsClient, "planets/");

            Gui gui = new Gui();
            gui.start();
            UIController ui = new UIController(gui, peopleService, planetService);
            ui.showMainMenu();

        } catch (
                IOException e) {
            throw new RuntimeException(e);
        }
    }
}
