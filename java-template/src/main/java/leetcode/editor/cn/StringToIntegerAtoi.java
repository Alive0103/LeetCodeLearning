/*
 * @lc app=leetcode.cn id=8 lang=java
 * @lcpr version=30201
 *
 * [8] 字符串转换整数 (atoi)
 */

package leetcode.editor.cn;

import java.util.*;
import leetcode.editor.common.*;

public class StringToIntegerAtoi {

    // @lc code=start
    class Solution {
        public int myAtoi(String str) {
            int n = str.length();
            int i = 0;
            long res = 0;
            int sign = 1;
            while(i < n && str.charAt(i) == ' '){
                i++;
            }
            if(i == n){
                return 0;
            }

            if(str.charAt(i) == '-'){
                sign = -1;
                i++;
            }else if (str.charAt(i) == '+') {
                i++;
            }
            if(i == n){
                return 0;
            }
            // 统计数字位
            while (i < n && '0' <= str.charAt(i) &&
             str.charAt(i) <= '9') {
                res = res * 10 + str.charAt(i) - '0';
                if (res > Integer.MAX_VALUE) {
                    break;
                }
                i++;
            }
            // 如果溢出，强转成 int 就会和真实值不同
            if ((int) res != res) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            return (int) res * sign;
        }
    }
    // @lc code=end
    
    public static void main(String[] args) {
        Solution solution = new StringToIntegerAtoi().new Solution();
        // put your test code here
        
    }
}



/*
// @lcpr case=start
// "42"\n
// @lcpr case=end

// @lcpr case=start
// " -042"\n
// @lcpr case=end

// @lcpr case=start
// "1337c0d3"\n
// @lcpr case=end

// @lcpr case=start
// "0-1"\n
// @lcpr case=end

// @lcpr case=start
// "words and 987"\n
// @lcpr case=end

 */

