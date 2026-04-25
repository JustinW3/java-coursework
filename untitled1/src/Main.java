//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int[] arr = {2, 3, 4, 5};
        Display(arr);
        arr = DoubleNumbers(arr);
        Display(arr);
        Sum(arr);

    }

    public static void Display(int[] myArr) {
        for (int i = 0; i < myArr.length; i++) {
            //arr[i] = i;
            System.out.print(myArr[i] + "\t");
        }
        System.out.print("\n");

    }

    public static int[] DoubleNumbers(int[] myArr) {
        for (int i = 0; i < myArr.length; i++) {
            myArr[i] *= 2;
        }
        return myArr;


        }
    public static void Sum(int[]myArr){
        int accumulator = 0;
        for (int i = 0; i < myArr.length; i++){
            accumulator += myArr[i];
        }
        System.out.println("Sum: " + accumulator);
    }

}