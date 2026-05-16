import java.util.Scanner;

public class Ch3_1 {

    public static void main(String[] args) {

        System.out.println("請執行動作：");
        System.out.println("1.Play");
        System.out.println("2.Stop");
        System.out.println("3.Exit");

        Scanner scan = new Scanner(System.in);
        int action = scan.nextInt();
        if (action == 1) {
            System.out.println("準備開始播放");
        } else if (action == 2) {
            System.out.println("準備停止");
        } else if (action == 3) {
            System.out.println("準備離開");
        } else {
            System.out.println("輸入錯誤");
        }
        scan.close();
    }

}
