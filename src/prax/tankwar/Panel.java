package prax.tankwar;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static prax.tankwar.Init.*;

public class Panel extends JPanel {
    static final int TICK_MS = 30;
    private List<Enemy> enemies = new ArrayList<>();
    public static List<Bomb> bombs;
    private List<Expolsion>  explosions;
    public static List<Tank> tanks = new ArrayList<>();
    private final Draw draw = new Draw();

    private static final Trench[] trenches = {
            new Trench(MAP_WIDTH/6, MAP_HEIGHT/3),
            new Trench(MAP_WIDTH* 2/6, MAP_HEIGHT/3),
            new Trench(MAP_WIDTH* 4/6, MAP_HEIGHT/3),
            new Trench(MAP_WIDTH* 5/6, MAP_HEIGHT/3),

            new Trench(MAP_WIDTH/6, MAP_HEIGHT* 5/6),
            new Trench(MAP_WIDTH* 2/6, MAP_HEIGHT* 5/6),
            new Trench(MAP_WIDTH* 4/6, MAP_HEIGHT* 5/6),
            new Trench(MAP_WIDTH* 5/6, MAP_HEIGHT* 5/6)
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


            int savedSpeed = player.speed;
            if (player.boostTime > 0) {
                player.speed = savedSpeed * 2;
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

            player.speed = savedSpeed;

            if(keys.contains(KeyEvent.VK_SPACE)){
                Bomb bomb = player.fire();
                if(bomb != null){
                    bombs.add(bomb);
                }
            }
            if (keys.contains(KeyEvent.VK_G)) {
                Bomb bomb = player.fireSmart();
                if (bomb != null) {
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
            player.update();

            if (!player.isAlive() || enemies.isEmpty()) {
                if (player.isAlive()) {
                    state = State.WIN;
                } else {
                    state = State.LOSE;
                }
                keys.clear();
            }
            repaint();
        }
    }

    public Panel() {
        setFocusable(true);
        setPreferredSize(new Dimension(MAP_WIDTH, MAP_HEIGHT));

        timer = new Timer(TICK_MS, e -> gameTick());
        bombs = new ArrayList<>();
        explosions = new ArrayList<>();

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (state != State.RUNNING) {
                    return;
                }

                int key = e.getKeyCode();
                if (key == KeyEvent.VK_ESCAPE) {
                    state = State.MENU;
                }else if (key == KeyEvent.VK_P) {
                    state = State.PAUSED;
                }else {
                    if (key==KeyEvent.VK_SHIFT && !keys.contains(key) && player.boostTime==0 && player.boostDelay==0) {
                        player.boostTime = 2000;
                    }
                    keys.add(key);
                    return;
                }

                keys.clear();
                repaint();
            }
            public void keyReleased(KeyEvent e) {
                keys.remove(e.getKeyCode());
            }
        });

        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                requestFocusInWindow();
                if (state == State.RUNNING) {
                    return;
                }

                Point point = e.getPoint();
                if (state == State.MENU) {
                    if (draw.button(0).contains(point)) {
                        difficuty = Difficuty.NOOB;
                    } else if (draw.button(1).contains(point)) {
                        difficuty = Difficuty.NORM;
                    } else if (draw.button(2).contains(point)) {
                        difficuty = Difficuty.HELL;
                    } else if (draw.button(3).contains(point)) {
                        System.exit(0);
                        return;
                    } else {
                        return;
                        // 结束鼠标监听
                    }
                    startGame();
                } else if (draw.button(0).contains(point)) { //暂停、胜利、输
                    if (state == State.PAUSED) {
                        state = State.RUNNING;
                    } else {
                        startGame();
                    }
                } else if (draw.button(1).contains(point)) {
                    state = State.MENU;
                } else if (draw.button(2).contains(point)) {
                    System.exit(0);
                }
                repaint();
            }
        });
    }

    private void startGame() {
        keys.clear();
        tanks.clear();
        bombs.clear();
        explosions.clear();
        Direction dir = Direction.values()[(int)(Math.random() * Direction.values().length)];
        player = new Player(MAP_WIDTH / 2, MAP_HEIGHT / 2, 3, dir);
        createEnemies();
        state = State.RUNNING;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (state == State.MENU) {
            draw.Menu(g);
        } else if (state == State.RUNNING) {
            draw.Gaming(g, player, enemies, bombs, explosions, trenches);
        } else if (state == State.PAUSED) {
            draw.Pause(g, enemies.size());
        } else if (state == State.WIN) {
            draw.Win(g);
        } else if (state == State.LOSE) {
            draw.Lose(g, enemies.size());
        }
    }

    static boolean hitsTrench(Rectangle bounds) {
        for (Trench trench : trenches) {
            if (bounds.intersects(trench.getBounds())) {
                return true;
            }
        }
        return false;
    }

    void createEnemies(){
        int halfSize = TANK_SIZE/2;
        enemies.clear();
        while (enemies.size() < difficuty.EnemyNumber) {
            int x = halfSize + (int)(Math.random() * (MAP_WIDTH - TANK_SIZE));
            int y = halfSize + (int)(Math.random() * (MAP_HEIGHT - TANK_SIZE));

            Direction dir = Direction.values()[(int)(Math.random()*Direction.values().length)];
            Enemy enemy = new Enemy(x,y,difficuty.EnergySpeed,dir);


            // 不能生成在已有坦克或堑壕
            if (hitsTrench(enemy.getBounds())) {
                continue;
            }

            boolean blocked = false;
            if (enemy.getBounds().intersects(player.getBounds())) {
                blocked = true;
            }
            for (Enemy other : enemies) {
                if (enemy.getBounds().intersects(other.getBounds())) {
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
        requestFocusInWindow();
    }
}
