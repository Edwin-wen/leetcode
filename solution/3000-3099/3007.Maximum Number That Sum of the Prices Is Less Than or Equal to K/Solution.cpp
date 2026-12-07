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
public:
    long long findMaximumNumber(long long k, int x) {
        using ll = long long;
        ll l = 1, r = 1e17;
        ll num = 0;
        ll f[65][65];
        auto dfs = [&](this auto&& dfs, int pos, int cnt, bool limit) -> ll {
            if (pos == 0) {
                return cnt;
            }
            if (!limit && f[pos][cnt] != -1) {
                return f[pos][cnt];
            }
            // 受限时当前二进制位上限为 num 的对应位，否则可取 0 或 1
            int up = limit ? num >> (pos - 1) & 1 : 1;
            ll ans = 0;
            for (int i = 0; i <= up; ++i) {
                // 若当前位填 1 且位置 pos 为 x 的倍数，则累计价值 cnt 加 1
                ans += dfs(pos - 1, cnt + (i == 1 && pos % x == 0), limit && i == up);
            }
            if (!limit) {
                f[pos][cnt] = ans;
            }
            return ans;
        };
        while (l < r) {
            // 二分查找累加价值不超过 k 的最大数字
            ll mid = (l + r + 1) >> 1;
            num = mid;
            memset(f, -1, sizeof(f));
            int pos = 64 - __builtin_clzll(mid);
            if (dfs(pos, 0, true) <= k) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};
