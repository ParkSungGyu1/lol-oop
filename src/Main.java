import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("==== 소환사의 협곡에 오신 것을 환영합니다. ====");

        Champion ashe = new Ashe("애쉬", 0, 80, 20);
        System.out.println(ashe.getCreatedCount());
        Champion garen = new Garen("가렌", 320, 30, 40);
        System.out.println(garen.getCreatedCount());

        Team<Champion> pool = new Team<>();
        pool.addInMap(garen);

        //Optional<Champion> champion = pool.find("럭스");
        pool.find("럭스")
                .ifPresentOrElse(
                        c -> System.out.println(c.getName() +" 선택됨!"),
                        () -> System.out.println("존재하지 않는 챔피언입니다.")
                );
        //Champion champion1 = champion.orElseThrow(() -> new RuntimeException("가렌이 존재하지 않습니다."));


        try {
            garen.useQ(ashe);
        }catch (DeadChampionActionException e) {
            System.out.println("⚠ 오류: " + e.getMessage());
        }
    }
}