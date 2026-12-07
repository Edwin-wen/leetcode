// clang-format off
// ============================================================================
// 3007. 价值和小于等于 K 的最大数字 - 方法一：二分查找 + 数位 DP
// 【算法思路】
// 从 1 到 num 的累加价值随 num 单调不减，因此可以在 [1, 10^17]（或 10^18）范围内二分查找最大的合法数字 num。
// 对于给定的二分中点 mid，使用二进制数位 DP（记忆化搜索 dfs(pos, cnt, limit)）统计 [0, mid] 中所有数字在 x, 2x, 3x... 位置上二进制 1 的总数，判断其是否 <= k。
// 【图示推演】
// 以 k = 9, x = 1 为例，二分过程：
//   检查 mid = 6 (二进制 110)：1..6 的二进制中 1 的总数 = 1+1+2+1+2+2 = 9 <= 9 -> 合法，l = 6
//   检查 mid = 7 (二进制 111)：1..7 的二进制中 1 的总数 = 9 + 3 = 12 > 9 -> 超限，r = 6
// 二分收敛于 l = 6。
// 【复杂度分析】
// 时间复杂度 O(log^3 k)（二分 O(log k) 次，每次数位 DP 状态数 O(log^2 k)）；空间复杂度 O(log^2 k)。
// ============================================================================
// clang-format on

class Solution {
    private int x;
    private long num;
    private Long[][] f;

    public long findMaximumNumber(long k, int x) {
        this.x = x;
        long l = 1, r = (long) 1e17;
        while (l < r) {
            long mid = (l + r + 1) >>> 1;
            num = mid;
            f = new Long[65][65];
            int pos = 64 - Long.numberOfLeadingZeros(mid);
            // 若 1..mid 的总价值不超过 k，则更新左边界继续向右二分
            if (dfs(pos, 0, true) <= k) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }

    private long dfs(int pos, int cnt, boolean limit) {
        if (pos == 0) {
            return cnt;
        }
        if (!limit && f[pos][cnt] != null) {
            return f[pos][cnt];
        }
        long ans = 0;
        // 受限时当前二进制位上限为 num 的对应位
        int up = limit ? (int) (num >> (pos - 1) & 1) : 1;
        for (int i = 0; i <= up; ++i) {
            // 当前位填 1 且位次为 x 的倍数时累加价值计数
            ans += dfs(pos - 1, cnt + (i == 1 && pos % x == 0 ? 1 : 0), limit && i == up);
        }
        if (!limit) {
            f[pos][cnt] = ans;
        }
        return ans;
    }
}