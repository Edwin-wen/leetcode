// clang-format off
// ============================================================================
// 1556. 千位分隔数 - 方法一：模拟
// 【算法思路】
// 1. 从低位到高位循环对 n 取余得到当前个位数字，追加到结果序列并令计数器 cnt 加 1。
// 2. 若 n 变为 0 则结束循环（避免在最高位前多加点号）；否则当 cnt == 3 时追加「.」并清零 cnt。
// 3. 循环结束后将字符序列反转即可得到最终的千位分隔字符串。
// 【图示推演】
// 以 n = 1234 为例：
//   n=1234 -> 取 4, cnt=1, ans=「4」
//   n=123  -> 取 3, cnt=2, ans=「43」
//   n=12   -> 取 2, cnt=3 且 n=1!=0 -> 加「.」, cnt=0, ans=「432.」
//   n=1    -> 取 1, n=0 退出 -> 反转得「1.234」
// 【复杂度分析】
// 时间复杂度：O(log n)，空间复杂度：O(log n)（不计返回值为 O(1)）。
// ============================================================================
// clang-format on

class Solution {
    public String thousandSeparator(int n) {
        int cnt = 0;
        StringBuilder ans = new StringBuilder();
        while (true) {
            // 取余获取最低位数字并缩小 n
            int v = n % 10;
            n /= 10;
            ans.append(v);
            ++cnt;
            // 若已无剩余高位则退出，避免多余点号
            if (n == 0) {
                break;
            }
            // 每满 3 位追加千位分隔符并清零计数
            if (cnt == 3) {
                ans.append('.');
                cnt = 0;
            }
        }
        // 反转 StringBuilder 得到正序结果
        return ans.reverse().toString();
    }
}