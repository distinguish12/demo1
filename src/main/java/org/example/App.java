package org.example;

/**
 * Demo1 应用程序入口
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello from Demo1!");
        
        StringUtils utils = new StringUtils();
        System.out.println(utils.reverse("Hello"));
        System.out.println(utils.isPalindrome("racecar"));
    }
}
