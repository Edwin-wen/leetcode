// clang-format off
// ============================================================================
// 3930. 插入后第 K 大更新的幂 II - 方法一：有序列表
// 【题目描述】
// 给定一个整数数组 nums 和一个整数 p。
//
// 同时给定一个二维整数数组 queries，其中每个 queries[i] = [val_i, k_i]。
//
// 对于每次查询：
//
// - 将 val_i 插入到 nums。
//
// - 令 x 为当前 nums 中第 k_i 个 最大 的元素。
//
// - 将 p 更新 为 p^x % (10^9 + 7)。
//
// 返回数组 ans，其中 ans[i] 表示在第 i 次查询后 p 的值。
//
// 示例 1：
//
// 输入：nums = [2], p = 4, queries = [[3,1],[1,2]]
//
// 输出：[64,4096]
//
// 解释：
//
// |
//
// | i |
// | val_i |
// | 当前
//
// nums |
// | k_i |
// | 第 k_i
//
// 大 |
// | p |
// | 新的 p = p^k % (10^9 + 7) |
//
// |
//
// | 0 |
// | 3 |
// | [2, 3] |
// | 1 |
// | 3 |
// | 4 |
// | 4^3 % (10^9 + 7) = 64 |
//
// | 1 |
// | 1 |
// | [2, 3, 1] |
// | 2 |
// | 2 |
// | 64 |
// | 64^2 % (10^9 + 7) = 4096 |
//
// 因此，ans = [64, 4096]。
//
// 示例 2：
//
// 输入：nums = [7,5], p = 6, queries = [[4,3],[7,2]]
//
// 输出：[1296,220296870]
//
// 解释：
//
// |
//
// | i |
// | val_i |
// | 当前
//
// nums |
// | k_i |
// | 第 k_i
//
// 大 |
// | p |
// | 新的 p = p^k % (10^9 + 7) |
//
// |
//
// | 0 |
// | 4 |
// | [7, 5, 4] |
// | 3 |
// | 4 |
// | 6 |
// | 6^4 % (10^9 + 7) = 1296 |
//
// | 1 |
// | 7 |
// | [7, 5, 4, 7] |
// | 2 |
// | 7 |
// | 1296 |
// | 1296^7 % (10^9 + 7) = 220296870 |
//
// 因此，ans = [1296, 220296870]。
//
// 提示：
//
// - 1 <= nums.length <= 2 * 10^4
//
// - 1 <= nums[i] <= 10^9
//
// - 1 <= p <= 10^9
//
// - 1 <= queries.length <= 2 * 10^4
//
// - 1 <= val_i <= 10^9
//
// - 1 <= k_i <= n + i + 1
//
// 【算法思路】
// 使用支持动态插入与按排名查询的有序容器维护当前所有元素。
// 每次查询先将 val 插入有序容器，再取出第 k 大元素 x（即升序第 size - k 个元素），通过快速幂计算 p = p^x mod (10^9 + 7) 并记录到答案数组。
// 【图示推演】
// 以 nums = [2], p = 4, queries = [[3,1], [1,2]] 为例：
// 初始有序集合: [2], p = 4
// 查询 [3,1]: 插入 3 得 [2, 3] -> 第 1 大 x = 3 -> p = 4^3 % MOD = 64
// 查询 [1,2]: 插入 1 得 [1, 2, 3] -> 第 2 大 x = 2 -> p = 64^2 % MOD = 4096
// 返回 [64, 4096]
// 【复杂度分析】
// 时间复杂度：O((n + m) log(n + m) + m log V)，其中 n 为初始数组长度，m 为查询数，V 为元素值域。
// 空间复杂度：O(n + m)，用于维护有序容器。
//
// 【语言实现说明】
// 本实现使用 GNU PBDS 红黑树（ordered_multiset），以 pair<值, 自增编号> 去重支持重复元素，并用 find_by_order 与手写快速幂完成更新。
// ============================================================================
// clang-format on

#include <ext/pb_ds/assoc_container.hpp>
#include <ext/pb_ds/tree_policy.hpp>
#include <vector>

using namespace std;
using namespace __gnu_pbds;

template <typename T>
using ordered_multiset = tree<pair<T, int>, null_type, less<pair<T, int>>,
    rb_tree_tag, tree_order_statistics_node_update>;

class Solution {
public:
    vector<int> powerUpdate(vector<int>& nums, int p, vector<vector<int>>& queries) {
        vector<int> ans;
        ordered_multiset<int> sl;
        const int mod = 1e9 + 7;

        for (int i = 0; i < nums.size(); i++) {
            sl.insert({nums[i], i});
        }

        int next_id = nums.size();

        // 快速幂计算 base^exp % mod
        auto mod_pow = [&](long long base, long long exp) -> long long {
            long long result = 1;
            base %= mod;
            while (exp > 0) {
                if (exp & 1) result = (result * base) % mod;
                base = (base * base) % mod;
                exp >>= 1;
            }
            return result;
        };

        for (const auto& query : queries) {
            int val = query[0];
            int k = query[1];

            // 附加唯一自增编号以在红黑树中支持重复值
            sl.insert({val, next_id++});

            // 按升序下标 size - k 定位第 k 大元素
            auto it = sl.find_by_order(sl.size() - k);
            int kth_largest = it->first;

            p = mod_pow(p, kth_largest);
            ans.push_back(p);
        }

        return ans;
    }
};
