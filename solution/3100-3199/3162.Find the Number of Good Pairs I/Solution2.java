// clang-format off
// ============================================================================
// 3162. 优质数对的总数 I - 方法二：哈希表 + 枚举倍数
//
// 【题目描述】
// 给你两个整数数组 nums1 和 nums2，长度分别为 n 和 m。同时给你一个正整数 k。
//
// 如果 nums1[i] 可以除尽 nums2[j] * k，则称数对 (i, j) 为 优质数对（0 <= i <= n - 1, 0 <= j <= m - 1）。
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
// - 1 <= n, m <= 50
//
// - 1 <= nums1[i], nums2[j] <= 50
//
// - 1 <= k <= 50
//
// 【算法思路】
// 将整除条件 nums1[i] % (nums2[j] * k) == 0 转化为：nums1[i] 必须先被 k 整除，且商 nums1[i] / k 是 nums2[j] 的倍数。
// 用哈希表 cnt1 统计 nums1 中能被 k 整除的商 x / k 的频次，用 cnt2 统计 nums2 中各元素频次。
// 枚举 cnt2 中的每个键 x 及其所有不超过 max(cnt1) 的倍数 y，累加 cnt1[y] 后乘以 cnt2[x] 计入答案。
//
// 【图示推演】
// 以 nums1 = [1, 2, 4, 12], nums2 = [2, 4], k = 3 为例：
//   cnt1（除以 3 的商）= {4: 1}，mx = 4；cnt2 = {2: 1, 4: 1}
//   x = 2: 枚举倍数 y = 2, 4 -> s = cnt1[2] + cnt1[4] = 1 -> ans += 1 * 1
//   x = 4: 枚举倍数 y = 4    -> s = cnt1[4] = 1           -> ans += 1 * 1，总计 2。
//
// 【复杂度分析】
// 时间复杂度：O(n + m + (M / k) log(M / k))，其中 M 为 nums1 最大值，调和级数枚举倍数。
// 空间复杂度：O(n + m)，用于存储两个计数哈希表。
// ============================================================================
// clang-format on

class Solution {
    public int numberOfPairs(int[] nums1, int[] nums2, int k) {
        Map<Integer, Integer> cnt1 = new HashMap<>();
        for (int x : nums1) {
            // 统计 nums1 中能被 k 整除的商的出现次数
            if (x % k == 0) {
                cnt1.merge(x / k, 1, Integer::sum);
            }
        }
        if (cnt1.isEmpty()) {
            return 0;
        }
        Map<Integer, Integer> cnt2 = new HashMap<>();
        for (int x : nums2) {
            cnt2.merge(x, 1, Integer::sum);
        }
        int ans = 0;
        int mx = Collections.max(cnt1.keySet());
        for (var e : cnt2.entrySet()) {
            int x = e.getKey(), v = e.getValue();
            int s = 0;
            // 枚举 x 的倍数 y，累加其在 cnt1 中的频次
            for (int y = x; y <= mx; y += x) {
                s += cnt1.getOrDefault(y, 0);
            }
            // 结合 x 在 nums2 中的频次 v 累加优质数对数
            ans += s * v;
        }
        return ans;
    }
}