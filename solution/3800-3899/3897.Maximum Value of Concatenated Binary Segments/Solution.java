// clang-format off
// ============================================================================
// 3897. 连接二进制片段得到的最大值 - 方法一：排序 + 贪心
// 【算法思路】
// 为使拼接后的二进制串数值最大，需令高位尽可能多地出现 1。将每个片段 (cnt1, cnt0) 分为三组：全 1 片段（cnt0 == 0）最先且按 cnt1 降序；既有 1 又有 0 的片段次之，按 cnt1 降序、cnt0 升序；全 0 片段（cnt1 == 0）垫后。
// 无需实际构造字符串：设总位数为 b，预处理 2^0..2^(b-1) mod (10^9 + 7)，按排序后的片段顺序从高位向低位推进，遇到 1 累加对应 2 的幂权值，遇到 0 直接跳过 cnt0 位。
// 【图示推演】
// 以 nums1 = [1, 2], nums0 = [1, 0] 为例：
//   片段 (1,1) 属第 1 组「10」，片段 (2,0) 属第 0 组「11」，总位数 b = 4
//   排序后顺序：[(2,0), (1,1)] -> 对应二进制串 「1110」
//   按位累加权值：2^3 + 2^2 + 2^1 = 8 + 4 + 2 = 14
// 【复杂度分析】
// 时间复杂度：O(n log n + m)，其中 m 为总位数；空间复杂度：O(n + m)。
// ============================================================================
// clang-format on

class Solution {
    private static final int MOD = 1_000_000_007;

    public int maxValue(int[] nums1, int[] nums0) {
        int n = nums1.length;
        int[][] pairs = new int[n][2];
        int b = 0;
        for (int i = 0; i < n; ++i) {
            pairs[i][0] = nums1[i];
            pairs[i][1] = nums0[i];
            b += nums1[i] + nums0[i];
        }

        Arrays.sort(pairs, (a, c) -> {
            int x1 = a[0], y1 = a[1];
            int x2 = c[0], y2 = c[1];
            // 按全 1、混合、全 0 分三组贪心排序以最大化拼接字典序
            int g1 = y1 == 0 ? 0 : x1 > 0 ? 1 : 2;
            int g2 = y2 == 0 ? 0 : x2 > 0 ? 1 : 2;
            if (g1 != g2) {
                return Integer.compare(g1, g2);
            }
            if (g1 == 0) {
                return Integer.compare(x2, x1);
            }
            if (g1 == 1) {
                if (x1 != x2) {
                    return Integer.compare(x2, x1);
                }
                return Integer.compare(y1, y2);
            }
            return Integer.compare(y1, y2);
        });

        long[] p = new long[b];
        p[0] = 1;
        for (int i = 1; i < b; ++i) {
            // 预处理 2 的各次幂对 MOD 取模的结果
            p[i] = p[i - 1] * 2 % MOD;
        }

        long ans = 0;
        --b;
        for (int[] pair : pairs) {
            int cnt1 = pair[0], cnt0 = pair[1];
            while (cnt1-- > 0) {
                // 从最高位起依次累加每个 1 的位权并跳过后续 cnt0 个 0
                ans = (ans + p[b--]) % MOD;
            }
            b -= cnt0;
        }
        return (int) ans;
    }
}
