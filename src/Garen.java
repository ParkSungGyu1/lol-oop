public class Garen {
    private String name;
    private int level;
    private int hp;
    private int attackDamage;
    private int defense;

    public Garen(String name, int level, int hp, int attackDamage, int defense) {
        this.name = name;
        this.level = level;
        this.hp = hp;
        this.attackDamage = attackDamage;
        this.defense = defense;
    }

    public void takeDamage(int damage){
        int actualDamage = damage - defense;
        if(actualDamage < 0) actualDamage = 0;

        hp -= actualDamage;

        System.out.println(name + "이(가) " + actualDamage + " 피해를 받았습니다!");
        System.out.println("현재 체력: " + hp);
    }

    public void basicAttackToAshe(Ashe target) {
        System.out.println(name + " → " + target.getName() + " 평타 공격!");
        target.takeDamage(attackDamage);
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Garen{" +
                "name='" + name + '\'' +
                ", level=" + level +
                ", hp=" + hp +
                ", attackDamage=" + attackDamage +
                ", defense=" + defense +
                '}';
    }
}
