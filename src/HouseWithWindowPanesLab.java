//https://github.com/Alex2492595/Lab06

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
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
        base.setStrokeWidth(3);
        base.setFill(Color.CHOCOLATE);
        
        Polygon roof = new Polygon(120, 245, 300, 75, 480, 245);
        roof.setStroke(Color.BLACK);
        roof.setStrokeWidth(3);
        roof.setFill(Color.DARKRED);
        
        Rectangle door = new Rectangle(270, 410, 60, 115);
        door.setStroke(Color.BLACK);
        door.setFill(Color.DARKGRAY);
        
        Rectangle window1 = new Rectangle(175, 300, 70, 70);
        window1.setStroke(Color.DARKCYAN);
        window1.setFill(Color.LIGHTBLUE);
        
        Rectangle window2 = new Rectangle(355, 300, 70, 70);
        window2.setStroke(Color.DARKCYAN);
        window2.setFill(Color.LIGHTBLUE);
        
        Line windowLine1 = new Line(175, 335, 245, 335);
        windowLine1.setStrokeWidth(2);
        
        Line windowLine2 = new Line(210, 300, 210, 370);
        windowLine2.setStrokeWidth(2);
        
        Line windowLine3 = new Line(355, 335, 425, 335);
        windowLine3.setStrokeWidth(2);
        
        Line windowLine4 = new Line(390, 300, 390, 370);
        windowLine4.setStrokeWidth(2);
        
        Rectangle lawn = new Rectangle(-5, 525, 610, 80);
        lawn.setStroke(Color.GREEN);
        lawn.setStrokeWidth(10);
        lawn.setFill(Color.LIMEGREEN);
        
        Circle sun = new Circle(525, 75, 50);
        sun.setFill(Color.YELLOW);
        
        Line sunLine1 = new Line(475, 75, 400, 75);
        sunLine1.setStroke(Color.GOLD);
        
        Line sunLine2 = new Line(500, 100, 450, 150);
        sunLine2.setStroke(Color.GOLD);
        
        Line sunLine3 = new Line(525, 125, 525, 200);
        sunLine3.setStroke(Color.GOLD);
        
        Rectangle chimney = new Rectangle(160, 130, 40, 90);
        chimney.setStroke(Color.BLACK);
        chimney.setStrokeWidth(2);
        chimney.setFill(Color.BROWN);
        
        Pane root = new Pane();
        root.getChildren().addAll(base, roof, chimney, door, lawn, window1, window2, windowLine1, windowLine2, windowLine3, windowLine4, 
                sunLine1, sunLine2, sunLine3, sun);
        
        Scene scene = new Scene(root, 600, 600);
        
        stage.setTitle("House with Window Panes");
        stage.setScene(scene);
        stage.show();
    }
}
