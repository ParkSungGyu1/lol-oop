public class Main {
    public static void main(String[] args) {
        System.out.println("==== 소환사의 협곡에 오신 것을 환영합니다. ====");

        Champion ashe = new Ashe("애쉬", 200, 80, 20);
        System.out.println(ashe.getCreatedCount());
        Champion garen = new Garen("가렌", 320, 30, 40);
        System.out.println(garen.getCreatedCount());


        Champion winner = BattleUtils.pickHigherHp(garen, ashe);
        System.out.println(winner);

        GameLog.LogEntry entry = new GameLog.LogEntry("전투 시작");
        entry.print();

        Summoner s = new Summoner("달리기반");
        s.getName();   // OK
        // s.name = "변경"; // 컴파일 에러
    }
}