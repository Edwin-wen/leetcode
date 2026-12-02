// clang-format off
// ============================================================================
// 2561. 重排水果 - 方法一：贪心 + 构造
//
// 【算法思路】
// 统计两个果篮中每种水果的频次差 cnt[x] = count1[x] - count2[x]。
// 若存在某种水果的频次差为奇数，则无论如何交换都无法使两篮相等，直接返回 -1；
// 否则每种水果需移出 |cnt[x]| / 2 个参与交换，将所有待交换的水果统一收集到数组 nums 并升序排序。
// 贪心配对时，最小的一半元素应与最大的一半元素配对，直接交换的代价为较小元素 nums[i]；
// 此外还可借助全局最小水果 mi 作为跳板交换两次，代价为 2 * mi，故每对取 min(nums[i], 2 * mi) 累加。
//
// 【图示推演】
// 以 basket1 = [4, 2, 2, 2], basket2 = [1, 4, 1, 2] 为例：
//   频次差 cnt：{4: 0, 2: +2, 1: -2}，全为偶数，全局最小值 mi = 1
//   待交换列表 nums = [1, 2]（各取 |v|/2 = 1 个），排序后长度 m = 2
//   只需处理前 m/2 = 1 个：min(nums[0]=1, 2*mi=2) = 1，返回 1。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为果篮长度，排序待交换数组耗时 O(n log n)。
// 空间复杂度：O(n)，哈希表与待交换数组占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minCost(vector<int>& basket1, vector<int>& basket2) {
        int n = basket1.size();
        unordered_map<int, int> cnt;
        for (int i = 0; i < n; ++i) {
            // 用正负计数抵消两篮共有水果，得到每种水果的净频次差
            cnt[basket1[i]]++;
            cnt[basket2[i]]--;
        }
        int mi = 1 << 30;
        vector<int> nums;
        for (auto& [x, v] : cnt) {
            // 频次差为奇数则无法均分到两篮，直接无解返回 -1
            if (v % 2) {
                return -1;
            }
            for (int i = abs(v) / 2; i; --i) {
                nums.push_back(x);
            }
            mi = min(mi, x);
        }
        ranges::sort(nums);
        int m = nums.size();
        long long ans = 0;
        for (int i = 0; i < m / 2; ++i) {
            // 在直接交换 nums[i] 与借全局最小值 mi 中转 2*mi 之间取较小代价
            ans += min(nums[i], mi * 2);
        }
        return ans;
    }
};