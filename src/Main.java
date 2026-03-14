//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                return i;
            }

        }
        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {2, 5, 3, 4};
        int target = 3;

        Main m = new Main();
        System.out.println(m.linearSearch(arr, target));


    }
}