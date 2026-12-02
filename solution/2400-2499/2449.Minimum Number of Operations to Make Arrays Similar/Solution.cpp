// clang-format off
// ============================================================================
// 2449. 使数组相似的最少操作次数 - 方法一：奇偶分类 + 排序
//
// 【算法思路】
// 每次操作对一个元素 +2、另一个元素 -2，不会改变任何元素的奇偶性，因此 nums 中的奇数只能变成 target 中的奇数，偶数只能变成 target 中的偶数。
// 将 nums 和 target 分别按奇偶分成两组并各自升序排序，贪心地将同奇偶组内第 i 小的元素一一配对，可使总差值绝对值之和最小。
// 由于每次操作使一个数 +2 且另一个数 -2，总共减少差值绝对值之和 4，故最终操作次数为 sum(|a_i - b_i|) / 4。
//
// 【图示推演】
// 示例：nums = [8, 12, 6], target = [2, 14, 10] (全为偶数)
// 排序配对: nums = [6, 8, 12], target = [2, 10, 14]
// 绝对差之和: |6-2| + |8-10| + |12-14| = 4 + 2 + 2 = 8
// 最少操作次数 = 8 / 4 = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，主要消耗在排序，其中 n 为数组长度。
// - 空间复杂度：O(n)（原地按奇偶关键字排序的实现为 O(log n) 栈空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    long long makeSimilar(vector<int>& nums, vector<int>& target) {
        // 先对两数组升序排序，保证后续按奇偶拆分后仍有序
        sort(nums.begin(), nums.end());
        sort(target.begin(), target.end());
        vector<int> a1;
        vector<int> a2;
        vector<int> b1;
        vector<int> b2;
        for (int v : nums) {
            // 由于 ±2 不改变奇偶性，将 nums 与 target 分别按奇偶分组
            if (v & 1)
                a1.emplace_back(v);
            else
                a2.emplace_back(v);
        }
        for (int v : target) {
            if (v & 1)
                b1.emplace_back(v);
            else
                b2.emplace_back(v);
        }
        long long ans = 0;
        for (int i = 0; i < a1.size(); ++i) ans += abs(a1[i] - b1[i]);
        for (int i = 0; i < a2.size(); ++i) ans += abs(a2[i] - b2[i]);
        // 每次操作同时减少总绝对差 4，故除以 4 得最少操作次数
        return ans / 4;
    }
};