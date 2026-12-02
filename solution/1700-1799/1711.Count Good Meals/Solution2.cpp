// clang-format off
// ============================================================================
// 1711. 大餐计数 - 方法二：先统计频次 + 枚举二的幂
// 【算法思路】
// 先用哈希表 cnt 统计所有美味程度的出现频次，再枚举 2 的幂 s = 2^0, 2^1, ..., 2^21。
// 对哈希表中每个键值对 (a, m)，令 b = s - a：若 b 在 cnt 中，当 a == b 时贡献 m * (m - 1)，否则贡献 m * cnt[b]；每对无序组合被统计了 2 次，最后右移 1 位再对 10^9 + 7 取模。
// 【图示推演】
// 以 deliciousness = [1, 1, 3] 为例，cnt = {1: 2, 3: 1}：
// s=2: a=1, b=1 -> 2*(2-1) = 2
// s=4: a=1, b=3 -> 2*1 = 2；a=3, b=1 -> 1*2 = 2
// 总计 6，右移 1 位得 3（1 对 (1,1) + 2 对 (1,3)）
// 【复杂度分析】
// 时间复杂度：O(n + U log M)；空间复杂度：O(U)，U 为不同元素个数，M <= 2^20。
// ============================================================================
// clang-format on

class Solution {
public:
    const int mod = 1e9 + 7;

    int countPairs(vector<int>& deliciousness) {
        unordered_map<int, int> cnt;
        for (int& d : deliciousness) ++cnt[d];
        long long ans = 0;
        // 枚举 2^0 到 2^21 所有可能的 2 的幂
        for (int i = 0; i < 22; ++i) {
            int s = 1 << i;
            for (auto& [a, m] : cnt) {
                int b = s - a;
                if (!cnt.count(b)) continue;
                // 累加有序配对数，相同值时需排除自身配对
                ans += 1ll * m * (a == b ? (m - 1) : cnt[b]);
            }
        }
        // 每对无序组合被计算两次，除以 2 后取模
        ans >>= 1;
        return ans % mod;
    }
};