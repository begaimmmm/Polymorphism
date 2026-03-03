import java.util.ArrayList;

public class task2 {
    public static void main(String[] args) {

        ArrayList<GameCharacter> characters = new ArrayList<>();
        characters.add(new Warrior());
        characters.add(new Mage());
        characters.add(new Archer());

        for (GameCharacter c : characters) {
            c.attack();
            c.defend();
            System.out.println();
        }
    }
}
