package SubscribePampersPiPier;

import SubscribePampersPiPier.PaneOrganizer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        PaneOrganizer organ = new PaneOrganizer();
        Scene scene = new Scene(organ.getRoot(), 960, 540);
        stage.setScene(scene);
        stage.setTitle("poo");
        stage.show();
    }
}
