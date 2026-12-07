// clang-format off
// ============================================================================
// 3048. 标记所有下标的最早秒数 I - 方法一：二分查找
//
// 【题目描述】
// 给你两个下标从 1 开始的整数数组 nums 和 changeIndices ，数组的长度分别为 n 和 m 。
//
// 一开始，nums 中所有下标都是未标记的，你的任务是标记 nums 中 所有 下标。
//
// 从第 1 秒到第 m 秒（包括 第 m 秒），对于每一秒 s ，你可以执行以下操作 之一 ：
//
// - 选择范围 [1, n] 中的一个下标 i ，并且将 nums[i] 减少 1 。
//
// - 如果 nums[changeIndices[s]] 等于 0 ，标记 下标 changeIndices[s] 。
//
// - 什么也不做。
//
// 请你返回范围 [1, m] 中的一个整数，表示最优操作下，标记 nums 中 所有 下标的 最早秒数 ，如果无法标记所有下标，返回 -1 。
//
// 示例 1：
//
// 输入：nums = [2,2,0], changeIndices = [2,2,2,2,3,2,2,1]
// 输出：8
// 解释：这个例子中，我们总共有 8 秒。按照以下操作标记所有下标：
// 第 1 秒：选择下标 1 ，将 nums[1] 减少 1 。nums 变为 [1,2,0] 。
// 第 2 秒：选择下标 1 ，将 nums[1] 减少 1 。nums 变为 [0,2,0] 。
// 第 3 秒：选择下标 2 ，将 nums[2] 减少 1 。nums 变为 [0,1,0] 。
// 第 4 秒：选择下标 2 ，将 nums[2] 减少 1 。nums 变为 [0,0,0] 。
// 第 5 秒，标记 changeIndices[5] ，也就是标记下标 3 ，因为 nums[3] 等于 0 。
// 第 6 秒，标记 changeIndices[6] ，也就是标记下标 2 ，因为 nums[2] 等于 0 。
// 第 7 秒，什么也不做。
// 第 8 秒，标记 changeIndices[8] ，也就是标记下标 1 ，因为 nums[1] 等于 0 。
// 现在所有下标已被标记。
// 最早可以在第 8 秒标记所有下标。
// 所以答案是 8 。
//
// 示例 2：
//
// 输入：nums = [1,3], changeIndices = [1,1,1,2,1,1,1]
// 输出：6
// 解释：这个例子中，我们总共有 7 秒。按照以下操作标记所有下标：
// 第 1 秒：选择下标 2 ，将 nums[2] 减少 1 。nums 变为 [1,2] 。
// 第 2 秒：选择下标 2 ，将 nums[2] 减少 1 。nums 变为 [1,1] 。
// 第 3 秒：选择下标 2 ，将 nums[2] 减少 1 。nums 变为 [1,0] 。
// 第 4 秒：标记 changeIndices[4] ，也就是标记下标 2 ，因为 nums[2] 等于 0 。
// 第 5 秒：选择下标 1 ，将 nums[1] 减少 1 。nums 变为 [0,0] 。
// 第 6 秒：标记 changeIndices[6] ，也就是标记下标 1 ，因为 nums[1] 等于 0 。
// 现在所有下标已被标记。
// 最早可以在第 6 秒标记所有下标。
// 所以答案是 6 。
//
// 示例 3：
//
// Input: nums = [0,1], changeIndices = [2,2,2]
// Output: -1
// Explanation: 这个例子中，无法标记所有下标，因为下标 1 不在 changeIndices 中。
// 所以答案是 -1 。
//
// 提示：
//
// - 1 <= n == nums.length <= 2000
//
// - 0 <= nums[i] <= 10^9
//
// - 1 <= m == changeIndices.length <= 2000
//
// - 1 <= changeIndices[i] <= n
//
// 【算法思路】
// 若能在前 t 秒内标记所有下标，则在更长时间内也一定能完成，因此答案具有单调性，可二分查找最早秒数 t。
// 判定函数 check(t)：统计前 t 秒内每个下标最后一次出现的位置 last[i]。
// 贪心策略是每个下标都在其最后一次出现时才执行标记，把其余秒数全部积攒为可用的减一操作额度 decrement。
// 顺序扫描前 t 秒：若当前秒是下标 i 的最后出现位置，则需消耗 nums[i-1] 次减一额度并标记（额度不足则失败）；
// 否则将 decrement 加一。最终检查已标记下标数 marked 是否等于 n。
//
// 【图示推演】
// 以 nums = [2, 2, 0], changeIndices = [2, 2, 2, 2, 3, 2, 2, 1], t = 8 为例：
//   last[1]=7, last[2]=6, last[3]=4（0-indexed）
//   s=0..3: 非最后出现 -> decrement 累增至 4
//   s=4 (i=3, last): 消耗 nums[2]=0 -> decrement=4, marked=1
//   s=5: 非最后出现 -> decrement=5
//   s=6 (i=2, last): 消耗 nums[1]=2 -> decrement=3, marked=2
//   s=7 (i=1, last): 消耗 nums[0]=2 -> decrement=1, marked=3 == n -> 可行！
//
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为 changeIndices 长度，二分 O(log m) 次，每次校验 O(m)。
// 空间复杂度：O(n)，用于记录每个下标的最后出现时刻 last。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private int[] changeIndices;

    public int earliestSecondToMarkIndices(int[] nums, int[] changeIndices) {
        this.nums = nums;
        this.changeIndices = changeIndices;
        int m = changeIndices.length;
        int l = 1, r = m + 1;
        // 二分查找满足 check(mid) 的最小秒数
        while (l < r) {
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l > m ? -1 : l;
    }

    private boolean check(int t) {
        int[] last = new int[nums.length + 1];
        for (int s = 0; s < t; ++s) {
            // 记录前 t 秒内每个下标最后一次出现的时刻
            last[changeIndices[s]] = s;
        }
        int decrement = 0;
        int marked = 0;
        for (int s = 0; s < t; ++s) {
            int i = changeIndices[s];
            // 到达下标 i 的最后出现时刻时，必须用已积攒的减一额度将其清零并标记
            if (last[i] == s) {
                if (decrement < nums[i - 1]) {
                    return false;
                }
                decrement -= nums[i - 1];
                ++marked;
            } else {
                // 非最后出现时刻，积攒一次可用于任意下标的减一操作
                ++decrement;
            }
        }
        return marked == nums.length;
    }
}