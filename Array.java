
import java.util.Scanner;

public class Array {

    public static void main(String[] args) {
        // 陣列基本寫法
        // int[] grades = new int[3]; // int[3] 這個3指的是陣列長度
        /* 
        *  [0, 0, 0]
        *   0  1  2  陣列算法
         */
        // System.out.println("陣列長度: " + grades.length);

        // grades[0] = 90;
        // grades[1] = 70;
        // grades[2] = 85;


        // 陣列也可以寫成直接給值, 包花括號{}
        // int[] grades = new int[]{90, 70, 80};
        // for (int i = 0; i < grades.length; i++) {
        //     System.out.println(i); // 會印出 0 1 2
        //     System.out.println(grades[i]); // 印出grades[0], grades[1], grades[2]
        // }



        System.out.println("請輸入幾位學生");
        Scanner s = new Scanner(System.in);
        int number = s.nextInt();
        int[] grade = new int[number];
        System.out.println("請逐一輸入學生分數");
        int total = 0;
        for (int i = 0; i < grade.length; i++) {
            // System.out.print(grade[i]);
            grade[i] = s.nextInt();
        }

        for (int i = 0; i < grade.length; i++) {
            total += grade[i]; // 這個才是加總合 total = total + grade[i];
            // total =+ grade[i]; 變成把 total 變為最後一個輸入
        }
        System.out.print("total = " + total);


        /*
        System.out.println(grades[0]); // 初始未給值的話預設皆為0
        System.out.println(grades[1]); // 初始未給值的話預設皆為0
        System.out.println(grades[2]); // 初始未給值的話預設皆為0
         */
    }
}
