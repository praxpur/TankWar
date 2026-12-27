package prax.tankwar;

import java.awt.*;
import java.util.List;

import static prax.tankwar.Init.*;
import static prax.tankwar.Panel.*;

public class Draw {
    protected void Win(Graphics g){
        g.setColor(Color.RED);
        g.fillRect(0,0,MAP_WIDTH,MAP_HEIGHT);
        g.drawImage(TITLE_IMG,5,0,null);
        g.setColor(Color.GREEN);
        g.setFont(new Font(Font.SANS_SERIF,Font.BOLD,30));
        g.drawString("恭喜你赢了！",MAP_WIDTH/2-30,MAP_HEIGHT/2+5);
    }
    protected void Lose(Graphics g){
        g.setColor(Color.RED);
        g.fillRect(0,0,MAP_WIDTH,MAP_HEIGHT);
        g.drawImage(TITLE_IMG,5,0,null);
        g.setColor(Color.GREEN);
        g.setFont(new Font(Font.SANS_SERIF,Font.BOLD,30));
        g.drawString("恭喜你输了！",MAP_WIDTH/2-30,MAP_HEIGHT/2+5);
    }
    protected void Pause(Graphics g){
        g.setColor(Color.RED);
        g.fillRect(0,0,MAP_WIDTH,MAP_HEIGHT);
        g.drawImage(TITLE_IMG,5,0,null);

        g.setColor(Color.GREEN);
        g.setFont(new Font(Font.SANS_SERIF,Font.BOLD,30));
        g.drawString("游戏暂停中....",MAP_WIDTH/2-30,MAP_HEIGHT/2+5);
    }
    protected void Gaming(Graphics g,Player player,List<Enemy> enemies,List<Bomb> bombs,List<Expolsion> explosions,Trench[] trenchs){
        g.setColor(Color.black);
        g.fillRect(0,0,MAP_WIDTH,MAP_HEIGHT);
        player.draw(g);
        for(Trench trench:trenchs){
            trench.draw(g);
        }
        Enemies(g,enemies);
        HUD(g,enemies.size());
        Bombs(g,bombs);
        for (Expolsion explosion : explosions) {
            explosion.draw(g);
        }
    }
    protected void HUD(Graphics g,int enemyNum) {
        g.setColor(Color.white);
        g.setFont(new Font("黑体",Font.PLAIN,20));
        g.drawString("剩余敌方坦克数量"+enemyNum, MAP_WIDTH - 250, 25);
    }

    protected void drawTitle(Graphics g) {
        g.drawImage(TITLE_IMG,5,0,null);
    }

    protected void Menu(Graphics g){
        g.setColor(Color.BLACK);
        g.fillRect(0,0,MAP_WIDTH,MAP_HEIGHT);
        drawTitle(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font("黑体",Font.PLAIN,20));
        g.drawString("欢迎来到坦克大战！",MAP_WIDTH/2-150,MAP_HEIGHT/2-200);
        g.drawString("按1、2、3选择难度",MAP_WIDTH/2-150,MAP_HEIGHT/2-100);
    }

    protected void Bombs(Graphics g,List<Bomb> bombs) {
        for(Bomb b:bombs){
            b.draw(g);
        }
    }
    protected void Enemies(Graphics g,List<Enemy> enemies) {
        for (Enemy e:enemies) {
            e.draw(g);
        }
    }
}
