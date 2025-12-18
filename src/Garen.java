public class Garen extends Champion implements MeleeChampion{
    public Garen(String name, int hp, int attackDamage, int defense) {
        super(name, hp, attackDamage, defense);
    }

    @Override
    public void useQ(Champion target) {
        checkAlive();// 사망 검사
        target.checkAlive();// 상대가 죽었는지도 검사

        System.out.println(getName() + "의 결정타(Q)!");
        target.takeDamage(getAttackDamage() + 30);
    }

    @Override
    public void dash(Champion target) {
        System.out.println(getName() + " 돌진!");
        target.takeDamage(50);
    }
    // @Override
    // public void levelUp() { ... } // final 이라 컴파일 에러
}
