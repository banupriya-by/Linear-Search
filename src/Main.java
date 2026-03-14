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

        int[] arr = {2, 10, 20, 45, 5, 3, 4};
        int target = 3;

        Main m = new Main();
        int value = m.linearSearch(arr, target);

        if (value == -1) {
            System.out.println("Element is not present in the array");
        } else {
            System.out.println("Element present at index " + value);
        }

    }
}