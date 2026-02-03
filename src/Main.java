import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Selection selection = new Selection();
        Bubble bubble = new Bubble();
        int[] arr = {10,9,1,5,2,9};
        //selection.sort(arr);
        bubble.sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}