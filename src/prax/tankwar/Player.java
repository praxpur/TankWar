package prax.tankwar;

import static prax.tankwar.Init.PLAYER_IMGS;
import static prax.tankwar.Init.TANK_SIZE;

public class Player extends Tank{
    private int smartDelay;
    public int boostTime;
    public int boostDelay;

    Player(int centuryX, int centuryY, int speed ,Direction direction) {
        super(centuryX, centuryY,TANK_SIZE, speed, PLAYER_IMGS, false, direction);
    }

    @Override
    protected void update() {
        coolDown();

        if (smartDelay > 0) {
            smartDelay--;
        }

        if (boostTime > 0) { //正在加速
            boostTime -= Panel.TICK_MS;
            if (boostTime <= 0) {
                boostTime = 0;
                boostDelay = 5000;
            }
        } else if (boostDelay > 0) { //正在冷却
            boostDelay = Math.max(0, boostDelay - Panel.TICK_MS);
        }
    }

    Bomb fireSmart() {
        if (smartDelay > 0) {
            return null;
        }

        smartDelay = 100;
        Bomb bomb = new Bomb(centuryX, centuryY, direction, 10, isEnemy);
        bomb.smart = true;
        return bomb;
    }

}
