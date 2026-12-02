// clang-format off
// ============================================================================
// 2448. 使数组相等的最小开销 - 方法二：排序 + 中位数
//
// 【算法思路】
// 将每个元素的单位开销 cost[i] 视作 nums[i] 出现的次数，问题转化为将所有数变为同一值使总绝对距离最小，由货仓选址结论可知最优目标值必为加权中位数。
// 按 nums[i] 升序排列后，累加权重直到前缀权重超过总权重的一半，对应的 nums[i] 即为加权中位数 x；最后遍历计算所有元素变为 x 的总开销即可。
//
// 【图示推演】
// 示例：排序后 [(1,2), (2,14), (3,3), (5,1)], 总权重 = 20, 一半 mid = 10
// 累加权重: (1,2) -> s=2 <= 10; (2,14) -> s=16 > 10 => 加权中位数 x = 2
// 计算总开销: |1-2|*2 + |2-2|*14 + |3-2|*3 + |5-2|*1 = 2 + 0 + 3 + 3 = 8
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，瓶颈在于排序，找中位数与算总开销均为 O(n)。
// - 空间复杂度：O(n)，用于存储排序后的 (nums[i], cost[i]) 数对。
// ============================================================================
// clang-format on

using ll = long long;

class Solution {
public:
    long long minCost(vector<int>& nums, vector<int>& cost) {
        int n = nums.size();
        vector<pair<int, int>> arr(n);
        for (int i = 0; i < n; ++i) arr[i] = {nums[i], cost[i]};
        sort(arr.begin(), arr.end());
        // 计算总权重的一半，用于定位加权中位数
        ll mid = accumulate(cost.begin(), cost.end(), 0ll) / 2;
        ll s = 0, ans = 0;
        for (auto [x, c] : arr) {
            s += c;
            // 首个使前缀权重超过 mid 的元素 x 即为加权中位数
            if (s > mid) {
                for (auto [v, d] : arr) {
                    // 累加所有元素变为中位数 x 所需的总开销
                    ans += 1ll * abs(v - x) * d;
                }
                break;
            }
        }
        return ans;
    }
};