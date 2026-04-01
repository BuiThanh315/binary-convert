import java.util.LinkedList;
import java.util.Scanner;

public class BinaryConvert {
    private static final int BINARY_COEFFICIENT = 2;

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        StackConvert stackConvert = new StackConvert<>();

        System.out.print("Nhập số thập phân: ");
        int number = scanner.nextInt();

        convert(number, stackConvert);
        System.out.print("Chuyển đổi sang nhị phân: ");
        stackConvert.binaryDisplay();
    }

    public static void convert(int number, StackConvert stack){
        while (number >= 1){
            int binaryNumber = number % BINARY_COEFFICIENT;
            number = number / BINARY_COEFFICIENT;
            stack.push(binaryNumber);
        }
    }
}
