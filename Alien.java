package SubscribePampersPiPier;

import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;


public class Alien {
    Ellipse e;

    Rectangle e2;
    Rectangle e3;

    public Alien(Pane root) {
        this.e = new Ellipse(100, 120);
        e.setFill(Color.LIGHTGREEN);
        e.relocate(410, 120);
        this.e2 = new Rectangle(20, 40);
        e2.setFill(Color.BLACK);
        e2.relocate(380, 140);
        this.e3 = new Rectangle(20, 40);
        e3.setFill(Color.BLACK);
        e3.relocate(440, 140);
        root.getChildren().addAll(e, e2, e3);
    }

    public void moveRight(){
        if (e2.getX() < 550){
            e.setCenterX(e.getCenterX() + 20);
            e2.setX(e2.getX() + 20);
            e3.setX(e3.getX() + 20);
        } else{
            e.setCenterX(-550);
            e2.setX(-580);
            e3.setX(-520);
        }
    }

    public void moveLeft(){
        if (e3.getX() > -550){
            e.setCenterX(e.getCenterX() - 20);
            e2.setX(e2.getX() - 20);
            e3.setX(e3.getX() - 20);
        } else{
            e.setCenterX(550);
            e2.setX(520);
            e3.setX(580);
        }
    }




}
