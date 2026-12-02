// clang-format off
// ============================================================================
// 1888. 使二进制字符串字符交替的最少反转次数 - 方法一：滑动窗口
//
// 【算法思路】
// 类型 1 操作等价于将字符串首尾相连成环，并在长度 2n 的串 s + s 上截取任意长度为 n 的窗口。目标交替串只有 「0101...」 与 「1010...」 两种，且两者与当前窗口的汉明距离之和恒为 n（互补）。
// 先统计初始窗口 [0, n-1] 与 「0101...」 的差异数 cnt，初始化 ans = min(cnt, n - cnt)。
// 随后窗口每次右移一格（移出 s[i]，移入 s[i] 在位置 i + n 的副本），O(1) 更新差异数 cnt 并刷新 ans = min(ans, cnt, n - cnt)。
//
// 【图示推演】
// 示例: s = 「111000」, n = 6, target = 「010101...」
// 初始窗口 「111000」 vs 「010101」: 差异 cnt=4, ans=min(4, 2)=2
// i=0 移出 s[0]='1'(原异 cnt-1=3), 移入位置6('0') s[0]='1'(异 cnt+1=4) -> min(4,2)=2
// i=1..5 类似滑动更新窗口差异，最终最小反转次数 ans = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为字符串 s 的长度，只需线性扫描两次。
// - 空间复杂度：O(1)，无需实际构造 s + s。
// ============================================================================
// clang-format on

class Solution {
    public int minFlips(String s) {
        int n = s.length();
        String target = "01";
        int cnt = 0;
        for (int i = 0; i < n; ++i) {
            // 统计初始窗口与 「0101...」 的差异位数
            if (s.charAt(i) != target.charAt(i & 1)) {
                ++cnt;
            }
        }
        // 两种交替目标互补，取 cnt 与 n - cnt 的最小值
        int ans = Math.min(cnt, n - cnt);
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) != target.charAt(i & 1)) {
                --cnt;
            }
            // 滑动窗口：扣除移出字符的差异，加上移入位置 i + n 的差异
            if (s.charAt(i) != target.charAt((i + n) & 1)) {
                ++cnt;
            }
            ans = Math.min(ans, Math.min(cnt, n - cnt));
        }
        return ans;
    }
}