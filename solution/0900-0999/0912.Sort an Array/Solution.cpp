// clang-format off
// ============================================================================
// 912. 排序数组 - 方法一：快速排序
//
// 【算法思路】
// 1. 分治思想：在区间 [l, r] 中选取基准值 pivot（如中点元素或随机元素），将小于等于 pivot 的元素划分到左侧，大于等于 pivot 的元素划分到右侧。
// 2. 使用 Hoare 双向扫描指针 i、j 相向移动并交换逆序对，划分结束后以 j 为界递归排序 [l, j] 与 [j+1, r]。
// 3. 若采用三路划分（荷兰国旗问题），可将等于 pivot 的元素聚集在中间，避免大量重复元素导致退化。
//
// 【图示推演】
// 以 nums = [5, 2, 3, 1] 为例（中点基准 x = 2）：
//   初始: [5, 2, 3, 1], i 停在 5，j 停在 1 -> 交换得 [1, 2, 3, 5]
//   继续: i 停在 2，j 停在 2 -> 划分完成，j=1
//   递归: [1, 2] 与 [3, 5] 分别有序 -> [1, 2, 3, 5]。
//
// 【复杂度分析】
// - 时间复杂度：平均 O(n log n)，最坏 O(n^2)。
// - 空间复杂度：平均 O(log n)，为递归调用栈深度。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> sortArray(vector<int>& nums) {
        function<void(int, int)> quick_sort = [&](int l, int r) {
            if (l >= r) {
                return;
            }
            int i = l - 1, j = r + 1;
            // 选取区间中点元素作为基准值 x
            int x = nums[(l + r) >> 1];
            while (i < j) {
                // Hoare 双指针双向扫描，寻找左侧 >= x 与右侧 <= x 的元素并交换
                while (nums[++i] < x) {
                }
                while (nums[--j] > x) {
                }
                if (i < j) {
                    swap(nums[i], nums[j]);
                }
            }
            // 递归排序划分后的左右两个子区间
            quick_sort(l, j);
            quick_sort(j + 1, r);
        };
        quick_sort(0, nums.size() - 1);
        return nums;
    }
};