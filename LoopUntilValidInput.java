
import java.util.Scanner;

public class LoopUntilValidInput {

    public static void LoopUntilValidInput(String[] args) {
        Scanner s = new Scanner(System.in);
        // int x = s.nextInt(); // 取得使用者輸入的整數
        // String text = s.next(); // 取得使用者輸入的字串
        // int number;

        /* 
        * break 用法 
        */
        // while (true) {
        //     System.out.print("請輸入一個整數: ");
        //     if (number > 0) {
        //         break;
        //     } else {
        //         System.out.println("輸入錯誤再來一次");
        //     }
        // }


        /* 
        * continue 用法
         */
        for (int number = 0; number <= 6; number++) {
        number = s.nextInt();

        if ( number%3 == 0){
            continue; // 強制返回迴圈的上方, 也就是 for 的 number
        }
        System.out.println(); // 3 可被整除故一直被跳過, 實際結果為 1, 2, 4, 5
        }

    }
}
