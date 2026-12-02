// clang-format off
// ============================================================================
// 2024. 考试的最大困扰度 - 方法一：滑动窗口
//
// 【算法思路】
// 目标是将连续区间全部变为 'T'（最多改 k 个 'F'）或全部变为 'F'（最多改 k 个 'T'），分别计算两种情况的最大长度取较大值即可。
// 设计滑动窗口函数 f(c) 计算最多包含 k 个字符 c 的最长子串长度：右指针每步右移并统计窗口内字符 c 的数量 cnt；若 cnt > k，则左指针 l 右移一步（窗口长度非严格递增，不缩小）。
// 遍历结束时，最终窗口宽度 n - l 即为历史出现过的最大合法窗口长度。
//
// 【图示推演】
// 以 answerKey = 「TFFT」, k = 1 为例，求 f('T')（最多替换 1 个 'T' 变成全 'F'）：
//   r=0('T'): cnt=1<=1, l=0, 宽1
//   r=1('F'): cnt=1<=1, l=0, 宽2
//   r=2('F'): cnt=1<=1, l=0, 宽3
//   r=3('T'): cnt=2>1 -> 移除 s[0]='T', cnt=1, l=1, 宽3 ==> n - l = 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 answerKey 的长度，两次线性扫描。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    private char[] s;
    private int k;

    public int maxConsecutiveAnswers(String answerKey, int k) {
        s = answerKey.toCharArray();
        this.k = k;
        // 分别求替换 'T' 与替换 'F' 两种情况下的最长连续段
        return Math.max(f('T'), f('F'));
    }

    private int f(char c) {
        int l = 0, cnt = 0;
        for (char ch : s) {
            // 统计窗口内字符 c 的出现次数
            cnt += ch == c ? 1 : 0;
            // 超出 k 次修改额度时右移左指针 l，最终 n - l 即为最大长度
            if (cnt > k) {
                cnt -= s[l++] == c ? 1 : 0;
            }
        }
        return s.length - l;
    }
}