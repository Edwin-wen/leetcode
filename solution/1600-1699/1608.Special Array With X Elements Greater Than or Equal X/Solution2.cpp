// clang-format off
// ============================================================================
// 1608. 特殊数组的特征值 - 方法二：排序 + 二分查找
// 【算法思路】
// 先将 nums 按升序排序，使得大于等于 x 的元素全部集中在数组右侧。
// 枚举候选特征值 x ∈ [1, n]，通过二分查找定位第一个 >= x 的元素下标 idx，则大于等于 x 的元素个数为 cnt = n - idx；若 cnt == x 则返回 x，否则返回 -1。
// 【图示推演】
// 以 nums = [0, 4, 3, 0, 4] 为例，排序后得 [0, 0, 3, 4, 4]（n = 5）：
// x = 1 -> lower_bound = 2 -> cnt = 5 - 2 = 3 != 1
// x = 2 -> lower_bound = 2 -> cnt = 5 - 2 = 3 != 2
// x = 3 -> lower_bound = 2 -> cnt = 5 - 2 = 3 == 3 -> 返回 3
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，枚举 x 与二分查找总计 O(n log n)。
// 空间复杂度：O(log n)，排序所需的递归栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int specialArray(vector<int>& nums) {
        int n = nums.size();
        // 升序排序，便于通过二分快速定位 >= x 的起始位置
        sort(nums.begin(), nums.end());
        for (int x = 1; x <= n; ++x) {
            // 二分查找首个 >= x 的位置，计算 >= x 的元素总数
            int cnt = n - (lower_bound(nums.begin(), nums.end(), x) - nums.begin());
            // 满足 cnt == x 时返回特征值
            if (cnt == x) return x;
        }
        return -1;
    }
};