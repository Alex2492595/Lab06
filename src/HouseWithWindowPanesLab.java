//https://github.com/Alex2492595/Lab06

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 *
 * @author Alexander Nikopoulos
 * Lab 06
 * 15/10/2025
 */
public class HouseWithWindowPanesLab extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Rectangle base = new Rectangle(150, 225, 300, 300);
        base.setStroke(Color.BLACK);
        base.setFill(Color.CHOCOLATE);
        
        Polygon roof = new Polygon(120, 245, 300, 75, 480, 245);
        roof.setStroke(Color.BLACK);
        roof.setFill(Color.DARKRED);
        
        Rectangle door = new Rectangle(275, 410, 60, 115);
        door.setStroke(Color.BLACK);
        door.setFill(Color.DARKGRAY);
        
        Pane root = new Pane();
        root.getChildren().addAll(base, roof, door);
        
        Scene scene = new Scene(root, 600, 600);
        
        stage.setTitle("House with Window Panes");
        stage.setScene(scene);
        stage.show();
    }
}
