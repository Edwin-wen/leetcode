// clang-format off
// ============================================================================
// 2760. 最长奇偶子数组 - 方法一：枚举
// 【算法思路】
// 1. 枚举每个可能的左端点 l，若 nums[l] 为偶数且不超过 threshold，则尝试向右扩展右端点 r。
// 2. 只要 nums[r] 不超过 threshold 且与前一个元素 nums[r - 1] 奇偶性不同，就继续右移 r。
// 3. 扩展停止后用 r - l 更新最大长度 ans。
// 【图示推演】
// 例: nums = [3, 2, 5, 4], threshold = 5
// l=0: nums[0]=3 为奇数，跳过
// l=1: nums[1]=2 (偶, <=5) -> r 延伸至 5(奇), 4(偶) -> r=4, 长度 = 4 - 1 = 3
// 最终返回 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n^2)；空间复杂度：O(1)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int longestAlternatingSubarray(vector<int>& nums, int threshold) {
        int ans = 0, n = nums.size();
        for (int l = 0; l < n; ++l) {
            // 检查左端点是否为不超过 threshold 的偶数
            if (nums[l] % 2 == 0 && nums[l] <= threshold) {
                int r = l + 1;
                // 向右延伸，要求相邻奇偶性不同且元素不超过 threshold
                while (r < n && nums[r] % 2 != nums[r - 1] % 2 && nums[r] <= threshold) {
                    ++r;
                }
                // 更新最长奇偶子数组长度
                ans = max(ans, r - l);
            }
        }
        return ans;
    }
};