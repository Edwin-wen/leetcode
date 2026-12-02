// clang-format off
// ============================================================================
// 992. K 个不同整数的子数组 - 方法一：双指针
// 【算法思路】
// 直接用滑动窗口维护「恰好 k 种不同整数」不具备单调性，但「至多 k 种不同整数」具有单调性。
// 定义辅助函数 f(k) 返回数组 pos，其中 pos[i] 表示以 i 为右端点、且不同整数个数不超过 k 的最长子数组的左端点。则以 i 结尾且恰好含 k 种整数的合法左端点区间为 [pos_k[i], pos_{k-1}[i])，累加所有 right[i] - left[i] 即为答案。
// 【图示推演】
// 示例：nums = [1, 2, 1, 2, 3], k = 2
//   f(2)（至多 2 种的最左端）：left  = [0, 0, 0, 0, 3]
//   f(1)（至多 1 种的最左端）：right = [0, 1, 2, 3, 4]
//   各右端点贡献 right[i]-left[i]：[0, 1, 2, 3, 1]，总和 = 7
// 【复杂度分析】
// 时间复杂度：O(n)，两次滑动窗口各线性扫描一次数组。空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int subarraysWithKDistinct(vector<int>& nums, int k) {
        vector<int> left = f(nums, k);
        vector<int> right = f(nums, k - 1);
        int ans = 0;
        for (int i = 0; i < nums.size(); ++i) {
            // 累加每个右端点 i 对应的恰好含 k 种整数的子数组个数
            ans += right[i] - left[i];
        }
        return ans;
    }

    vector<int> f(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> pos(n);
        int cnt[n + 1];
        memset(cnt, 0, sizeof(cnt));
        int s = 0;
        for (int i = 0, j = 0; i < n; ++i) {
            // 新元素进入窗口，若频次从 0 变为 1 则种类数加 1
            if (++cnt[nums[i]] == 1) {
                ++s;
            }
            // 种类数超过 k 时收缩左边界，直到重新满足至多 k 种
            for (; s > k; ++j) {
                if (--cnt[nums[j]] == 0) {
                    --s;
                }
            }
            pos[i] = j;
        }
        return pos;
    }
};