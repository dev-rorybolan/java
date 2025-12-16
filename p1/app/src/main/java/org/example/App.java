
package org.example;
import java.lang.Thread;
public class App {

    private static String multiply(String value, int num) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < num; i++) {
            builder.append(value);
        }
        return builder.toString();
    }
    public static void main(String[] args) throws InterruptedException {
        System.out.println(multiply("                                                                                               \n", 20));
        for (int i = 0; i < 100; i++) {
            String tobeprinted = multiply("X", i) + multiply("O", 100-(i+1));
            System.out.printf("%s\r", tobeprinted);
            Thread.sleep(250);
        }
    }
}
