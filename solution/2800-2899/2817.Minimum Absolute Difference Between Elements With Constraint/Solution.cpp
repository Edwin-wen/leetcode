// clang-format off
// ============================================================================
// 2817. 限制条件下元素之间的最小绝对差 - 方法一：有序集合
//
// 【算法思路】
// 维护一个有序集合，保存所有与当前下标 i 距离至少为 x 的左侧元素（即下标在 [0, i - x] 内的元素）。
// 从 i = x 开始向右遍历，每步先将 nums[i - x] 插入有序集合。
// 在有序集合中二分查找 nums[i] 的后继（>= nums[i] 的最小值）与前驱（<= nums[i] 的最大值），用两者的差值更新最小绝对差 ans。
//
// 【图示推演】
// nums = [5, 3, 2, 10, 15], x = 1
// i=1(3): 插入 5 -> s={5}, 后继=5 -> ans = min(inf, 5-3) = 2
// i=2(2): 插入 3 -> s={3, 5}, 后继=3 -> ans = min(2, 3-2) = 1
// i=3(10): 插入 2 -> s={2, 3, 5}, 前驱=5 -> ans = min(1, 10-5) = 1
// i=4(15): 插入 10 -> s={2, 3, 5, 10}, 前驱=10 -> ans = 1
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int minAbsoluteDifference(vector<int>& nums, int x) {
        int ans = 1 << 30;
        multiset<int> s;
        for (int i = x; i < nums.size(); ++i) {
            // 将与当前下标相距恰好为 x 的左侧元素加入有序集合
            s.insert(nums[i - x]);
            // 二分查找大于等于 nums[i] 的最小元素（后继）
            auto it = s.lower_bound(nums[i]);
            if (it != s.end()) {
                ans = min(ans, *it - nums[i]);
            }
            if (it != s.begin()) {
                // 若存在前驱元素，计算其与 nums[i] 的差值并更新答案
                --it;
                ans = min(ans, nums[i] - *it);
            }
        }
        return ans;
    }
};