// clang-format off
// ============================================================================
// 215. 数组中的第K个最大元素 - 方法一：快速选择（Hoare 划分）
//
// 【算法思路】
// 数组中第 k 个最大元素等价于升序排列后的第 n - k 个元素（0-based 下标）。
// 采用快速选择算法：每次选取区间中点元素 x 作为枢轴，用 Hoare 双指针将区间划分为「左半部分 <= x」和「右半部分 >= x」两段（边界在 j）。
// 若目标下标 k <= j，则仅递归左侧区间 [l, j]；否则递归右侧区间 [j + 1, r]，直到区间收缩为单元素。
//
// 【图示推演】
// 例：nums = [3, 2, 1, 5, 6, 4], k = 2 -> 目标升序下标 target = 6 - 2 = 4
//   初始 [0..5]: 枢轴 x = nums[2] = 1 -> 划分得 [1 | 2, 3, 5, 6, 4], j = 0 < 4 -> 搜右侧 [1..5]
//   区间 [1..5]: 枢轴 x = nums[3] = 5 -> 划分得 [2, 3, 4 | 6, 5], j = 3 < 4 -> 搜右侧 [4..5]
//   区间 [4..5]: 枢轴 x = 6 -> 划分得 [5 | 6], j = 4 == target -> 搜左侧 [4..4] 返回 5
//
// 【复杂度分析】
// 时间复杂度：期望 O(n)，每次划分平均排除约一半元素；最坏 O(n^2)。
// 空间复杂度：O(log n)，期望递归调用栈深度。
// ============================================================================
// clang-format on

class Solution {
public:
    int findKthLargest(vector<int>& nums, int k) {
        int n = nums.size();
        // 第 k 大等价于升序后的第 n - k 小（0-based 索引）
        k = n - k;
        auto quickSort = [&](auto&& quickSort, int l, int r) -> int {
            if (l == r) {
                return nums[l];
            }
            int i = l - 1, j = r + 1;
            // 取区间中点作枢轴，用 Hoare 划分保证左侧不大于 x、右侧不小于 x
            int x = nums[(l + r) >> 1];
            while (i < j) {
                while (nums[++i] < x) {
                }
                while (nums[--j] > x) {
                }
                if (i < j) {
                    swap(nums[i], nums[j]);
                }
            }
            // j 左侧元素均在下标 0..j 之间，据此决定只递归半边区间
            if (j < k) {
                return quickSort(quickSort, j + 1, r);
            }
            return quickSort(quickSort, l, j);
        };
        return quickSort(quickSort, 0, n - 1);
    }
};
