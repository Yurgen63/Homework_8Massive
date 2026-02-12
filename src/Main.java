//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        int[] one = new int[]{1, 2, 3};
        double[] two = {1.57, 7.654, 9.986};
        int[] three = new int[]{21, 22, 23, 24, 25, 27};

        System.out.println("Задача 2");
        for (int i = 0; i < one.length; i++) {
            if (i == one.length - 1) {
                System.out.print(one[i]);
                break;
            }
            System.out.print(one[i] + ", ");
        }
        System.out.println();
        for (int i = 0; i < two.length; i++) {
            if (i == two.length - 1) {
                System.out.print(two[i]);
                break;
            }
            System.out.print(two[i] + ", ");
        }
        System.out.println();
        for (int i = 0; i < three.length; i++) {
            if (i == three.length - 1) {
                System.out.print(three[i]);
                break;
            }
            System.out.print(three[i] + ", ");
        }
        System.out.println();
        System.out.println("Задача 3");
        for (int i = one.length - 1; i >= 0; i--) {
            if (i > 0) {
                System.out.print(one[i] + ", ");
            } else {
                System.out.print(one[i]);
            }
        }
        System.out.println();
        for (int i = two.length - 1; i >= 0; i--) {
            if (i > 0) {
                System.out.print(two[i] + ", ");
            } else {
                System.out.print(two[i]);
            }
        }
        System.out.println();
        for (int i = three.length - 1; i >= 0; i--) {
            if (i > 0) {
                System.out.print(three[i] + ", ");
            } else {
                System.out.print(three[i]);
            }
        }
        System.out.println();
        System.out.println("Задача 4");
        for (int i = 0; i < one.length; i++) {
            if (one[i] % 2 != 0) {
                one[i] += 1;
            }
            System.out.print(one[i] + ", ");
        }
    }
}