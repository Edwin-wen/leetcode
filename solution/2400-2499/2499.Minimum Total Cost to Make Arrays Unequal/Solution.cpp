// clang-format off
// ============================================================================
// 2499. 让数组不相等的最小总代价 - 方法一：贪心 + 众数配对
// 【算法思路】
// 所有满足 nums1[i] == nums2[i] 的位置必须被交换出去，设此类位置共有 same 个，其下标之和先累加到答案 ans，同时用 cnt 统计这些相等位置上各数值的出现频次。
// 若没有任何数值在相等位置中出现超过 same / 2 次，则这些位置可以通过内部两两交换（或三元轮换）全部消化，总代价恰好为已累加的下标之和（若 same 为奇数，可借下标 0 免费中转）。
// 若存在主导值 lead 满足 2 * cnt[lead] > same，则超额的 m = 2 * cnt[lead] - same 个位置无法内部消化，必须从左到右贪心挑选下标最小的外部位置 i（满足 nums1[i] != nums2[i] 且 nums1[i] != lead 且 nums2[i] != lead）与之交换并累加下标 i；若遍历完仍 m > 0 则无解返回 -1。
// 【图示推演】
// 示例: nums1 = [2, 2, 2, 1, 3], nums2 = [1, 2, 2, 3, 3]
// 相等位置: i=1(2), i=2(2), i=4(3) -> same=3, ans=1+2+4=7, cnt={2:2, 3:1}
// 主导值 lead=2: m = 2*2 - 3 = 1 (需向外找 1 个位置)
// 扫描外部位置: i=0 (2!=1, 但 nums1[0]==2 不可用); i=3 (1!=3 且均不为 2) -> ans+=3=10, m=0
// 返回 10。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，三次线性遍历。
// 空间复杂度：O(n)，频次统计数组/哈希表占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minimumTotalCost(vector<int>& nums1, vector<int>& nums2) {
        long long ans = 0;
        int same = 0;
        int n = nums1.size();
        int cnt[n + 1];
        memset(cnt, 0, sizeof cnt);
        for (int i = 0; i < n; ++i) {
            // 所有相等位置必须参与交换，先累加其下标并统计值频次
            if (nums1[i] == nums2[i]) {
                ans += i;
                ++same;
                ++cnt[nums1[i]];
            }
        }
        int m = 0, lead = 0;
        for (int i = 0; i < n + 1; ++i) {
            // 检查是否存在出现次数超过 same 一半的主导值 lead
            int t = cnt[i] * 2 - same;
            if (t > 0) {
                m = t;
                lead = i;
                break;
            }
        }
        for (int i = 0; i < n; ++i) {
            // 从左到右贪心寻找不含 lead 的不等位置消化超额数量 m
            if (m > 0 && nums1[i] != nums2[i] && nums1[i] != lead && nums2[i] != lead) {
                ans += i;
                --m;
            }
        }
        return m > 0 ? -1 : ans;
    }
};