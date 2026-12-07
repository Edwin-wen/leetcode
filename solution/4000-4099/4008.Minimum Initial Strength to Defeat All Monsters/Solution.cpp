// clang-format off
// ============================================================================
// 4008. 击败所有怪物的最小初始强度 - 方法一：差分数组 + 二分查找
// 【算法思路】
// 区间临时加成可用差分数组 d 预处理，扫描怪物时对 d 求前缀和即可 O(1) 得到当前格的临时加成 bonus。
// 初始强度越大越容易通关，满足单调性，因此二分初始强度 v（上界 10^15）：每次线性模拟战斗，检查 v + bonus >= monsters[i]，击败后更新 v = max(0, v - monsters[i])。
// 【图示推演】
// monsters = [5, 10, 15], boosts = [[1, 1, 10]]
// 差分数组 d = [0, +10, -10, 0] -> 各位置加成 bonus = [0, 10, 0]
// 检验 v = 30:
//   i=0: 30+0 >= 5  -> 击败，v = 25
//   i=1: 25+10 >= 10 -> 击败，v = 15
//   i=2: 15+0 >= 15 -> 击败，v = 0 (可行)
// 二分收敛得到最小初始强度 30
// 【复杂度分析】
// 时间复杂度 O((n + m) log M)，空间复杂度 O(n)，n 为怪物数，m 为加成数，M = 10^15。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minInitialStrength(vector<int>& monsters, vector<vector<int>>& boosts) {
        int n = monsters.size();
        vector<long long> d(n + 1);
        for (auto& b : boosts) {
            // 差分数组记录区间 [l, r] 的临时加成增量
            d[b[0]] += b[2];
            d[b[1] + 1] -= b[2];
        }

        auto check = [&](long long v) -> bool {
            long long bonus = 0;
            for (int i = 0; i < n; i++) {
                bonus += d[i];
                // 当前强度加上临时加成不足怪物强度则无法击败
                if (v + bonus < monsters[i]) {
                    return false;
                }
                v -= monsters[i];
                if (v < 0) {
                    v = 0;
                }
            }
            return true;
        };

        long long left = 0, right = 1000000000000000LL;
        while (left < right) {
            long long mid = (left + right) / 2;
            // 二分查找满足 check(mid) 的最小初始强度
            if (check(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
};