import java.awt.*;

public class Ball {
    String name;
    Image aliveimage;
    Image deadimage;
    int xpos;
    int ypos;
    double dx;
    double dy;
    int width;
    int height;
    boolean isAlive = true;
    char lastdirection;

    Rectangle hitbox;

    public Ball(){
        hitbox = new Rectangle(xpos,ypos,width,height);
    }
    //overloaded constructor - more than 1 constructor, program will use the above construtor if you don't give it enough inputs, if you give all the right inputs itll skip the top constructor and use the bottom one
    public Ball(int xposInput, int yposInput, double dxInput, double dyInput, int heightInput, int widthInput){
        xpos=xposInput;
        ypos=yposInput;
        dx=dxInput;
        dy=dyInput;
        height=heightInput;
        width=widthInput;
        hitbox = new Rectangle(xpos,ypos,width,height);
    }

    public void keyInput(){}


    public void bounce(){
        xpos += dx;
        ypos += dy;
        if (xpos>1000){xpos=0;}
        else if (xpos<0){xpos=1000;}
        if (ypos>700){ypos=0;}
        else if (ypos<0){ypos=700;}
        hitbox = new Rectangle((int)xpos,(int)ypos,width,height);
    }


    public void move(char key) {
        if (key == 'w') {
            ypos = ypos - (int)dy;
            lastdirection = 'w';
            System.out.println("x=" + xpos + "y=" + ypos);
        }
        if (key == 's') {
            ypos = ypos + (int)dy;
            lastdirection = 's';
            System.out.println("x=" + xpos + "y=" + ypos);
        }
        if (key == 'd') {
            xpos = xpos + (int)dx;
            lastdirection = 'd';
            System.out.println("x=" + xpos + "y=" + ypos);
        }
        if (key == 'a') {
            xpos = xpos - (int)dx;
            lastdirection = 'a';
            System.out.println("x=" + xpos + "y=" + ypos);
        }

        if (xpos>1000){
            xpos = 0;
        }
        else if (xpos<0){
            xpos=1000;
        }
        if (ypos>700){
            ypos = 0;
        }
        else if (ypos<0){
            ypos=700;
        }
    /*    if (xpos>900||xpos<0){
            xpos = xpos*-1;
            dx=dx*-1;

        }
        if (ypos>700||ypos<0){
            dy=dy*-1;
            ypos = ypos*-1;

        } */

hitbox = new Rectangle(xpos, ypos, width, height);

    }

    public static void main(String[] args) {

    }

}
