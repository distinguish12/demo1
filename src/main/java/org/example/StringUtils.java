package org.example;

/**
 * 字符串工具类
 */
public class StringUtils {

    /**
     * 反转字符串
     * @param str 输入字符串
     * @return 反转后的字符串
     */
    public String reverse(String str) {
        if (str == null) {
            return null;
        }
        return new StringBuilder(str).reverse().toString();
    }

    /**
     * 判断是否为回文字符串
     * @param str 输入字符串
     * @return 是否为回文
     */
    public boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }
        String reversed = reverse(str);
        return str.equals(reversed);
    }

    /**
     * 统计字符出现次数
     * @param str 输入字符串
     * @param ch 目标字符
     * @return 出现次数
     */
    public int countChar(String str, char ch) {
        if (str == null) {
            return 0;
        }
        int count = 0;
        for (char c : str.toCharArray()) {
            if (c == ch) {
                count++;
            }
        }
        return count;
    }
}
