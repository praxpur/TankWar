package prax.tankwar;

import java.awt.*;
import java.awt.image.BufferedImage;

public abstract class Component {
    protected int centuryX;
    protected int centuryY;
    protected int Size;
    protected BufferedImage img;

    public Component(int centuryX, int centuryY, int size, BufferedImage img) {
        this.centuryX = centuryX;
        this.centuryY = centuryY;
        this.Size = size;
        this.img = img;
    }

    protected abstract void update();

    public void draw(Graphics g){
        g.drawImage(this.img, this.centuryX-this.Size/2, this.centuryY-this.Size/2, null);
    }

    protected Rectangle getBounds(){
        return new Rectangle(this.centuryX-this.Size/2,this.centuryY-this.Size/2,this.Size,this.Size);
    }
}
