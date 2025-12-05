
public class Lion {

    //사자의 상태(겉모습)
    String name;
    int age;
    String gender;
    double weight;
    double height;
    String furColor;


    //사자의 행위(행동)
    public void roar(){
        System.out.println("어흥~ 포효한다!");
    }

    public void eat(String foodName){
        System.out.println(foodName + " 먹는중!");
    }
}
