package com.mycompany.nhom03.lop01;

public class PlayerStats {
    // 3 trạng thái cơ bản của nhân vật
    public enum State { ACTIVE, RESTING, DEAD }

    private String name;        // tên nhân vật
    private int level;          // cấp độ của người chơi (phải >= 1)
    private double hp;          // máu hiện tại của người chơi
    private final double maxHp; // máu tối đa của người chơi
    private int energy;         // năng lượng hiện tại
    private final int maxEnergy;// năng lượng tối đa
    private final boolean vip; // người chơi VIP
    private State state = State.ACTIVE; //trạng thái của nhân vật  (ACTIVE, RESTING, DEAD)

    // Constructor
    public PlayerStats(String name, int level, double maxHp, int maxEnergy, boolean vip) {
        setName(name);
        setLevel(level);
        if (maxHp <= 0)  throw new IllegalArgumentException("maxHp > 0");
        if (maxEnergy < 0) throw new IllegalArgumentException("maxEnergy >= 0");
        this.maxHp = maxHp;
        this.maxEnergy = maxEnergy;
        this.vip = vip;
        this.hp = maxHp;
        this.energy = maxEnergy;
    }

    //  Getters / setters
    public void setName(String name) {
        if (name == null) throw new IllegalArgumentException("name null");
        String t = name.trim();
        if (t.length() < 3 || t.length() > 30) throw new IllegalArgumentException("name 3..30");
        this.name = t;
    }
    public void setLevel(int level) {
        if (level < 1) throw new IllegalArgumentException("level >= 1");
        this.level = level;
    }

    public String getName() { return name; }
    public int getLevel()   { return level; }
    public double getHp()   { return hp; }
    public int getEnergy()  { return energy; }
    public boolean isVip()  { return vip; }
    public State getState() { return state; }

    // Void (2 phương thức) - Method A
    public void takeDamage(double amount) {
        if (amount < 0) throw new IllegalArgumentException("damage < 0");
        hp = Math.max(0, hp - amount);
        if (hp == 0) state = State.DEAD;
    }
    public void heal(double amount) {
        if (amount < 0) throw new IllegalArgumentException("heal < 0");
        if (state == State.DEAD) return;            // không hồi khi đã chết
        hp = Math.min(maxHp, hp + amount);
        if (hp > 0 && state == State.RESTING) state = State.ACTIVE;
    }

    // Trả về (2 phương thức)
    public double calcAttack(double base) {
        if (base <= 0) throw new IllegalArgumentException("base <= 0");
        double mul = 1.0 + level * 0.05;
        if (vip) mul *= 1.1;
        return base * mul;
    }
    public double calcRegenPerMinute() {
        double extra = (vip ? 0.5 : 0) + (state == State.RESTING ? 0.5 : 0);
        return maxHp * 0.01 + extra;
    }

    // Có ném Exception (2 phương thức)
    public void consumeEnergy(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount <= 0");
        if (state != State.ACTIVE) throw new IllegalStateException("không phải ACTIVE");
        if (amount > energy) throw new IllegalStateException("không đủ năng lượng");
        energy -= amount;
    }
    public void revive() {
        if (state != State.DEAD) throw new IllegalStateException("chỉ revive khi DEAD");
        hp = maxHp * 0.5;
        energy = 0;
        state = State.RESTING;
    }

    // Biểu thức điều kiện (2 toán hạng)
    public boolean canEnterDungeon(int reqLevel, int partyAvg) {
        boolean normal = (level >= reqLevel) && (state == State.ACTIVE);
        boolean vipCase = vip && (partyAvg >= reqLevel - 2);
        return normal || vipCase;
    }
}
