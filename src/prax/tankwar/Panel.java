package prax.tankwar;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static prax.tankwar.Init.*;

public class Panel extends JPanel {
    private List<Enemy> enemies;
    public static List<Bomb> bombs;
    private List<Expolsion>  explosions;
    public static List<Tank> tanks = new ArrayList<>();
    private final Draw draw = new Draw();

    private Trench[] trenchs= {
            new Trench(MAP_WIDTH / 6, MAP_HEIGHT / 3),
            new Trench(MAP_WIDTH * 2 / 6, MAP_HEIGHT / 3),
            new Trench(MAP_WIDTH * 4 / 6, MAP_HEIGHT / 3),
            new Trench(MAP_WIDTH * 5 / 6, MAP_HEIGHT / 3),

            new Trench(MAP_WIDTH / 6, MAP_HEIGHT * 5 / 6),
            new Trench(MAP_WIDTH * 2 / 6, MAP_HEIGHT * 5 / 6),
            new Trench(MAP_WIDTH * 4 / 6, MAP_HEIGHT * 5 / 6),
            new Trench(MAP_WIDTH * 5 / 6, MAP_HEIGHT * 5 / 6)
    };

    private Player player;
    public static Timer timer;
    private State state = State.MENU;
    public static  Difficuty difficuty = Difficuty.NOOB;
    private Set<Integer> keys = new HashSet<Integer>();

    void gameTick(){
        if(state == State.RUNNING){
            tanks.clear();
            tanks.add(player);
            for(Enemy e: enemies){
                tanks.add(e);
            }

            if(keys.contains(KeyEvent.VK_W) || keys.contains(KeyEvent.VK_UP)) {
                player.tryMove(Direction.UP,tanks);
            }else if(keys.contains(KeyEvent.VK_S) || keys.contains(KeyEvent.VK_DOWN)){
                player.tryMove(Direction.DOWN,tanks);
            }else if(keys.contains(KeyEvent.VK_A) || keys.contains(KeyEvent.VK_LEFT)){
                player.tryMove(Direction.LEFT,tanks);
            }else if(keys.contains(KeyEvent.VK_D) || keys.contains(KeyEvent.VK_RIGHT)){
                player.tryMove(Direction.RIGHT,tanks);
            }

            if(keys.contains(KeyEvent.VK_F) ){
                Bomb bomb = player.fire();
                if(bomb != null){
                    bombs.add(bomb);
                }
            }

            for(Enemy e: enemies){
                if(e.isAlive()){
                    e.update();
                }
            }
            //遍历每一个炮弹
            for (int i = bombs.size()-1;i>=0;i--) {
                Bomb bomb = bombs.get(i);
                if(bomb==null || !bomb.isAlive()){
                    bombs.remove(i);
                    continue;
                }
                bomb.update();
                // 遍历每一辆坦克
                for(Tank t: tanks){
                    if(!t.isAlive()){
                        continue;
                    }
                    boolean friend = (bomb.isEnemy == t.isEnemy);
                    if(bomb.getBounds().intersects(t.getBounds()) && !friend){
                        t.destory();
                        bombs.remove(i);
                        explosions.add(new Expolsion(t.getX(),t.getY()));
                        if(t==player){
                            state=State.LOSE;
                        }
                        break;
                    }
                }

                for (int k = enemies.size()-1;k>=0;k--) {
                    Enemy enemy = enemies.get(k);
                    if(!enemy.isAlive()){
                        enemies.remove(k);
                    }
                }
                for(int j=explosions.size()-1;j>=0;j--){
                    Expolsion explosion = explosions.get(j);
                    explosion.update();
                    if(explosion.isFinished()){
                        explosions.remove(j);
                    }
                }
            }
            if(enemies.isEmpty()){
                state=State.WIN;
            }

        }
        player.update();

        repaint();
    }

    public Panel() {
        setFocusable(true);
        setPreferredSize(new Dimension(MAP_WIDTH,MAP_HEIGHT));
        timer = new Timer(30,e -> gameTick());;
        bombs = new ArrayList<Bomb>();
        explosions =  new ArrayList<Expolsion>();
        Direction dir = Direction.values()[(int)(Math.random()*Direction.values().length)];
        player = new Player(MAP_WIDTH/2,MAP_HEIGHT/2,3,dir);

        addKeyListener(new KeyAdapter(){
            public void keyPressed(KeyEvent e){
                int key = e.getKeyCode();
                keys.add(key);

                if(key == KeyEvent.VK_1){
                    state = State.RUNNING;
                    difficuty = Difficuty.NOOB;
                    createEnemies();
                }else if(key == KeyEvent.VK_2){
                    state = State.RUNNING;
                    difficuty = Difficuty.NORM;
                    createEnemies();
                }else if(key == KeyEvent.VK_3){
                    state = State.RUNNING;
                    difficuty = Difficuty.HELL;
                    createEnemies();
                }else{
                    return ;
                }
                bombs.clear();
                explosions.clear();
                createEnemies();
                state=State.RUNNING;
            }
            public void keyReleased(KeyEvent e){
                int key = e.getKeyCode();
                keys.remove(key);
            }
        });
    }
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if(state == State.MENU){
            draw.Menu(g);
        }else if(state == State.RUNNING){
            draw.Gaming(g,player,enemies,bombs,explosions,trenchs);
        }else if(state == State.WIN){
            draw.Win(g);
        }else if(state == State.LOSE){
            draw.Lose(g);
        }
    }

    void createEnemies(){
        int halfSize = TANK_SIZE/2;
        enemies = new ArrayList<>();
        for(int i=0;i < difficuty.EnemyNumber;i++){
            int x = halfSize + (int)(Math.random() * (MAP_WIDTH - TANK_SIZE));
            int y = halfSize + (int)(Math.random() * (MAP_HEIGHT/2 - TANK_SIZE));
            Direction dir = Direction.values()[(int)(Math.random()*Direction.values().length)];
            Enemy enemy = new Enemy(x,y,difficuty.EnergySpeed,dir);

            boolean blocked = false;
            if (enemy.getBounds().intersects(player.getBounds())) {
                i--;
                blocked = true;
            }
            for (Enemy other : enemies) {
                if (enemy.getBounds().intersects(other.getBounds())) {
                    i--;
                    blocked = true;
                    break;
                }
            }
            if(!blocked){
                enemies.add(enemy);
            }

        }
    }

    void start(){
        timer.start();
        //请求焦点刀当前窗口
        requestFocusInWindow();
    }
}
