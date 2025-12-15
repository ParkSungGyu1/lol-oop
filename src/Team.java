import java.util.ArrayList;
import java.util.List;

public class Team<T extends Champion> {

    private List<T> members = new ArrayList<>();

    public void add(T champion) {
        members.add(champion);
    }

    public T get(int index) {
        return members.get(index);
    }

    public void printTeam(List<Champion> list) {

    }

    public void printChampions(List<? extends T> list) {
        for (Champion c : list) {
            System.out.println(c.getName());
        }
    }

    public void addChampions(List<? super Champion> list) {
        list.add(new Ashe("애쉬", 200, 80, 20));
        list.add(new Garen("가렌", 320, 30, 40));
    }
}