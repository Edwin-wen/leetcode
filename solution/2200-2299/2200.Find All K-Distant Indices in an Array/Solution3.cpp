// clang-format off
// ============================================================================
// 2200. 找出数组中的所有 K 近邻下标 - 方法三：双指针
// 【算法思路】
// 随着下标 i 从左到右单调递增，满足 j >= i - k 且 nums[j] == key 的最小下标 j 也只会单调右移。
// 维护指针 j：每当 j < i - k（超出左边界）或 nums[j] != key 时，将 j 右移；停止后若 j < n 且 j <= i + k，说明 j 落在 [i - k, i + k] 内，将 i 加入答案。
// 【图示推演】
// 以 nums = [3, 4, 9, 1, 3, 9, 5], key = 9, k = 1 为例：
// i=0: j 移至 2(nums[2]==9)，2 > 0+1 -> 不加入
// i=1,2,3: j=2 满足 j >= i-1 且 j <= i+1 -> 加入 1, 2, 3
// i=4: j=2 < 4-1=3，j 右移至 5(nums[5]==9)，5 <= 4+1 -> 加入 4
// i=5,6: j=5 均在 [i-1, i+1] 内 -> 加入 5, 6
// 【复杂度分析】
// 时间复杂度：O(n)，双指针 i、j 均最多遍历数组一次。
// 空间复杂度：O(1)（不计返回结果数组空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> findKDistantIndices(vector<int>& nums, int key, int k) {
        int n = nums.size();
        vector<int> ans;
        for (int i = 0, j = 0; i < n; ++i) {
            // 单调右移指针 j，直到 j >= i - k 且 nums[j] == key
            while (j < i - k || (j < n && nums[j] != key)) {
                ++j;
            }
            // 若 j 未越界且不超过右边界 i + k，则 i 为 K 近邻下标
            if (j < n && j <= i + k) {
                // 将合法下标 i 加入答案
                ans.push_back(i);
            }
        }
        return ans;
    }
};