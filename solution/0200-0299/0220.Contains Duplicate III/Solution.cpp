// clang-format off
// ============================================================================
// 220. 存在重复元素 III - 方法一：滑动窗口 + 有序集合
//
// 【算法思路】
// 需要同时满足下标差 |i - j| <= indexDiff 和值差 |nums[i] - nums[j]| <= valueDiff（其中 i != j）。
// 从左向右扫描数组，用有序集合（红黑树 / 平衡树）维护当前下标窗口 [max(0, i - indexDiff), i - 1] 内的所有元素值。
// 对于新元素 v = nums[i]，在有序集合中查找大于等于 v - valueDiff 的最小元素 x（或分别查前驱与后继）：若 x 存在且 x <= v + valueDiff，立即返回 true；随后插入 v，并在窗口满时删除滑出窗口的 nums[i - indexDiff]。
//
// 【图示推演】
// 例：nums = [1, 2, 3, 1], indexDiff = 3, valueDiff = 0
//   i=0 (v=1): 查 >=1 无 -> 集合 {1}
//   i=1 (v=2): 查 >=2 无 -> 集合 {1, 2}
//   i=2 (v=3): 查 >=3 无 -> 集合 {1, 2, 3}
//   i=3 (v=1): 查 >=1 得 x=1 <= 1+0 -> 命中 (0, 3)，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n log(min(n, indexDiff)))，每次窗口查询、插入、删除均为对数时间。
// 空间复杂度：O(min(n, indexDiff))，有序集合最多保留 indexDiff 个元素。
// ============================================================================
// clang-format on

class Solution {
public:
    bool containsNearbyAlmostDuplicate(vector<int>& nums, int indexDiff, int valueDiff) {
        set<long> s;
        for (int i = 0; i < nums.size(); ++i) {
            // 转为 long 防加减溢出，二分查找 >= nums[i] - valueDiff 的最小元素
            auto it = s.lower_bound((long) nums[i] - valueDiff);
            // 若该下界元素同时 <= nums[i] + valueDiff，说明满足值差条件
            if (it != s.end() && *it <= (long) nums[i] + valueDiff) return true;
            s.insert((long) nums[i]);
            // 滑动窗口大小达到 indexDiff 时移除最早进入的元素
            if (i >= indexDiff) s.erase((long) nums[i - indexDiff]);
        }
        return false;
    }
};