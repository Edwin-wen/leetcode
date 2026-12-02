// clang-format off
// ============================================================================
// 638. 大礼包 - 方法一：状态压缩 + 记忆化搜索
//
// 【算法思路】
// 物品种类 n <= 6 且每种需求至多 10 件，因此可用 4 个二进制位编码一种物品的剩余需求量，整个购物清单压缩为一个不超过 24 位的整数 mask。
// 定义 dfs(cur) 返回满足剩余清单 cur 的最低花费：先计算全部按单品原价购买的花费作为基准，再遍历每个大礼包，若该礼包内每种物品均不超过当前剩余需求，则扣除对应位段得到 nxt 并递归转移，同时用哈希表记忆化每个状态。
//
// 【图示推演】
// price = [2, 5], special = [[3,0,5], [1,2,10]], needs = [3, 2]
//   压缩编码 (每项4位): needs=[3,2] -> mask = (2 << 4) | 3 = 0x23
//   dfs(0x23):
//     原价直接买: 3*2 + 2*5 = 16
//     用礼包1 [3,0,5]: 剩 [0,2] -> 5 + dfs(0x20) = 5 + 10 = 15
//     用礼包2 [1,2,10]: 剩 [2,0] -> 10 + dfs(0x02) = 10 + 4 = 14 (最优)
//
// 【复杂度分析】
// 时间复杂度 O(n * k * m^n)，空间复杂度 O(m^n)，其中 n <= 6 为物品种数，k 为大礼包数，m <= 11 为每种需求的状态数。
// ============================================================================
// clang-format on

class Solution {
public:
    int shoppingOffers(vector<int>& price, vector<vector<int>>& special, vector<int>& needs) {
        const int bits = 4;
        int n = needs.size();
        unordered_map<int, int> f;
        int mask = 0;
        // 将各物品的需求数量按每项 4 个二进制位压缩进整数 mask
        for (int i = 0; i < n; ++i) {
            mask |= needs[i] << (i * bits);
        }
        function<int(int)> dfs = [&](int cur) {
            // 记忆化命中时直接返回已计算过的最小花费
            if (f.contains(cur)) {
                return f[cur];
            }
            int ans = 0;
            // 基准方案：当前剩余清单全部按单品原价购买
            for (int i = 0; i < n; ++i) {
                ans += price[i] * ((cur >> (i * bits)) & 0xf);
            }
            for (const auto& offer : special) {
                int nxt = cur;
                bool ok = true;
                for (int j = 0; j < n; ++j) {
                    // 校验大礼包内每种物品数量是否都不超过当前剩余需求
                    if (((cur >> (j * bits)) & 0xf) < offer[j]) {
                        ok = false;
                        break;
                    }
                    nxt -= offer[j] << (j * bits);
                }
                if (ok) {
                    // 扣减礼包物品后递归求解剩余清单，更新最小花费
                    ans = min(ans, offer[n] + dfs(nxt));
                }
            }
            f[cur] = ans;
            return ans;
        };
        return dfs(mask);
    }
};