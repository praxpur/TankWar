package prax.tankwar;

public enum Difficuty {
    NOOB("菜鸟",10,2,0.5),
    NORM("正常",15,4,0.7),
    HELL("地狱",20,6,0.9);

    String name;
    int EnemyNumber;
    int EnergySpeed;
    double fireChange;

    Difficuty(String name, int enemyNumber, int energySpeed, double fireChange) {
        this.name = name;
        this.EnemyNumber = enemyNumber;
        this.EnergySpeed = energySpeed;
        this.fireChange = fireChange;
    }

    public String getName() {
        return name;
    }
    public int getNumber(){
        return EnemyNumber;
    }
    public double getEnergySpeed() {
        return EnergySpeed;
    }
    public double getEnergyFire() {
        return fireChange;
    }
}
