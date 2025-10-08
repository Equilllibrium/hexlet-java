package io.hexlet;
import org.apache.commons.lang3.StringUtils;

public class One {
    public static void main(String[] args) {
        var originalWord = "Hexlet";
        var reversedWord = StringUtils.reverse(originalWord);
        System.out.println(reversedWord);
    }
}
