// clang-format off
// ============================================================================
// 3164. 优质数对的总数 II - 方法一：哈希表 + 枚举倍数
//
// 【题目描述】
// 给你两个整数数组 nums1 和 nums2，长度分别为 n 和 m。同时给你一个正整数 k。
//
// 如果 nums1[i] 可以被 nums2[j] * k 整除，则称数对 (i, j) 为 优质数对（0 <= i <= n - 1, 0 <= j <= m - 1）。
//
// 返回 优质数对 的总数。
//
// 示例 1：
//
// 输入：nums1 = [1,3,4], nums2 = [1,3,4], k = 1
//
// 输出：5
//
// 解释：
//
// 5个优质数对分别是 (0, 0), (1, 0), (1, 1), (2, 0), 和 (2, 2)。
//
// 示例 2：
//
// 输入：nums1 = [1,2,4,12], nums2 = [2,4], k = 3
//
// 输出：2
//
// 解释：
//
// 2个优质数对分别是 (3, 0) 和 (3, 1)。
//
// 提示：
//
// - 1 <= n, m <= 10^5
//
// - 1 <= nums1[i], nums2[j] <= 10^6
//
// - 1 <= k <= 10^3
//
// 【算法思路】
// nums1[i] 能被 nums2[j] * k 整除，等价于 nums1[i] 能被 k 整除，且商 nums1[i] / k 是 nums2[j] 的倍数。
// 用哈希表 cnt1 统计 nums1 中所有 k 的倍数除以 k 后的商的出现频次，用 cnt2 统计 nums2 中各元素频次。随后枚举 cnt2 中每个不同的值 x，以步长 x 枚举其在 [x, mx] 内的所有倍数 y，累加 cnt1[y] 并乘以 cnt2[x] 计入答案。
//
// 【图示推演】
// 示例：nums1 = [1, 2, 4, 12], nums2 = [2, 4], k = 3
//   筛选 nums1 中 3 的倍数并除以 3：12/3 = 4 -> cnt1 = {4: 1}, mx = 4
//   统计 nums2 频次：cnt2 = {2: 1, 4: 1}
//   枚举 cnt2 及其倍数：
//     x = 2 (v=1): 倍数 y = 2, 4 -> s = cnt1[2] + cnt1[4] = 1 -> ans += 1*1 = 1
//     x = 4 (v=1): 倍数 y = 4    -> s = cnt1[4] = 1           -> ans += 1*1 = 2
//   返回总优质数对数 = 2
//
// 【复杂度分析】
// 时间复杂度：O(n + m + (M / k) * log(M / k))，由调和级数性质，枚举不同 x 的倍数总步数不超过 O((M/k) log(M/k))，M 为 nums1 最大值。
// 空间复杂度：O(n + m)，哈希表 cnt1 与 cnt2 的存储开销。
// ============================================================================
// clang-format on

class Solution {
public:
    long long numberOfPairs(vector<int>& nums1, vector<int>& nums2, int k) {
        unordered_map<int, int> cnt1;
        for (int x : nums1) {
            // 仅保留 nums1 中能被 k 整除的元素，并记录其商的频次
            if (x % k == 0) {
                cnt1[x / k]++;
            }
        }
        if (cnt1.empty()) {
            return 0;
        }
        unordered_map<int, int> cnt2;
        for (int x : nums2) {
            ++cnt2[x];
        }
        int mx = 0;
        for (auto& [x, _] : cnt1) {
            mx = max(mx, x);
        }
        long long ans = 0;
        for (auto& [x, v] : cnt2) {
            long long s = 0;
            // 枚举 x 的所有倍数 y <= mx，统计 cnt1 中对应商的出现次数
            for (int y = x; y <= mx; y += x) {
                s += cnt1[y];
            // 将匹配的商总数乘以 x 在 nums2 中的出现频次 v 累加到答案
            }
            ans += s * v;
        }
        return ans;
    }
};