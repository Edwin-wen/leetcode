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

function numberOfPairs(nums1: number[], nums2: number[], k: number): number {
    const cnt1: Map<number, number> = new Map();
    for (const x of nums1) {
        // 过滤出能被 k 整除的元素并统计商的频次
        if (x % k === 0) {
            cnt1.set((x / k) | 0, (cnt1.get((x / k) | 0) || 0) + 1);
        }
    }
    if (cnt1.size === 0) {
        return 0;
    }
    const cnt2: Map<number, number> = new Map();
    for (const x of nums2) {
        cnt2.set(x, (cnt2.get(x) || 0) + 1);
    }
    const mx = Math.max(...cnt1.keys());
    let ans = 0;
    for (const [x, v] of cnt2) {
        let s = 0;
        // 按步长 x 枚举倍数 y 统计匹配的商个数
        for (let y = x; y <= mx; y += x) {
            s += cnt1.get(y) || 0;
        }
        // 乘以元素 x 的出现次数 v 累加到答案
        ans += s * v;
    }
    return ans;
}
