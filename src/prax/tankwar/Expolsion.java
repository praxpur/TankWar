package prax.tankwar;

import static prax.tankwar.Init.EXPLOSION_IMG;
import static prax.tankwar.Init.EXPLOSION_SIZE;


public class Expolsion extends Component{
    private int duration = 12;
    private int current = 0;

    public Expolsion(int centuryX, int centuryY) {
        super(centuryX, centuryY,EXPLOSION_SIZE, EXPLOSION_IMG);
    }

    @Override
    protected void update() {
        current++;
    }
    public boolean isFinished(){
        return current >= duration;
    }

}
