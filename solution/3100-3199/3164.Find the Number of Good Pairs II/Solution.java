// clang-format off
// ============================================================================
// 3164. 优质数对的总数 II - 方法一：哈希表 + 枚举倍数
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
    public long numberOfPairs(int[] nums1, int[] nums2, int k) {
        Map<Integer, Integer> cnt1 = new HashMap<>();
        for (int x : nums1) {
            // 统计 nums1 中 k 的倍数除以 k 后的商的频次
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
        long ans = 0;
        int mx = Collections.max(cnt1.keySet());
        for (var e : cnt2.entrySet()) {
            int x = e.getKey(), v = e.getValue();
            int s = 0;
            // 枚举 x 在 [x, mx] 内的所有倍数 y 并累加频次
            for (int y = x; y <= mx; y += x) {
                s += cnt1.getOrDefault(y, 0);
            }
            // 使用 long 防止 s * v 乘法溢出
            ans += 1L * s * v;
        }
        return ans;
    }
}