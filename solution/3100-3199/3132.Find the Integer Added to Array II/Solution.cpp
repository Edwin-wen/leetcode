// clang-format off
// ============================================================================
// 3132. 找出与数组相加的整数 II - 方法一：排序 + 枚举 + 双指针
//
// 【算法思路】
// 先将 nums1 和 nums2 从小到大排序。由于仅从 nums1 中删除 2 个元素，剩余元素的最小值必定是 nums1[0]、nums1[1] 或 nums1[2] 之一。
// 因此候选差值 x 只可能是 nums2[0] - nums1[i] (i = 0, 1, 2)。对每个候选 x 用双指针线性扫描两数组，统计 nums1 中无法匹配而被跳过的元素个数 cnt；若 cnt <= 2 则该 x 合法，取所有合法 x 的最小值。
//
// 【图示推演】
// 示例：nums1 = [4,20,16,12,8], nums2 = [14,18,10]
//   排序后：nums1 = [4, 8, 12, 16, 20], nums2 = [10, 14, 18]
//   枚举 nums1 前 3 项：
//     i=0: x = 10 - 4  =  6 -> 匹配 [4->10, 8->14, 12->18]，跳过 0 个 (末尾剩 2 个) -> 合法
//     i=1: x = 10 - 8  =  2 -> 跳过 4，匹配 [8,12,16] -> 合法
//     i=2: x = 10 - 12 = -2 -> 跳过 4,8，匹配 [12,16,20] -> 合法
//   合法最小值 ans = min(6, 2, -2) = -2
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，枚举 3 个候选并双指针验证耗时 O(n)。
// 空间复杂度：O(log n)，排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumAddedInteger(vector<int>& nums1, vector<int>& nums2) {
        // 对两数组升序排序，便于双指针有序匹配
        sort(nums1.begin(), nums1.end());
        sort(nums2.begin(), nums2.end());
        int ans = 1 << 30;
        auto f = [&](int x) {
            int i = 0, j = 0, cnt = 0;
            while (i < nums1.size() && j < nums2.size()) {
                // 若当前差值不等于 x，则视为删除 nums1[i] 并计数
                if (nums2[j] - nums1[i] != x) {
                    ++cnt;
                } else {
                    ++j;
                }
                ++i;
            }
            return cnt <= 2;
        };
        // 保留的最小元素必在 nums1 前 3 项中，逐一枚举候选 x
        for (int i = 0; i < 3; ++i) {
            int x = nums2[0] - nums1[i];
            if (f(x)) {
                ans = min(ans, x);
            }
        }
        return ans;
    }
};