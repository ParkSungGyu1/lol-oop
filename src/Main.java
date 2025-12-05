public class Main {
    public static void main(String[] args) {
        System.out.println("==== 소환사의 협곡에 오신 것을 환영합니다. ====");
        Garen garen = new Garen("가렌", 5, 620, 50, 20);
        Ashe ashe = new Ashe("애쉬", 5, 310, 80, 10);

        System.out.println("=== 전투 시작 ===");
        garen.basicAttackToAshe(ashe);
        ashe.basicAttackToGaren(garen);
        garen.basicAttackToAshe(ashe);

        System.out.println("=== 전투 종료 ===");
        System.out.println("=== 전투 결과 ===");

        System.out.println(garen);
        System.out.println(ashe);

    }
}