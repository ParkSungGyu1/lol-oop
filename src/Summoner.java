public class Summoner {

    private final String name; // 소환사명은 한 번 정하면 바뀌지 않음
    private int level;

    public Summoner(String name) {
        this.name = name;
        this.level = 1;
    }

    public String getName() {
        return name;
    }
}