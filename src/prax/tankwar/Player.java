package prax.tankwar;

import static prax.tankwar.Init.PLAYER_IMGS;
import static prax.tankwar.Init.TANK_SIZE;

public class Player extends Tank{

    Player(int centuryX, int centuryY, int speed ,Direction direction) {
        super(centuryX, centuryY,TANK_SIZE, speed, PLAYER_IMGS, false, direction);
    }

    @Override
    protected void update() {
        coolDown();
    }
}
