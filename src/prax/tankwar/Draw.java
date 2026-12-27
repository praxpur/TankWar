package prax.tankwar;

import java.awt.*;
import java.util.List;

import static prax.tankwar.Init.*;
import static prax.tankwar.Panel.*;

public class Draw {
    private void centerText(Graphics g, String text, int y, int size, Color color) {
        g.setFont(new Font("黑体", Font.PLAIN, size));
        g.setColor(color);
        int fontWidth = g.getFontMetrics().stringWidth(text);
        g.drawString(text, (MAP_WIDTH - fontWidth) / 2, y);
    }

    protected void Title(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, MAP_WIDTH, MAP_HEIGHT);
        g.drawImage(TITLE_IMG, 5, 0, null);
    }

    protected void Menu(Graphics g) {
        Title(g);
        int y = MAP_HEIGHT / 2;
        centerText(g, "欢迎来到坦克大战！", y - 150, 32, Color.YELLOW);
        centerText(g, "请点击选择难度", y - 105, 20, Color.WHITE);
        drawButton(g, 0, "菜鸟    " + Difficuty.NOOB.getNumber() + " 辆敌军");
        drawButton(g, 1, "正常    " + Difficuty.NORM.getNumber() + " 辆敌军");
        drawButton(g, 2, "地狱    " + Difficuty.HELL.getNumber() + " 辆敌军");
        drawButton(g, 3, "退出游戏");
        centerText(g, "方向键 / WASD 移动    Shift 加速    空格 普通炮弹    G 智能炮弹（冷却 3 秒）    P 暂停    Esc 返回菜单", y + 215, 16, Color.LIGHT_GRAY);
    }

    protected void Pause(Graphics g, int remaining) {
        Title(g);
        centerText(g, "游戏暂停", MAP_HEIGHT / 2 - 150, 32, Color.YELLOW);
        centerText(g, "剩余敌军 " + remaining + " 辆", MAP_HEIGHT / 2 - 105, 20, Color.WHITE);
        drawButton(g, 0, "继续游戏");
        drawButton(g, 1, "返回菜单");
        drawButton(g, 2, "退出游戏");
    }

    protected void Win(Graphics g) {
        Title(g);
        centerText(g, "战斗胜利！", MAP_HEIGHT / 2 - 150, 32, Color.GREEN);
        centerText(g, difficuty.getName() + "难度    击毁全部 " + difficuty.getNumber() + " 辆敌军",
                MAP_HEIGHT / 2 - 105, 20, Color.WHITE);
        drawButton(g, 0, "再玩一局");
        drawButton(g, 1, "返回菜单");
        drawButton(g, 2, "退出游戏");
    }

    protected void Lose(Graphics g, int remaining) {
        Title(g);
        centerText(g, "战斗失败", MAP_HEIGHT / 2 - 150, 32, Color.RED);
        int total = difficuty.getNumber();
        centerText(g, difficuty.getName() + "难度    击毁 " + (total - remaining) + " / " + total, MAP_HEIGHT / 2 - 105, 20, Color.WHITE);
        drawButton(g, 0, "再玩一局");
        drawButton(g, 1, "返回菜单");
        drawButton(g, 2, "退出游戏");
    }

    Rectangle button(int index) {
        return new Rectangle(MAP_WIDTH / 2 - 120, MAP_HEIGHT / 2 - 65 + index * 60, 240, 48);
    }

    private void drawButton(Graphics g, int index, String text) {
        Rectangle r = button(index);
        g.setColor(Color.LIGHT_GRAY);
        g.drawRect(r.x, r.y, r.width - 1, r.height - 1);
        centerText(g, text, r.y + 31, 20, Color.WHITE);
    }

    protected void Gaming(Graphics g,Player player,List<Enemy> enemies,List<Bomb> bombs,List<Expolsion> explosions,Trench[] trenchs){
        g.setColor(new Color(16, 26, 32));
        g.fillRect(0, 0, MAP_WIDTH, MAP_HEIGHT);

        //网格
        g.setColor(new Color(24, 38, 45));
        for (int x = 0; x < MAP_WIDTH; x += 48) {
            g.drawLine(x, 0, x, MAP_HEIGHT);
        }
        for (int y = 0; y < MAP_HEIGHT; y += 48) {
            g.drawLine(0, y, MAP_WIDTH, y);
        }

        player.draw(g);
        for(Trench trench:trenchs){
            trench.draw(g);
        }
        Enemies(g,enemies);
        HUD(g, enemies.size(), player);
        Bombs(g,bombs);
        for (Expolsion explosion : explosions) {
            explosion.draw(g);
        }
    }
    protected void HUD(Graphics g, int enemyNum, Player player) {
        g.setColor(Color.white);
        g.setFont(new Font("黑体",Font.PLAIN,20));
        g.drawString("P 暂停", 20, 25);

        String boost = "Shift 加速就绪";
        if (player.boostTime > 0) {
            boost = "加速中 " + (int) Math.ceil(player.boostTime / 1000.0) + " 秒";
        } else if (player.boostDelay > 0) {
            boost = "加速冷却 " + (int) Math.ceil(player.boostDelay / 1000.0) + " 秒";
        }
        g.drawString(boost, 120, 25);
        g.drawString("剩余敌方坦克数量"+enemyNum, MAP_WIDTH - 250, 25);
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
