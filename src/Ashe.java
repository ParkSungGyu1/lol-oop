public class Ashe extends Champion implements RangedChampion{

    public Ashe(String name, int hp, int attackDamage, int defense) {
        super(name, hp, attackDamage, defense);
    }

    @Override
    public void useQ(Champion target) {
        checkAlive();// 사망 검사
        target.checkAlive();// 상대가 죽었는지도 검사

        System.out.println(getName() + "의 연사(Q)!");
        target.takeDamage(getAttackDamage() * 2);
    }

    @Override
    public void kite() {
        System.out.println(getName() + " 카이팅!");
    }
}
