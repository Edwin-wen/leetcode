// clang-format off
// ============================================================================
// 3874. 具有恰好一个峰值的有效子数组 - 方法一：枚举峰值贡献
//
// 【算法思路】
// 首先线性扫描数组，收集所有满足 nums[i] > nums[i - 1] 且 nums[i] > nums[i + 1] 的峰值下标存入列表 peaks。
// 对于第 j 个峰值 p = peaks[j]，要使子数组 [l, r] 恰好包含 p 这一个峰值且距 p 不超过 k：
// 1. 左端点 l 最小为 max(p - k, 0)，若存在前一个峰值 peaks[j - 1]，则 l 至少为 peaks[j - 1] + 1；
// 2. 右端点 r 最大为 min(p + k, n - 1)，若存在后一个峰值 peaks[j + 1]，则 r 至多为 peaks[j + 1] - 1。
// 因此以 p 为唯一峰值的合法子数组数量为 (p - leftMin + 1) * (rightMax - p + 1)，对所有峰值累加即可。
//
// 【图示推演】
// 示例: nums = [4, 3, 5, 1], k = 2
//   唯一峰值: p = 2 (nums[2] = 5)
//   leftMin = max(2 - 2, 0) = 0 -> 左端点可选 {0, 1, 2} 共 3 种
//   rightMax = min(2 + 2, 3) = 3 -> 右端点可选 {2, 3} 共 2 种
//   以 p=2 为唯一峰值的合法子数组数 = 3 * 2 = 6
//
// 【复杂度分析】
// 时间复杂度：O(n)，扫描找峰值与遍历峰值列表均为线性。
// 空间复杂度：O(n)，用于存储所有峰值下标。
// ============================================================================
// clang-format on

class Solution {
    public long validSubarrays(int[] nums, int k) {
        int n = nums.length;
        List<Integer> peaks = new ArrayList<>();

        for (int i = 1; i < n - 1; i++) {
            // 遍历收集所有峰值下标
            if (nums[i] > nums[i - 1] && nums[i] > nums[i + 1]) {
                peaks.add(i);
            }
        }

        long ans = 0;
        for (int j = 0; j < peaks.size(); j++) {
            int p = peaks.get(j);

            int leftMin = Math.max(p - k, 0);
            if (j > 0) {
                // 左边界不能包含前一个峰值
                leftMin = Math.max(leftMin, peaks.get(j - 1) + 1);
            }

            int rightMax = Math.min(p + k, n - 1);
            if (j < peaks.size() - 1) {
                // 右边界不能包含后一个峰值
                rightMax = Math.min(rightMax, peaks.get(j + 1) - 1);
            }

            // 按左右可选端点数乘积累加合法子数组数
            ans += (long) (p - leftMin + 1) * (rightMax - p + 1);
        }

        return ans;
    }
}
