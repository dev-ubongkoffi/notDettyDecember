public class BreakFastDay2 {

    public static boolean InLove(int flower1, int flower2) {

        if (flower1 % 2 == 0 && flower2 % 2 != 0) {
            return true;
        } else if (flower1 % 2 != 0 && flower2 % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {

        System.out.println(InLove(10, 7));
        System.out.println(InLove(8, 9));
        System.out.println(InLove(7, 8));

    }
}
