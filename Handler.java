package SubscribePampersPiPier;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;

public class Handler implements EventHandler<KeyEvent> {
    private Label label;

    public Handler(Label label) {
        this.label = label;
    }

    @Override
    public void handle(KeyEvent event) {
    }
}
