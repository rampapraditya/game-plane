package pramedia.obj;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import javax.swing.ImageIcon;

/**
 *
 * @author rampa
 */
public class Player {

    public static final double PLAYER_SIZE = 64;
    private double x;
    private double y;
    private float angle = 0f;
    private final Image image;
    private final Image image_speed;

    public Player() {
        this.image = new ImageIcon(getClass().getResource("/pramedia/image/plane.png")).getImage();
        this.image_speed = new ImageIcon(getClass().getResource("/pramedia/image/plane_speed.png")).getImage();
    }

    public void changeAngle(float angle) {
        if (angle < 0) {
            angle = 359;
        } else if (angle > 359) {
            angle = 0;
        }
        this.angle = angle;
    }
    
    public void draw(Graphics2D g2){
        AffineTransform oldTransform = g2.getTransform();
        g2.setTransform(oldTransform);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public float getAngle() {
        return angle;
    }
    
}
