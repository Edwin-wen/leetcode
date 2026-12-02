// clang-format off
// ============================================================================
// 1946. 子字符串突变后可能得到的最大整数 - 方法一：贪心
//
// 【算法思路】
// 为使突变后的整数最大，应从最高位（左端）开始寻找第一个突变后严格变大（change[d] > d）的位置作为突变子串的起点。
// 一旦开始突变（changed = true），只要后续位满足 change[d] >= d 就继续向右延伸（相等时虽不增大但可保持子串连续以惠及更右位）；
// 一旦遇到 change[d] < d，继续延伸会使数值变小，必须立即终止突变并跳出循环。
//
// 【图示推演】
// 以 num = 「132」, change = [9,8,5,0,3,6,4,2,6,8] 为例：
//   i=0: '1' → change[1]='8' > '1'，开始突变：num[0]='8', changed=true
//   i=1: '3' → change[3]='0' < '3'，已开始突变且变小，立即 break
// 最终得到 「832」。
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次从左到右扫描字符串。
// 空间复杂度：O(n)（或 C++ 原地修改为 O(1)），用于存储可变字符数组。
// ============================================================================
// clang-format on

class Solution {
    public String maximumNumber(String num, int[] change) {
        char[] s = num.toCharArray();
        boolean changed = false;
        for (int i = 0; i < s.length; ++i) {
            // 计算当前数字突变后的目标字符
            char d = (char) (change[s[i] - '0'] + '0');
            // 已开始突变且映射变小时立即终止
            if (changed && d < s[i]) {
                break;
            }
            // 映射严格变大时替换当前位并标记已突变
            if (d > s[i]) {
                changed = true;
                s[i] = d;
            }
        }
        return new String(s);
    }
}
