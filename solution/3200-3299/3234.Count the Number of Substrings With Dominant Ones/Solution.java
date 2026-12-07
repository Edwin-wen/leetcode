// clang-format off
// ============================================================================
// 3234. 统计 1 显著的字符串的数量 - 方法一：预处理 + 枚举
// 【算法思路】
// 1 显著子串满足 cnt1 >= cnt0^2，因此 cnt0 至多为 sqrt(n)。预处理 nxt[i] 表示从位置 i 开始第一个字符「0」的下标（不存在则为 n）。
// 固定左端点 i，令指针 j 沿 nxt[j + 1] 逐个跳转到下一个「0」的位置并递增 cnt0；在每段「0」之间，最多有 cnt1 = nxt[j + 1] - i - cnt0 个「1」，若 cnt1 >= cnt0^2，则合法右端点个数为 min(nxt[j + 1] - j, cnt1 - cnt0^2 + 1)。
// 【图示推演】
// 示例: s = 「00011」, n = 5, nxt = [0, 1, 2, 5, 5, 5]
// i=2 (s[2]='0'): cnt0=1, j=2 -> nxt[3]=5, cnt1=5-2-1=2 >= 1^2
//   右端点可选 min(5-2, 2-1+1) = 2 个 (s[2..3]=「01」, s[2..4]=「011」)
// i=3 (s[3]='1'): cnt0=0, j=3 -> nxt[4]=5, cnt1=2 >= 0 -> 加 2 个
// i=4 (s[4]='1'): cnt0=0, j=4 -> nxt[5]=5, cnt1=1 >= 0 -> 加 1 个
// 总计 ans = 5
// 【复杂度分析】
// 时间复杂度 O(n sqrt(n))，空间复杂度 O(n)，其中 n 为字符串 s 的长度。
// ============================================================================
// clang-format on

class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length();
        int[] nxt = new int[n + 1];
        nxt[n] = n;
        // 逆序预处理每个位置及其右侧第一个字符 0 的下标
        for (int i = n - 1; i >= 0; --i) {
            nxt[i] = nxt[i + 1];
            if (s.charAt(i) == '0') {
                nxt[i] = i;
            }
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int cnt0 = s.charAt(i) == '0' ? 1 : 0;
            int j = i;
            // 沿 0 的位置跳跃枚举 cnt0，保证 cnt0^2 <= n
            while (j < n && 1L * cnt0 * cnt0 <= n) {
                int cnt1 = nxt[j + 1] - i - cnt0;
                if (cnt1 >= cnt0 * cnt0) {
                    // 累加当前 0 计数区间内满足 1 显著条件的合法右端点数
                    ans += Math.min(nxt[j + 1] - j, cnt1 - cnt0 * cnt0 + 1);
                }
                j = nxt[j + 1];
                ++cnt0;
            }
        }
        return ans;
    }
}
