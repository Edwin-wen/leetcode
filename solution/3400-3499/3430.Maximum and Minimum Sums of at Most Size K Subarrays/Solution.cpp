// clang-format off
// ============================================================================
// 3430. 最多 K 个元素的子数组的最值之和 - 方法一：单调栈（贡献计数）
//
// 【题目描述】
// 给你一个整数数组 nums 和一个 正 整数 k 。 返回 最多 有 k 个元素的所有子数组的 最大 和 最小 元素之和。
//
// 子数组 是数组中的一个连续、非空 的元素序列。
//
// 示例 1：
//
// 输入：nums = [1,2,3], k = 2
//
// 输出：20
//
// 解释：
//
// 最多 2 个元素的 nums 的子数组：
//
// | 子数组 |
// | 最小 |
// | 最大 |
// | 和 |
//
// | [1] |
// | 1 |
// | 1 |
// | 2 |
//
// | [2] |
// | 2 |
// | 2 |
// | 4 |
//
// | [3] |
// | 3 |
// | 3 |
// | 6 |
//
// | [1, 2] |
// | 1 |
// | 2 |
// | 3 |
//
// | [2, 3] |
// | 2 |
// | 3 |
// | 5 |
//
// | 总和 |
// | |
// | |
// | 20 |
//
// 输出为 20 。
//
// 示例 2：
//
// 输入：nums = [1,-3,1], k = 2
//
// 输出：-6
//
// 解释：
//
// 最多 2 个元素的 nums 的子数组：
//
// | 子数组 |
// | 最小 |
// | 最大 |
// | 和 |
//
// | [1] |
// | 1 |
// | 1 |
// | 2 |
//
// | [-3] |
// | -3 |
// | -3 |
// | -6 |
//
// | [1] |
// | 1 |
// | 1 |
// | 2 |
//
// | [1, -3] |
// | -3 |
// | 1 |
// | -2 |
//
// | [-3, 1] |
// | -3 |
// | 1 |
// | -2 |
//
// | 总和 |
// | |
// | |
// | -6 |
//
// 输出为 -6 。
//
// 提示：
//
// - 1 <= nums.length <= 80000
//
// - 1 <= k <= nums.length
//
// - -10^6 <= nums[i] <= 10^6
//
// 【算法思路】
// 枚举子数组右端点 endIdx，维护所有以 endIdx 结尾且长度不超过 k 的合法子数组的最大值之和 windowMaxSum 与最小值之和 windowMinSum。
// 用两个双端队列 maxStack、minStack 分别存三元组 (idx, val, shares)，记录元素在当前窗口内作为最值的贡献次数。
// 窗口左边界 startIdx 右移时，先扣减队首元素的 1 次贡献并在其越界时出队；再按单调性从队尾合并被新元素覆盖的旧段，同步更新 windowMaxSum / windowMinSum，最后累加两者之和。
//
// 【图示推演】
// 示例: nums = [1, 2, 3], k = 2
//   end=0(1): maxStack=[(0,1,1)] maxSum=1, minStack=[(0,1,1)] minSum=1 -> total=2
//   end=1(2): 2覆盖1的max -> maxStack=[(1,2,2)] maxSum=4; minSum=1+2=3 -> total=9
//   end=2(3): start=1滑出0，再合并2 -> maxSum=6, minSum=5 -> total=20
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素至多入队和出队各一次。
// 空间复杂度：O(k)，两个双端队列长度均不超过 k。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minMaxSubarraySum(vector<int>& nums, int k) {
        long long totalMaxMinSum = 0;
        long long windowMaxSum = 0, windowMinSum = 0;

        // Format: {idx, num, shares}. Use long long to prevent overflow.
        deque<tuple<int, int, long long>> maxStack, minStack;

        for (int endIdx = 0; endIdx < nums.size(); endIdx++) {
            int startIdx = max(0, endIdx - k + 1);

            // Window start idx slides by 1: must update stacks' info.
            // 窗口左端右移：扣减队首 1 次最值贡献，若队首已离开窗口则出队
            if (startIdx > 0) {
                get<2>(maxStack.front())--; // Decrement stack's front num shares.
                windowMaxSum -= get<1>(maxStack.front());

                // Front num out of window.
                if (get<0>(maxStack.front()) < startIdx)
                    maxStack.pop_front();

                get<2>(minStack.front())--; // Decrement stack's front num shares.
                windowMinSum -= get<1>(minStack.front());

                // Front num out of window.
                if (get<0>(minStack.front()) < startIdx)
                    minStack.pop_front();
            }

            long long num = nums[endIdx];

            long long maxShares = 1; // Base case.
            windowMaxSum += num;

            // 维护单调递减栈，合并被当前值覆盖的旧最大值段并更新 windowMaxSum
            while (!maxStack.empty() && get<1>(maxStack.back()) <= num) {
                int prevNum = get<1>(maxStack.back());
                long long prevShares = get<2>(maxStack.back());
                maxStack.pop_back();

                maxShares += prevShares; // Max shares transition.

                // Reflect transition in max sum.
                windowMaxSum += (num - prevNum) * prevShares;
            }

            maxStack.push_back({endIdx, num, maxShares});

            long long minShares = 1; // Base case.
            windowMinSum += num;

            // 维护单调递增栈，合并被当前值覆盖的旧最小值段并更新 windowMinSum
            while (!minStack.empty() && get<1>(minStack.back()) >= num) {
                int prevNum = get<1>(minStack.back());
                long long prevShares = get<2>(minStack.back());
                minStack.pop_back();

                minShares += prevShares; // Min shares transition.

                // Reflect transition in min sum.
                windowMinSum += (num - prevNum) * prevShares;
            }

            minStack.push_back({endIdx, num, minShares});

            // 累加所有以 endIdx 结尾且长度 <= k 的子数组最值之和
            totalMaxMinSum += windowMaxSum + windowMinSum;
        }

        return totalMaxMinSum;
    }
};