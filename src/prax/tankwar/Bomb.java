package prax.tankwar;

import java.awt.Color;
import java.awt.Graphics;
import static prax.tankwar.Init.*;
import static prax.tankwar.Panel.*;

public class Bomb extends Component{
    private int speed;
    protected Direction direction;
    protected boolean isEnemy;
    boolean smart;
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

    private Tank findTarget() {
        Tank target = null;
        double minDistance = Double.MAX_VALUE;
        for (Tank tank : tanks) {
            if (!tank.isAlive() || tank.isEnemy == isEnemy) {
                continue;
            }
            int dx = tank.getX() - centuryX;
            int dy = tank.getY() - centuryY;
            double distance = Math.sqrt(dx * dx + dy * dy);
            if (distance < minDistance) {
                minDistance = distance;
                target = tank;
            }
        }
        return target;
    }

    @Override
    public void update() {
        Tank target = null;
        if (smart) {
            target = findTarget();
        }
        if (target == null) {
            centuryX += direction.getX() * speed;
            centuryY += direction.getY() * speed;
        } else {
            // 按横、纵距离的比例分配速度，靠近目标时避免越过它。
            int dx = target.getX() - centuryX;
            int dy = target.getY() - centuryY;
            double distance = Math.sqrt(dx * dx + dy * dy);
            if (distance <= speed) {
                centuryX = target.getX();
                centuryY = target.getY();
            } else {
                centuryX += (int) Math.round(dx / distance * speed);
                centuryY += (int) Math.round(dy / distance * speed);
            }
        }

        if(centuryX < 0 || centuryX > MAP_WIDTH || centuryY > MAP_HEIGHT ||  centuryY < 0) {
            alive = false;
        }
    }

    @Override
    public void draw(Graphics g) {
        super.draw(g);
        if (smart) {
            g.setColor(Color.YELLOW);
            g.drawOval(centuryX - 10, centuryY - 10, 20, 20);
        }
    }
}
