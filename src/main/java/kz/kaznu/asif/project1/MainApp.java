package kz.kaznu.asif.project1;

import java.util.Scanner;

public class MainApp {
    public static String safeModifyString(String s, int index, String newChar) {
        if(index < 0 || index > s.length()-1){
            return "";
        }
        char[] arr = s.toCharArray();
        arr[index] = newChar.toCharArray()[0];
        return new String(arr);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        int index = Integer.parseInt(scanner.nextLine());
        String newChar = scanner.nextLine();
        scanner.close();
        String res = safeModifyString(s, index, newChar);
        System.out.println(res);
    }
}
