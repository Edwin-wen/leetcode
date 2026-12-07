// clang-format off
// ============================================================================
// 3422. 将子数组元素变为相等所需的最小操作数 - 方法一：对顶有序集合（滑动窗口中位数）
//
// 【题目描述】
// 给定一个整数数组 nums 和一个整数 k。你可以进行任意次以下操作：
//
// - 给 nums 的任何元素增加或减少 1。
//
// 返回确保 至少 有一个大小为 k 的 nums 中的 子数组 的所有元素都相等的所需的 最小 操作数。
//
// 示例 1：
//
// 输入：nums = [4,-3,2,1,-4,6], k = 3
//
// 输出：5
//
// 解释：
//
// - 使用 4 次操作来给 nums[1] 增加 4。结果数组为 [4, 1, 2, 1, -4, 6]。
//
// - 使用 1 次操作来给 nums[2] 减少 1。结果数组为 [4, 1, 1, 1, -4, 6]。
//
// - 现在数组包含一个大小为 k = 3 的子数组 [1, 1, 1]，所有元素都想等。因此，答案为 5。
//
// 示例 2：
//
// 输入：nums = [-2,-2,3,1,4], k = 2
//
// 输出：0
//
// 解释：
//
// -
//
// 大小为 k = 2 的子数组 [-2, -2] 已经包含了所有相等的元素，所以不需要操作。因此答案为 0。
//
// 提示：
//
// - 2 <= nums.length <= 10^5
//
// - -10^6 <= nums[i] <= 10^6
//
// - 2 <= k <= nums.length
//
// 【算法思路】
// 将长度为 k 的子数组所有元素变为同一个目标值，最小总操作数在目标值为中位数时取到。
// 维护两个有序集合 l（较小半）与 r（较大半）及其元素和 s1、s2，保持 0 <= |r| - |l| <= 1，则 r 的最小元素 x 即为中位数。
// 窗口达到长度 k 时，代价为 (s2 - x * |r|) + (x * |l| - s1)；随后将滑出窗口的元素 nums[i - k + 1] 从对应集合中删除。
//
// 【图示推演】
// 示例: nums = [4, -3, 2, 1, -4, 6], k = 3
//   窗口 [4,-3,2]  -> l={-3}, r={2,4}, 中位数 x=2, 代价=(6-4)+(2-(-3))=7
//   窗口 [-3,2,1]  -> l={-3}, r={1,2}, 中位数 x=1, 代价=(3-2)+(1-(-3))=5
// 最终最小操作数为 5。
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，每个元素进出有序集合及平衡调整均为 O(log k)。
// 空间复杂度：O(k)，两个有序集合共存储 k 个窗口元素。
// ============================================================================
// clang-format on

class Solution {
    public long minOperations(int[] nums, int k) {
        TreeMap<Integer, Integer> l = new TreeMap<>();
        TreeMap<Integer, Integer> r = new TreeMap<>();
        long s1 = 0, s2 = 0;
        int sz1 = 0, sz2 = 0;
        long ans = Long.MAX_VALUE;
        for (int i = 0; i < nums.length; ++i) {
            l.merge(nums[i], 1, Integer::sum);
            s1 += nums[i];
            ++sz1;
            // 将 l 的最大元素转移至 r，保证 l 所有元素不大于 r
            int y = l.lastKey();
            if (l.merge(y, -1, Integer::sum) == 0) {
                l.remove(y);
            }
            s1 -= y;
            --sz1;
            r.merge(y, 1, Integer::sum);
            s2 += y;
            ++sz2;
            if (sz2 - sz1 > 1) {
                // 维持 sz2 - sz1 <= 1，确保 r.firstKey() 即为当前窗口中位数
                y = r.firstKey();
                if (r.merge(y, -1, Integer::sum) == 0) {
                    r.remove(y);
                }
                s2 -= y;
                --sz2;
                l.merge(y, 1, Integer::sum);
                s1 += y;
                ++sz1;
            }
            if (i >= k - 1) {
                // 利用两侧元素和 O(1) 计算到中位数的总距离，并移除滑出窗口的元素
                ans = Math.min(ans, s2 - 1L * r.firstKey() * sz2 + 1L * r.firstKey() * sz1 - s1);
                int j = i - k + 1;
                if (r.containsKey(nums[j])) {
                    if (r.merge(nums[j], -1, Integer::sum) == 0) {
                        r.remove(nums[j]);
                    }
                    s2 -= nums[j];
                    --sz2;
                } else {
                    if (l.merge(nums[j], -1, Integer::sum) == 0) {
                        l.remove(nums[j]);
                    }
                    s1 -= nums[j];
                    --sz1;
                }
            }
        }
        return ans;
    }
}
