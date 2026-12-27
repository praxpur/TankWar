package prax.tankwar;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.List;

import static prax.tankwar.Init.*;

public abstract class Tank extends Component{
    protected int speed;
    protected Direction direction;
    protected boolean alive = true;
    protected boolean isEnemy;

    private int fireDelay;
    protected BufferedImage[] images;

    Tank(int centuryX, int centuryY, int size, int speed,BufferedImage[] images , boolean isEnemy, Direction direction) {
        super(centuryX, centuryY, size, images[direction.ordinal()]);
        this.speed = speed;
        this.images = images;
        this.isEnemy = isEnemy;
        this.direction = direction;
    }

    protected void setDirection(Direction direction){
        this.direction = direction;
        this.img = images[direction.ordinal()];
    }

    void coolDown(){
        if(fireDelay > 0){
            fireDelay--;
        }
    }

    protected boolean  tryMove(Direction direction,List<Tank> Tanks){
        this.setDirection(direction);

        int nextX  = this.centuryX + this.speed * this.direction.getX();
        int nextY = this.centuryY + this.speed * this.direction.getY();
        int halfSize = this.Size/2;

        if(nextX-halfSize<0 || nextX+halfSize>MAP_WIDTH ||  nextY-halfSize<0 || nextY+halfSize>MAP_HEIGHT){
            return false;
        }

        Rectangle nextBounds = new Rectangle(nextX-halfSize,nextY-halfSize,this.Size,this.Size);
        if (Panel.hitsTrench(nextBounds)) {
            return false;
        }
        // 检测碰撞
        for(Tank tank : Tanks){
            if(tank == this || !tank.isAlive()){
                continue;
            }else if(nextBounds.intersects(tank.getBounds())){
                return false;
            }
        }

        this.centuryX = nextX;
        this.centuryY = nextY;
        return true;
    }


    protected Bomb fire(){
        if(fireDelay>0){
            return null;
        }
        fireDelay = 15;
        int bombSpeed = this.speed*2;
        int x = centuryX + direction.getX()*(TANK_SIZE+1);
        int y = centuryY + direction.getY()*(TANK_SIZE+1);
        return new Bomb(x,y,direction,bombSpeed,isEnemy);
    }

    public int getX(){
        return centuryX;
    }
    public int getY(){
        return centuryY;
    }
    public boolean isAlive(){
        return alive;
    }
    public void destory(){
        alive = false;
    }
}
