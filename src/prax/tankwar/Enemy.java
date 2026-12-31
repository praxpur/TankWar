package prax.tankwar;

import static prax.tankwar.Init.ENEMY_IMGS;
import static prax.tankwar.Init.TANK_SIZE;
import static prax.tankwar.Panel.*;

public class Enemy extends Tank {
    private int moveTime = 20+(int)(Math.random()*200); //移动时间
    private double fireChange = difficuty.fireChange;

    Enemy(int centuryX, int centuryY, int speed ,Direction direction) {
        super(centuryX, centuryY, TANK_SIZE, speed, ENEMY_IMGS,true, direction);
    }

    @Override
    protected void update() {
        coolDown();
        moveTime --;

        if(moveTime <= 0){
            Direction dir = Direction.values()[(int) (Math.random() * Direction.values().length)];
            setDirection(dir);

            if(Math.random()<fireChange){
                Bomb bomb = fire();
                bombs.add(bomb);
            }
            moveTime = 20+(int)(Math.random()*200);
        }
        if(!tryMove(direction,tanks)){
            moveTime = 0;
        }
    }
}
