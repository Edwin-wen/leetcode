// clang-format off
// ============================================================================
// 1802. 有界数组中指定下标处的最大值 - 方法一：二分查找
//
// 【题目描述】
// 给你三个正整数 n、index 和 maxSum 。你需要构造一个同时满足下述所有条件的数组 nums（下标 从 0 开始 计数）：
//
// - nums.length == n
//
// - nums[i] 是 正整数 ，其中 0 <= i < n
//
// - abs(nums[i] - nums[i+1]) <= 1 ，其中 0 <= i < n-1
//
// - nums 中所有元素之和不超过 maxSum
//
// - nums[index] 的值被 最大化
//
// 返回你所构造的数组中的 nums[index] 。
//
// 注意：abs(x) 等于 x 的前提是 x >= 0 ；否则，abs(x) 等于 -x 。
//
// 示例 1：
//
// 输入：n = 4, index = 2, maxSum = 6
// 输出：2
// 解释：数组 [1,1,2,1] 和 [1,2,2,1] 满足所有条件。不存在其他在指定下标处具有更大值的有效数组。
//
// 示例 2：
//
// 输入：n = 6, index = 1, maxSum = 10
// 输出：3
//
// 提示：
//
// - 1 <= n <= maxSum <= 10^9
//
// - 0 <= index < n
//
// 【算法思路】
// 若固定 nums[index] = x，为使数组总和最小，两侧元素应以步长 1 严格递减至 1，剩余位置全部填 1。
// 该最小总和随 x 单调递增，因此可在 [1, maxSum] 范围内二分查找满足总和 <= maxSum 的最大 x。
// 辅助函数 sum(x, cnt) 以 O(1) 计算首项为 x、长度为 cnt 的最小序列和：
// 当 x >= cnt 时为等差数列 (x + x - cnt + 1) * cnt / 2；当 x < cnt 时为 (x + 1) * x / 2 + (cnt - x)。
//
// 【图示推演】
// 示例: n = 4, index = 2, maxSum = 6
// 二分 [1, 6]:
//   mid = 3: 左2个(2,1)和=3 + 右2个(3,2)和=5 -> 总和 8 > 6, 缩小右界
//   mid = 2: 左2个(1,1)和=2 + 右2个(2,1)和=3 -> 总和 5 <= 6, 合法
// 最终返回 left = 2。
//
// 【复杂度分析】
// 时间复杂度：O(log maxSum)，二分查找次数为对数级，每次校验 O(1)。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxValue(int n, int index, int maxSum) {
        auto sum = [](long x, int cnt) {
            // 闭式计算长度为 cnt、最大值为 x 的最小正整数序列和
            return x >= cnt ? (x + x - cnt + 1) * cnt / 2 : (x + 1) * x / 2 + cnt - x;
        };
        int left = 1, right = maxSum;
        while (left < right) {
            // 向上取整计算中点，避免左边界更新死循环
            int mid = (left + right + 1) >> 1;
            // 校验左侧 index 个与右侧 n-index 个元素最小总和是否合法
            if (sum(mid - 1, index) + sum(mid, n - index) <= maxSum) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
};