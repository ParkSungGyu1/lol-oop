public abstract class Champion {
    private String name;
    private int level;
    private int hp;
    private int attackDamage;
    private int defense;

    // 모든 챔피언이 공유하는 카운트
    private static int createdCount = 0;

    public Champion(String name, int hp, int attackDamage, int defense) {
        this.name = name;
        this.level = 1;
        this.hp = hp;
        this.attackDamage = attackDamage;
        this.defense = defense;
        createdCount++;
    }

    public int getCreatedCount() {
        return createdCount;
    }

    public void basicAttack(Champion target) {
        System.out.println(name + " → " + target.name + " 기본 공격!");
        target.takeDamage(attackDamage);
    }

    public void takeDamage(int damage) {
        int actualDamage = damage - defense;
        if (actualDamage < 0) actualDamage = 0;

        hp -= actualDamage;
        System.out.println(name + "이(가) " + actualDamage + " 피해를 입음! (남은 HP: " + hp + ")");
    }

    public String getName() {
        return name;
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    @Override
    public String toString() {
        return "Champion{" +
                "name='" + name + '\'' +
                ", level=" + level +
                ", hp=" + hp +
                ", attackDamage=" + attackDamage +
                ", defense=" + defense +
                '}';
    }

    public int getHp() {
        return hp;
    }

    public void heal(final Champion target) {
        // target = new Garen("다른 가렌"); // 재할당 불가, 컴파일 에러
        target.setHp(target.getHp() + 100);
    }

    private void setHp(int hp) {
        this.hp = hp;
    }

    public void example() {
        final int baseDamage = 50;
        // baseDamage = 60; // 컴파일 에러
    }

    // 레벨업 규칙은 모든 챔피언이 동일하다고 가정
    public final void levelUp() {
        if (this.level >= GameConstants.MAX_LEVEL) {
            System.out.println("이미 최고 레벨입니다!");
        }
        level++;
        System.out.println(name + " 레벨업! 현재 레벨: " + level);
    }
    protected void checkAlive() {
        if (hp <=0) {
            throw new DeadChampionActionException(name +"은(는) 이미 사망했습니다!");
        }
    }

    public abstract void useQ(Champion target);
}