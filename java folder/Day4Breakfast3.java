public class Day4Breakfast3{
    public static int findIndex(int[] num, int target) {
        for (int index = 0; index < num.length; index++) {
            if (num[index] == target) {
                return index;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 45, 50};
        System.out.println(findIndex(numbers, 30));
        System.out.println(findIndex(numbers, 99));
    }
}
