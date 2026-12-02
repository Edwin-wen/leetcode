// clang-format off
// ============================================================================
// 2259. 移除指定数字得到的最大结果 - 方法二：贪心
// 【算法思路】
// 从左到右扫描字符串，若某个位置 i 满足 number[i] == digit 且 number[i] < number[i + 1]，删除该位置会使第 i 位由较小的 digit 变为较大的 number[i + 1]，高位立刻变大，必然是最优解，直接终止循环。
// 若所有等于 digit 的位置均不小于其下一位（删除任意一个都会使高位变小或不变），则应尽量推迟这种损失，即删除最后一次出现的位置 last。
// 【图示推演】
// 以 number = 「1231」, digit = 「1」 为例：
//   i=0: number[0]='1' < number[1]='2' -> 立即选中 last=0 并跳出
//   删除下标 0 得到 「231」。
// 若 number = 「551」, digit = 「5」：无递增位，选最后一次出现 last=1，得到 「51」。
// 【复杂度分析】
// 时间复杂度：O(n)，单次线性扫描即可确定唯一删除位置。
// 空间复杂度：O(n)，用于构造返回字符串。
// ============================================================================
// clang-format on

class Solution {
    public String removeDigit(String number, char digit) {
        int last = -1;
        int n = number.length();
        for (int i = 0; i < n; ++i) {
            char d = number.charAt(i);
            if (d == digit) {
                // 记录 digit 最近一次出现的位置
                last = i;
                // 若当前 digit 小于下一位，删除它可使高位变大，直接贪心选定
                if (i + 1 < n && d < number.charAt(i + 1)) {
                    break;
                }
            }
        }
        // 删除选定位置 last 并返回结果
        return number.substring(0, last) + number.substring(last + 1);
    }
}