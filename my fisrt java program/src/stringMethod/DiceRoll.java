package stringMethod;

public class DiceRoll {
    int diceRoll() {
        double random = Math.random() * 6;
        return (int) Math.ceil(random);
    }

    public static void main(String[] args) {
        DiceRoll dice = new DiceRoll();
        for (int i = 0; i < 10; i++) {
            System.out.println(dice.diceRoll());

        }
    }
}
