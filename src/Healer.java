import java.util.Random;
public class Healer extends Monster {

    private String image = "\uD83C\uDFE5";
    Healer(int sizeBoard) {
        super(sizeBoard);
    }

    @Override
    public char getDamage() {
        return 0;
    }
}
