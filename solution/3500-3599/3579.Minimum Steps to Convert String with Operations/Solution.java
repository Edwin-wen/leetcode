// clang-format off
// ============================================================================
// 3579. 字符串转换需要的最小操作数 - 方法一：贪心 + 动态规划
//
// 【算法思路】
// 定义 f[i] 表示将 word1 前 i 个字符转换为 word2 前 i 个字符所需的最小操作数，枚举最后一段起点 j 进行转移。
// 对于子串 [l, r]，反转操作至多做一次且可放在最前，因此比较不反转 calc(l, r, false) 与先反转 1 + calc(l, r, true) 的较小值。
// 在 calc 中，遍历位置对比字符对 (a, b)：若 a != b 且此前存在互逆的未配对 (b, a)，则两者可用一次交换同时解决，否则记入待处理计数并将操作数加 1。
//
// 【图示推演】
// 以 word1 = 「abcdf」, word2 = 「dacbe」 为例：
// 子串 [0,1] (「ab」->「da」): 不反转需 2 次；先反转得「ba」再替换 b->d 共 1+1=2 次
// 子串 [2,2] (「c」->「c」): 需 0 次，f[3] = f[2] + 0 = 2
// 子串 [3,4] (「df」->「be」): 需 2 次替换，f[5] = f[3] + 2 = 4
//
// 【复杂度分析】
// 时间复杂度 O(n^3 + |Σ|^2)，空间复杂度 O(n + |Σ|^2)，其中 n 为字符串长度，|Σ| = 26。
// ============================================================================
// clang-format on

class Solution {
    public int minOperations(String word1, String word2) {
        int n = word1.length();
        int[] f = new int[n + 1];
        Arrays.fill(f, Integer.MAX_VALUE);
        f[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                // 分别计算子串 [j, i-1] 不反转与先反转一次的操作代价
                int a = calc(word1, word2, j, i - 1, false);
                int b = 1 + calc(word1, word2, j, i - 1, true);
                int t = Math.min(a, b);
                // 状态转移：更新将前 i 个字符转换完成的最小操作数
                f[i] = Math.min(f[i], f[j] + t);
            }
        }
        return f[n];
    }

    private int calc(String word1, String word2, int l, int r, boolean rev) {
        int[][] cnt = new int[26][26];
        int res = 0;
        for (int i = l; i <= r; i++) {
            // 若选择反转，则将 word1 的下标从右向左映射
            int j = rev ? r - (i - l) : i;
            int a = word1.charAt(j) - 'a';
            int b = word2.charAt(i) - 'a';
            if (a != b) {
                // 若存在互逆字符对 (b, a)，可通过一次交换配对消去
                if (cnt[b][a] > 0) {
                    cnt[b][a]--;
                } else {
                    // 否则记录当前失配字符对 (a, b) 并累加一次操作
                    cnt[a][b]++;
                    res++;
                }
            }
        }
        return res;
    }
}
