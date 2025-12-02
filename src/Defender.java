import java.awt.*;

public class Defender {
    String name;
    Image image;
    double xpos;
    double ypos;
    double dx;
    double dy;
    int width;
    int height;
    char lastdirection;
    BasicGameApp game;

    Rectangle hitbox;

    public Defender(){
        hitbox = new Rectangle((int)xpos,(int)ypos,width,height);
    }
    //overloaded constructor - more than 1 constructor, program will use the above construtor if you don't give it enough inputs, if you give all the right inputs itll skip the top constructor and use the bottom one
    public Defender(double xposInput, double yposInput, double dxInput, double dyInput, int heightInput, int widthInput, BasicGameApp game){
        this.game = game;
        xpos=xposInput;
        ypos=yposInput;
        dx=dxInput;
        dy=dyInput;
        height=heightInput;
        width=widthInput;
        hitbox = new Rectangle((int)xpos,(int)ypos,width,height);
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

    public void runtToBall(char key) { //prob wanna make an obj for this in BasicGame like KeyInput
   game.runToBall();

        }
    /*    if (xpos>900||xpos<0){
            xpos = xpos*-1;
            dx=dx*-1;

        }
        if (ypos>700||ypos<0){
            dy=dy*-1;
            ypos = ypos*-1;

        } */



    }



