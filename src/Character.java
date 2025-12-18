class Character {

    private int hp;

    public Character(int hp) {
        this.hp = hp;
    }

    // 내부 규칙 검사 (외부에 노출하지 않음)
    public void checkAlive() {
        if (hp <=0) {
            throw new IllegalStateException("캐릭터가 이미 사망했습니다.");
        }
    }

    // 실제 공격 로직
    public void attackInternal() {
        checkAlive();
        System.out.println("공격을 수행합니다.");
    }
}