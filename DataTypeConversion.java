public class DataTypeConversion {
    public static void main(String[] args){
        // 數字型態間的轉換
        // 數字型態大小的排序：double > float > long > int > short > byte
        // 小範圍轉到大範圍：自動轉換
        // byte b = 10;
        // int x = b; // byte -> int
        // System.out.println("x = " + x); // 順利, 不會報error

        // 大範圍轉到小範圍：強制轉換
        // byte y =x; // 錯誤，因為int範圍大於byte範圍
        // long x = 100;
        // byte y = (byte)x; // long -> byte
        // System.out.println("y = " + y); // 數值轉換易失真；原理是改成二進位後，高位元去掉

        // float f = (float)3.141592689;
        // System.out.println("f = " + f); // 實際3.1415927

        // 字串轉換成數字
        // String str1 = "34";
        // int x = Integer.parseInt(str1); // 字串 -> 整數
        // System.out.println("x = " + x);
        // str1 = "3.1415";
        // // java 不允許直接就寫宣告變數 str2 = "3.14"; 會error
        // // 只允許先宣告後才後續寫 str1 = "3.1415";
        // double y = Double.parseDouble(str1); // 字串 -> 浮點數
        // System.out.println("y = " + y);

        // 數字轉換成字串
        // int x = 34;
        // String str1 = String.valueOf(x); // 整數 -> 字串
        // System.out.println("str1 = " + str1);
        // str1= String.valueOf(3.14159F); // 浮點數 -> 字串
        // System.out.println("str1 = " + str1);
        boolean b = true;
        System.out.println("b = " + b);
    }
}