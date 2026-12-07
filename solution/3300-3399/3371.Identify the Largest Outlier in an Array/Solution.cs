// ============================================================================
// 3371. 识别数组中的最大异常值 - 方法一：哈希表 + 枚举
// 【算法思路】
// 设数组总和为 s。若元素 x 为异常值，则剩余 n-1 个元素由 n-2 个特殊数字及其和 y 组成，因此必有 s - x = 2y，即 t = s - x 必须为偶数，且 y = t / 2 必须存在于数组中。
// 用哈希表 cnt 统计各元素频次并枚举每个不同的值 x：当 t 为偶数且 y 在 cnt 中时，若 x != y 或 cnt[x] > 1（确保异常值与和占用不同下标），则 x 是合法异常值，取最大值即可。
// 【图示推演】
// 示例: nums = [2, 3, 5, 10], 总和 s = 20, cnt = {2:1, 3:1, 5:1, 10:1}
// x = 2  -> t = 18, y = 9 (不在 cnt 中，跳过)
// x = 5  -> t = 15 (奇数，跳过)
// x = 10 -> t = 10, y = 5 (在 cnt 中且 10 != 5) -> 合法，更新 ans = 10
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度。空间复杂度：O(n)。
// ============================================================================

public class Solution {
    public int GetLargestOutlier(int[] nums) {
        int s = 0;
        var cnt = new Dictionary<int, int>();
        foreach (int x in nums) {
            s += x;
            if (!cnt.ContainsKey(x)) cnt[x] = 0;
            cnt[x]++;
        }

        int ans = int.MinValue;
        // 枚举哈希表中每个不同元素 x 作为候选异常值
        foreach (var kv in cnt) {
            int x = kv.Key, v = kv.Value;
            int t = s - x;
            // 剩余元素和 t 必须为偶数才能拆成两份相等的特殊数字和
            if (t % 2 != 0) continue;
            int y = t / 2;
            if (cnt.ContainsKey(y)) {
                // 确保候选异常值与和 y 对应不同下标（值不同或频次大于 1）
                if (x != y || v > 1) {
                    ans = Math.Max(ans, x);
                }
            }
        }
        return ans;
    }
}
