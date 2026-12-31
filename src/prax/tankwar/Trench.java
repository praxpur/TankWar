package prax.tankwar;

import static prax.tankwar.Init.TRENCH_IMG;
import static prax.tankwar.Init.TRENCH_SIZE;

public class Trench extends Component{
    @Override
    protected void update() {}
    public Trench(int centuryX, int centuryY) {
        super(centuryX, centuryY, TRENCH_SIZE, TRENCH_IMG);
    }
}
