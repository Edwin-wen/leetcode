// clang-format off
// ============================================================================
// 1775. 通过最少操作次数使数组的和相等 - 方法二：贪心 + 计数排序
//
// 【算法思路】
// 由于数组元素均在 [1, 6] 之间，每个元素的最大可贡献变化量只可能是 0..5，无需 O(n log n) 排序。
// 用长度为 6 的计数数组 cnt 统计每种变化量的元素个数，再从最大变化量 5 递减到 1 贪心扣除差值 d。
//
// 【图示推演】
// 以 d = 11, cnt[5] = 3, cnt[4] = 4 为例：
//   i=5: 消耗 1 次 d=6；消耗 2 次 d=1；消耗 3 次 d=-4 <= 0
//   累计操作数 ans = 3，直接返回 3
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，仅需线性遍历两数组统计计数桶并贪心扣减。
// 空间复杂度：O(1)，计数数组长度固定为 6。
// ============================================================================
// clang-format on

class Solution {
public:
    int minOperations(vector<int>& nums1, vector<int>& nums2) {
        int s1 = accumulate(nums1.begin(), nums1.end(), 0);
        int s2 = accumulate(nums2.begin(), nums2.end(), 0);
        if (s1 == s2) return 0;
        if (s1 > s2) return minOperations(nums2, nums1);
        int d = s2 - s1;
        int cnt[6] = {0};
        // 用计数桶 cnt 统计每种变化量 (0..5) 的出现次数
        for (int& v : nums1) ++cnt[6 - v];
        for (int& v : nums2) ++cnt[v - 1];
        int ans = 0;
        // 从最大变化量 5 到 1 依次贪心消减差值 d
        for (int i = 5; i; --i) {
            while (cnt[i] && d > 0) {
                d -= i;
                --cnt[i];
                ++ans;
            }
        }
        // 若差值已消减至 <= 0 返回总次数，否则无解返回 -1
        return d <= 0 ? ans : -1;
    }
};