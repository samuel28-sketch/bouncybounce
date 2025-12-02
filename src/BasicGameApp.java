
//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
// Graphics Libraries
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferStrategy;
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
public class BasicGameApp implements Runnable {

    //Sets the width and height of the program window
    final int WIDTH = 1000;
    final int HEIGHT = 700;

    //Variable Definition Section
    //You can set their initial values too
    // Like Mario mario = new Mario(); //
    Ball ball;
    Defender ramos;
    Image background;
    KeyInput keyInput;




    // Initialize your variables and construct your program objects here.
    public BasicGameApp() { // BasicGameApp constructor
        keyInput = new KeyInput(this);
        setUpGraphics();


        //variable and objects
        //create (construct) the objects needed for the game

        ball = new Ball(500, 350, 1, 1, 100,50);
        ramos = new Defender(700,350,1,1,150,100,this);
        ramos.image = Toolkit.getDefaultToolkit().getImage("defender.jpeg");
        ball.name = "soccer";
        ball.aliveimage = Toolkit.getDefaultToolkit().getImage("ball.jpeg");
        ball.deadimage = Toolkit.getDefaultToolkit().getImage("dead.jpeg");
        background = Toolkit.getDefaultToolkit().getImage("background.jpeg");

        //class bouncing code
        ball.xpos = 200;
        ball.ypos = 400;
        ramos.xpos=800;
        ramos.ypos=400;
ball.dx = 1;
ball.dy = 0;
ramos.dx = -1;
ramos.dy = 0;

    }
    // end BasicGameApp constructor

    public void moveThings() {
        //call the move() code for each object  -
        //    mario.move('d');
        if (keyInput.isKeyDown(KeyEvent.VK_W) || keyInput.isKeyDown(KeyEvent.VK_S)) {
            ball.dy += .2;
        }
        if (keyInput.isKeyDown(KeyEvent.VK_A) || keyInput.isKeyDown(KeyEvent.VK_D)) {
            ball.dx += .2;
        }



       /* if (keyInput.anyKeyDown() == false) {
         mario.dx*=.9;
         mario.dy*=.9;
         mario.move(mario.lastdirection);

        } */
//        runToBall();
    }

    public void checkCollisions(){
   //     System.out.println(ball.hitbox);
   //     System.out.println(ramos.hitbox);
        if (ball.hitbox.intersects(ramos.hitbox)){
            System.out.println("ball hit ramos");
            ball.isAlive = false;
            ball.dx*=-1;
            ball.dy*=-1;
            ramos.dx*=-1;
            ramos.dy*=-1;
        }
        else {
            ball.isAlive = true;
        }
    }

    //Paints things on the screen using bufferStrategy
    private void render() {
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);

        //draw the images
        // Signature: drawImage(Image img, int x, int y, int width, int height, ImageObserver observer)

        g.drawImage(background,0,0,WIDTH,HEIGHT,null);
        if (ball.isAlive) {
            g.drawImage(ball.aliveimage, ball.xpos, ball.ypos, ball.width, ball.height, null);
        }
        else {
            g.drawImage(ball.deadimage, ball.xpos, ball.ypos, ball.width, ball.height, null);
        }
        g.drawImage(ramos.image,(int)ramos.xpos,(int)ramos.ypos,ramos.width,ramos.height,null);


        // Keep the code below at the end of render()
        g.dispose();
        bufferStrategy.show();
    }














    //XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
    //Declare the variables needed for the graphics


    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;
    public BufferStrategy bufferStrategy;

    // PSVM: This is the code that runs first and automatically
    public static void main(String[] args) {
        BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
        new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method
    }

    // main thread
    // this is the code that plays the game after you set things up
    public void run() {
        //for the moment we will loop things forever.
        while (true) {
            moveThings();  //move all the game objects
            ball.bounce();
            ramos.bounce();
            checkCollisions();
            render();  // paint the graphics
            pause(10); // sleep for 10 ms
            System.out.println(ramos.xpos);
            System.out.println(ramos.ypos);
            System.out.println(ball.ypos);
            System.out.println(ball.xpos);


        }
    }

    //Pauses or sleeps the computer for the amount specified in milliseconds
    public void pause(int time ) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
        }
    }

    private Image getImage(String filename){
        return Toolkit.getDefaultToolkit().getImage(filename);
    }

    //Graphics setup method
    private void setUpGraphics() {
        frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.

        panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
        panel.setLayout(null);   //set the layout

        // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
        // and trap input events (Mouse and Keyboard events)
        canvas = new Canvas();
        canvas.setBounds(0, 0, WIDTH, HEIGHT);
        canvas.setIgnoreRepaint(true);

        panel.add(canvas);  // adds the canvas to the panel.

        // frame operations
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
        frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
        frame.setResizable(false);   //makes it so the frame cannot be resized
        frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!

        // sets up things so the screen displays images nicely.
        canvas.createBufferStrategy(2);
        bufferStrategy = canvas.getBufferStrategy();
        canvas.requestFocus();

        canvas.addKeyListener(keyInput); //dont rly under stand Keylistener yet
        System.out.println("DONE graphic setup");
    }
    public void keyPressed(KeyEvent e){ //yt tutorial by RealTutsGML
        int key = e.getKeyCode();

        if(key == KeyEvent.VK_W){
            ball.move('w');
            //      if (KeyInput.isKeyDown(KeyEvent.VK_W)){dy--;}
        }
        if(key == KeyEvent.VK_S){
            ball.move('s');
        }
        if(key == KeyEvent.VK_A){
            ball.move('a');
        }
        if(key == KeyEvent.VK_D){
            ball.move('d');
        }
    }
    //PROBLEM: KEYS INVERT DIRECTION AFTER LIKE THE FIRST PRESS
/*    public void keyReleased(KeyEvent e){
        int key = e.getKeyCode();

        ball.dx=1;
        ball.dy=1;



       /* if (keyInput.isKeyDown(KeyEvent.VK_W)){
            mario.dy--;
        }
        else if (keyInput.isKeyDown(KeyEvent.VK_W)){
            mario.dx--;
        }
        else if (keyInput.isKeyDown(KeyEvent.VK_W)){
            mario.dx++;
        }
        else if (keyInput.isKeyDown(KeyEvent.VK_W)){
            mario.dy++;
        } */




   /*     if(key == KeyEvent.VK_W){
            mario.move('w');
        }
        else if(key == KeyEvent.VK_S){
            mario.move('s');
        }
        else if(key == KeyEvent.VK_A){
            mario.move('a');
        }
        else if(key == KeyEvent.VK_D){
            mario.move('d');
        } */
//    }

    public void runToBall(){
        double yvector =  ball.ypos - ramos.ypos;
        double xvector =  ball.xpos - ramos.xpos;
        double angle = Math.atan2(yvector,xvector);
        ramos.xpos += Math.cos(angle);
        ramos.ypos += Math.sin(angle);
        ramos.hitbox = new Rectangle((int)ramos.xpos,(int)ramos.ypos,ramos.width,ramos.height);

        //movenent x * movement y = constant
    }


//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
//XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
}