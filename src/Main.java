import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("==== 소환사의 협곡에 오신 것을 환영합니다. ====");

        Champion ashe = new Ashe("애쉬", 200, 80, 20);
        System.out.println(ashe.getCreatedCount());
        Champion garen = new Garen("가렌", 320, 30, 40);
        System.out.println(garen.getCreatedCount());


        List<Garen> garens = new ArrayList<>();
        Team<Garen> team = new Team();
        team.add(garens.get(0));
        //team.printTeam(garens);
        team.printChampions(garens);
    }
}