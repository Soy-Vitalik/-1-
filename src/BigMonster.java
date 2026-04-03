import com.sun.source.tree.BreakTree;

import java.util.Random;
import java.util.Scanner;

public class BigMonster extends Monster{

    private String image = "\uD83D\uDC79";

    BigMonster(int sizeBoard) {
        super(sizeBoard);
    }

    //    @Override
    public String getImage() {
        return image;
    }

    //    @Override
    public void setImage(String image) {
        this.image = image;
    }    @Override
    public char getDamage() {
        return 2;
    }

    // переопредилим метод:
    @Override
    public boolean taskMonster(int difficultGame){
        if (difficultGame == 1){
            return taskMonster();
        }else {
            Random r = new Random();
            int n = r.nextInt(2, 6);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = r.nextInt(1, difficultGame * 20);
            }
            char[] b = new char[n - 1];
            for (int i = 0; i < n - 1; i++) {
                int c = r.nextInt(1,difficultGame + 1);
                switch (c) {
                    case 1:
                        b[i] = '+';
                        break;
                    case 2:
                        b[i] = '-';
                        break;
                    case 3:
                        b[i] = '*';
                        break;
                }
            }
            System.out.println("Решите пример: ");
            for (int i = 0; i < n - 1; i++) {
                System.out.print(a[i] + " " + b[i] + " ");
            }
            System.out.print(a[b.length] + " = ?\n");
            int[] a1 = new int[a.length];
            char[] b1 = new char[b.length];
            int size = 0;
            a1[0] = a[0];
            for (int i = 0; i < b.length; i++) {
                if (b[i] == '*') {
                    a1[size] = a1[size] * a[i + 1];
                } else {
                    b1[size] = b[i];
                    a1[++size] = a[i + 1];
                }
            }
            int ansRight = a1[0];
            for (int i = 0; i < size; i++) {
                if (b1[i] == '+') {
                    ansRight += a1[i + 1];
                } else if (b1[i] == '-') {
                    ansRight -= a1[i + 1];
                }
            }
            Scanner sc = new Scanner(System.in);
            int ans = sc.nextInt();
            if (ansRight == ans) {
                System.out.println("Верно! Ты победил монстра");
                return true;
            }
            System.out.println("Ты проиграл эту битву!");
            return false;
        }

    }
    public boolean taskMonster() {
        return super.taskMonster(0);
    }
}