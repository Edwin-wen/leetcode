// ============================================================================
// 3347. 执行操作后元素的最高频率 II - 方法一：离散化差分
// 【题目描述】
// 给你一个整数数组 nums 和两个整数 k 和 numOperations 。
//
// 你必须对 nums 执行 操作 numOperations 次。每次操作中，你可以：
//
// - 选择一个下标 i ，它在之前的操作中 没有 被选择过。
//
// - 将 nums[i] 增加范围 [-k, k] 中的一个整数。
//
// 在执行完所有操作以后，请你返回 nums 中出现 频率最高 元素的出现次数。
//
// 一个元素 x 的 频率 指的是它在数组中出现的次数。
//
// 示例 1：
//
// 输入：nums = [1,4,5], k = 1, numOperations = 2
//
// 输出：2
//
// 解释：
//
// 通过以下操作得到最高频率 2 ：
//
// - 将 nums[1] 增加 0 ，nums 变为 [1, 4, 5] 。
//
// - 将 nums[2] 增加 -1 ，nums 变为 [1, 4, 4] 。
//
// 示例 2：
//
// 输入：nums = [5,11,20,20], k = 5, numOperations = 1
//
// 输出：2
//
// 解释：
//
// 通过以下操作得到最高频率 2 ：
//
// - 将 nums[1] 增加 0 。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// - 0 <= k <= 10^9
//
// - 0 <= numOperations <= nums.length
//
// 【算法思路】
// 与 I 题意相同，但值域扩大到 10^9，无法开定长差分数组，需使用有序映射（或对键排序）进行离散差分。
// 每个元素 x 可覆盖区间 [x - k, x + k]：在差分表 d 中对 x - k 加 1、x + k + 1 减 1，并在 x 处保底插入 0，保证所有原数组元素均作为候选目标被检查。
// 按坐标升序累计差分前缀和 s，对每个关键点 x 计算 min(s, cnt[x] + numOperations) 并取最大值。
// 【图示推演】
// 示例：nums = [5, 11, 20, 20], k = 5, numOperations = 1
// 区间：[0,10], [6,16], [15,25], [15,25]
// 扫描到 x=20 时：覆盖数 s = 2，cnt[20] = 2 -> min(2, 2 + 1) = 2
// 扫描到 x=15 时：覆盖数 s = 3，cnt[15] = 0 -> min(3, 0 + 1) = 1 -> 最大频率 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，离散差分点至多 3n 个，排序或平衡树操作 O(n log n)。
// 空间复杂度：O(n)，存储频次表 cnt 与差分表 d。
// ============================================================================

public class Solution {
    public int MaxFrequency(int[] nums, int k, int numOperations) {
        var cnt = new Dictionary<int, int>();
        var d = new SortedDictionary<int, int>();

        foreach (var x in nums) {
            if (!cnt.ContainsKey(x)) {
                cnt[x] = 0;
            }
            cnt[x]++;

            if (!d.ContainsKey(x)) {
                // 确保原数组值 x 出现在有序差分字典中
                d[x] = 0;
            }
            if (!d.ContainsKey(x - k)) {
                d[x - k] = 0;
            }
            if (!d.ContainsKey(x + k + 1)) {
                d[x + k + 1] = 0;
            }

            // 差分标记可变换区间 [x - k, x + k] 的起止点
            d[x - k] += 1;
            d[x + k + 1] -= 1;
        }

        int ans = 0, s = 0;
        foreach (var kvp in d) {
            int x = kvp.Key, t = kvp.Value;
            s += t;
            // 覆盖数 s 受限于原频次 cnt[x] 加上最大操作数
            int cur = Math.Min(s, (cnt.ContainsKey(x) ? cnt[x] : 0) + numOperations);
            ans = Math.Max(ans, cur);
        }

        return ans;
    }
}
