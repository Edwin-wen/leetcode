// clang-format off
// ============================================================================
// 3935. 插入后第 K 大更新的幂 I - 方法二：有序列表
//
// 【算法思路】
// 使用支持按排名查询的有序数据结构（如 Python SortedList 或 C++ pb_ds 红黑树）直接维护当前所有元素。
// 每次查询将 val 插入有序列表，直接按倒数第 k 个位置取出第 k 大元素 x，再用快速幂更新 p = p^x mod (10^9 + 7) 并记录到答案中。
//
// 【图示推演】
// 示例：nums = [2], p = 4, queries = [[3,1], [1,2]]
// 初始：sl = [2]
// 查询 [3,1]：插入 3 -> sl = [2, 3] -> 第 1 大 sl[-1] = 3 -> p = 4^3 = 64
// 查询 [1,2]：插入 1 -> sl = [1, 2, 3] -> 第 2 大 sl[-2] = 2 -> p = 64^2 = 4096
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log(n + m))，每次插入、按秩查询与快速幂均为对数级别。
// 空间复杂度：O(n + m)，有序列表存储所有已插入元素。
// ============================================================================
// clang-format on

#include <ext/pb_ds/assoc_container.hpp>
#include <ext/pb_ds/tree_policy.hpp>
#include <vector>

using namespace std;
using namespace __gnu_pbds;

template <typename T>
// 用 pb_ds 红黑树配合自增编号实现支持重复元素的有序集合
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

            sl.insert({val, next_id++});

            // 通过 find_by_order(size - k) 直接定位第 k 大元素
            auto it = sl.find_by_order(sl.size() - k);
            int kth_largest = it->first;

            // 快速幂更新 p 并记录当前查询结果
            p = mod_pow(p, kth_largest);
            ans.push_back(p);
        }

        return ans;
    }
};
