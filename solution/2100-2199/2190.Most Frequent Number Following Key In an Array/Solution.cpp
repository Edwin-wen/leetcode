// clang-format off
// ============================================================================
// 2190. 数组中紧跟 key 之后出现最频繁的数字 - 方法一：遍历计数
// 【算法思路】
// 题目要求统计紧跟在 key 之后出现的整数 target 的频次，并返回频次最高的 target。
// 一次遍历数组中的相邻元素对 (nums[i], nums[i+1])：当 nums[i] == key 时，将 nums[i+1] 的计数加 1，同时维护最大频次 mx 及其对应的答案 ans。
// 【图示推演】
// 以 nums = [1, 100, 200, 1, 100], key = 1 为例：
// i=0: nums[0]==1 -> cnt[100]=1 > mx(0) -> mx=1, ans=100
// i=1: nums[1]=100 != 1 -> 跳过
// i=2: nums[2]=200 != 1 -> 跳过
// i=3: nums[3]==1 -> cnt[100]=2 > mx(1) -> mx=2, ans=100
// 返回 ans = 100
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，只需一次遍历。
// 空间复杂度：O(M)，其中 M 为数组元素值域上限（本题 M <= 1000）。
// ============================================================================
// clang-format on

class Solution {
public:
    int mostFrequent(vector<int>& nums, int key) {
        // 值域不超过 1000，直接用定长数组统计频次
        int cnt[1001]{};
        int ans = 0, mx = 0;
        for (int i = 0; i < nums.size() - 1; ++i) {
            // 找到紧跟在 key 后方的元素 nums[i + 1]
            if (nums[i] == key) {
                // 递增计数并同步更新最大频次 mx 与答案 ans
                if (mx < ++cnt[nums[i + 1]]) {
                    mx = cnt[nums[i + 1]];
                    ans = nums[i + 1];
                }
            }
        }
        return ans;
    }
};