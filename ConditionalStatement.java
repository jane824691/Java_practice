
import java.util.Scanner;

public class ConditionalStatement {

        /*
        * public 代表公開，允許其他類別存取
        * private 常使用於保護資料，例如密碼
        * static 定義類別方法
        */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        /*
        * || or時，當兩個布林值，其中一個為true，結果都為true
        */


        // 確保輸入是數字，避免輸入非數字時程式崩潰
        // System.out.print("請輸入一個整數: ");
        // if (scanner.hasNextInt()) {
        //     int number1 = scanner.nextInt();

        //     System.out.print("要加減乘除: ");
        //     if (scanner.hasNext()) {
        //         String operator = scanner.next();

        //         System.out.print("請輸入另一個整數: ");
        //         if (scanner.hasNextInt()) {
        //             int number2 = scanner.nextInt();
        //             switch (operator) { 
        //                 // 寫法 1：
        //                 // case "+":
        //                 //     System.out.println(number1 + number2);
        //                 //     break;
        //                 // case "-":
        //                 //     System.out.println(number1 - number2);
        //                 //     break;
        //                 // case "*":
        //                 //     System.out.println(number1 * number2);
        //                 //     break;
        //                 // case "/":
        //                 //     System.out.println(number1 / number2);
        //                 //     break;
        //                 // default:
        //                 //     System.out.println("無效的運算符");

        //                 // 寫法 2：
        //                 case "+" ->
        //                     System.out.println(number1 + number2);
        //                 case "-" ->
        //                     System.out.println(number1 - number2);
        //                 case "*" ->
        //                     System.out.println(number1 * number2);
        //                 case "/" ->
        //                     System.out.println(number1 / number2);
        //                 default ->
        //                     System.out.println("無效的運算符");
        //             }
        //         } else {
        //             System.out.println("請輸入一個有效的整數。");
        //         }

        //     } else {
        //         System.out.println("請輸入一個有效的運算符號。");
        //     }

        // } else {
        //     System.out.println("請輸入一個有效的整數。");
        // }

        // if (number > 0) {
        //     System.out.println("這個數字是正數");
        // } else if (number < 0) {
        //     System.out.println("這個數字是負數");
        // } else {
        //     System.out.println("這個數字是零");
        // }

        // 想改用下方較簡潔、可重複輸入的版本時，
        // 可以把上面的原始練習先註解，再取消下一行的註解：

        // betterCalculator(scanner);
        ConditionalStatement.betterCalculator(scanner); // class名稱+方法也可呼叫
    }

    /*
     * 較簡潔的寫法：把重複的「輸入檢查」抽成方法。
     * 好處是不用為每一個數字都寫一層 if / else，
     * 使用者輸入錯誤時也會一直提示，直到輸入正確為止。

     * void 代表沒有回傳值, 可直接使用 return 中斷值
     * 反之 , 未寫 void 代表方法一定要有 return 不然報錯
     */
    public static void betterCalculator(Scanner scanner) {
        int number1 = readInteger(scanner, "請輸入一個整數: ");
        String operator = readOperator(scanner);
        int number2 = readInteger(scanner, "請輸入另一個整數: ");

        switch (operator) {
            case "+" -> System.out.println("結果：" + (number1 + number2));
            case "-" -> System.out.println("結果：" + (number1 - number2));
            case "*" -> System.out.println("結果：" + (number1 * number2));
            case "/" -> {
                // 整數不能除以 0，否則程式會發生錯誤。
                if (number2 == 0) {
                    System.out.println("錯誤：除數不能是 0。");
                } else {
                    System.out.println("結果：" + (number1 / number2));
                }
            }
        }
    }

    // 讀取整數；輸入 abc 等非整數時，會要求使用者重新輸入。
    public static int readInteger(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);

            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }

            System.out.println("輸入錯誤，請輸入整數。");
            scanner.next(); // 把錯誤的輸入（例如 abc）讀掉，避免無限迴圈。
        }
    }

    // 讀取運算子；只接受 +、-、*、/ 四種字元。
    public static String readOperator(Scanner scanner) {
        while (true) {
            System.out.print("要加減乘除（+、-、*、/）: ");
            String operator = scanner.next();

            if (operator.equals("+") || operator.equals("-")
                    || operator.equals("*") || operator.equals("/")) {
                return operator;
            }

            System.out.println("輸入錯誤，請輸入 +、-、* 或 /。");
        }
    }
}
