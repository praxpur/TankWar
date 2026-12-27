package prax.tankwar;

import static prax.tankwar.Init.*;
import static prax.tankwar.Panel.*;

public class Bomb extends Component{
    private int speed;
    protected Direction direction;
    protected boolean isEnemy;
    protected boolean alive = true;

    Bomb(int centuryX, int centuryY, Direction direction, int speed,boolean isEnemy) {
        super(centuryX, centuryY,BOMB_SIZE,BOMB_IMG);
        this.speed = speed;
        this.direction = direction;
        this.alive = true;
        this.isEnemy = isEnemy;
    }

    public boolean isAlive() {
        return alive;
    }

    public void update() {
        this.centuryX += direction.getX() * this.speed;
        this.centuryY += direction.getY() * this.speed;

        if(centuryX < 0 || centuryX > MAP_WIDTH || centuryY > MAP_HEIGHT ||  centuryY < 0) {
            alive = false;
        }
    }
}
