// clang-format off
// ============================================================================
// 1067. 范围内的数字计数 - 方法一：数位 DP（前缀相减）
//
// 【题目描述】
// 给定一个在 0 到 9 之间的整数 d，和两个正整数 low 和 high 分别作为上下界。返回 d 在 low 和 high 之间的整数中出现的次数，包括边界 low 和 high。
//
// 示例 1：
//
// 输入：d = 1, low = 1, high = 13
// 输出：6
// 解释：
// 数字 d=1 在 1,10,11,12,13 中出现 6 次。注意 d=1 在数字 11 中出现两次。
//
// 示例 2：
//
// 输入：d = 3, low = 100, high = 250
// 输出：35
// 解释：
// 数字 d=3 在 103,113,123,130,131,...,238,239,243 出现 35 次。
//
// 提示：
//
// - 0 <= d <= 9
//
// - 1 <= low <= high <= 2×10^8
//
// 【算法思路】
// 统计区间 [low, high] 内所有整数中数字 d 出现的总次数，可利用前缀思想转化为 f(high) - f(low - 1)，其中 f(n) 表示 1..n 中数字 d 出现的次数。
// 在 f(n) 中将 n 从低到高拆成数位数组 a[1..len]，采用记忆化搜索 dfs(pos, cnt, lead, limit)：pos 为当前处理到的数位，cnt 为高位已填入的 d 的个数，lead 标记是否仍处于前导零状态，limit 标记当前位是否受限于原数上界 a[pos]。
// 特别注意当 lead 为真且当前位填 0 时，属于前导零而非有效数字 0，此时不累加 cnt（防止 d == 0 时误统计前导零）。
//
// 【图示推演】
// 示例: d = 1, low = 1, high = 13 -> 计算 f(13) - f(0)
// f(13): 拆位 a[2]=1, a[1]=3, 调用 dfs(pos=2, cnt=0, lead=true, limit=true)
//   pos=2 填 0(仍前导零): pos=1 可填 0..9 -> 仅 1 贡献 1 次
//   pos=2 填 1(cnt=1, limit=true): pos=1 可填 0..3 -> 10(1次), 11(2次), 12(1次), 13(1次)
// f(13) = 1 + (1 + 2 + 1 + 1) = 6, f(0) = 0 -> 最终返回 6
//
// 【复杂度分析】
// 时间复杂度：O(L^2 * 10)，其中 L = log10(high) <= 10 为十进制位数；空间复杂度：O(L^2)。
// ============================================================================
// clang-format on

class Solution {
    private int d;
    private int[] a = new int[11];
    private int[][] dp = new int[11][11];

    public int digitsCount(int d, int low, int high) {
        this.d = d;
        // 区间计数转化为 [1, high] 与 [1, low - 1] 两次求解相减
        return f(high) - f(low - 1);
    }

    private int f(int n) {
        for (var e : dp) {
            Arrays.fill(e, -1);
        }
        int len = 0;
        while (n > 0) {
            a[++len] = n % 10;
            n /= 10;
        }
        return dfs(len, 0, true, true);
    }

    private int dfs(int pos, int cnt, boolean lead, boolean limit) {
        if (pos <= 0) {
            return cnt;
        }
        // 在无限制且非前导零状态下命中缓存直接返回
        if (!lead && !limit && dp[pos][cnt] != -1) {
            return dp[pos][cnt];
        }
        int up = limit ? a[pos] : 9;
        int ans = 0;
        for (int i = 0; i <= up; ++i) {
            // 前导零阶段填 0 不增加有效计数 cnt
            if (i == 0 && lead) {
                ans += dfs(pos - 1, cnt, lead, limit && i == up);
            } else {
                ans += dfs(pos - 1, cnt + (i == d ? 1 : 0), false, limit && i == up);
            }
        }
        // 记录无前导零、无上界限制状态下的子问题答案
        if (!lead && !limit) {
            dp[pos][cnt] = ans;
        }
        return ans;
    }
}