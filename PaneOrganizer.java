package SubscribePampersPiPier;

import colourChanger.Handler;
import com.sun.deploy.net.MessageHeader;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Labeled;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import java.util.Date;

import static javafx.print.PrintColor.COLOR;

public class PaneOrganizer {

    private final Pane root;

    private Circle r;
    private Label label;

    private final Alien alien;


    public PaneOrganizer() {
        this.root = new Pane();
        this.alien = new Alien(root);
//        Label label = new Label(Double.toString(alien.e.getCenterX()));
        Button right = new Button("move right");
        right.relocate(540, 400);
        this.root.getChildren().addAll(right);
        right.setOnMouseClicked((MouseEvent e) -> alien.moveRight());
        this.setupTimeline();
    }

    private void setupTimeline() {
        KeyFrame kf = new KeyFrame(
                Duration.seconds(0.3), (ActionEvent e) -> alien.moveRight());
        Timeline timeline = new Timeline(kf);
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
    }



    public Pane getRoot(){
        return this.root;
    }
}
