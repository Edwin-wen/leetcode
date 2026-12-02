// clang-format off
// ============================================================================
// 1054. 距离相等的条形码 - 方法一：频次统计 + 奇偶错位填充
//
// 【算法思路】
// 先统计每个条形码的出现次数，再按「出现次数降序、数值升序」对原数组排序，使得相同元素彼此相邻且高频元素排在最前面。
// 题目保证有解（最高频次不超过 ceil(n / 2)），因此依次将排序后的前半段填入偶数下标 0, 2, 4, ...，后半段填入奇数下标 1, 3, 5, ...，必然不会出现相邻重复。
//
// 【图示推演】
// barcodes = [1, 1, 1, 1, 2, 2, 3, 3], cnt[1]=4, cnt[2]=2, cnt[3]=2
// 按 (-cnt[x], x) 排序后: [1, 1, 1, 1, 2, 2, 3, 3]
// 先填偶数位 (0,2,4,6): ans = [1, _, 1, _, 1, _, 1, _]
// 再填奇数位 (1,3,5,7): ans = [1, 2, 1, 2, 1, 3, 1, 3]  -> 相邻均不相等
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序开销为主；空间复杂度：O(n + M) 或 O(n)（若用哈希表），其中 M 为条形码最大值。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> rearrangeBarcodes(vector<int>& barcodes) {
        int mx = *max_element(barcodes.begin(), barcodes.end());
        // 使用长度为 mx + 1 的计数数组统计各条形码频次
        int cnt[mx + 1];
        memset(cnt, 0, sizeof(cnt));
        for (int x : barcodes) {
            ++cnt[x];
        }
        // 按频次降序、同频次按数值升序排列，保证相同元素相邻
        sort(barcodes.begin(), barcodes.end(), [&](int a, int b) {
            return cnt[a] > cnt[b] || (cnt[a] == cnt[b] && a < b);
        });
        int n = barcodes.size();
        vector<int> ans(n);
        // k=0 填满偶数下标，k=1 填满奇数下标实现错位隔开
        for (int k = 0, j = 0; k < 2; ++k) {
            for (int i = k; i < n; i += 2) {
                ans[i] = barcodes[j++];
            }
        }
        return ans;
    }
};