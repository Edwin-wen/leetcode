// clang-format off
// ============================================================================
// 3830. 移除至多一个元素后的最长交替子数组 - 方法一：前后缀分解 + 枚举
//
// 【算法思路】
// 用前后缀动态规划分别统计以每个位置结尾和开头的最长交替子数组长度：
// l1[i] / l2[i] 分别表示以 i 结尾且最后一步为「上升 <」/「下降 >」的最长交替长度；r1[i] / r2[i] 分别表示以 i 开头且第一步为「上升 <」/「下降 >」的最长交替长度。
// 不删除元素时的答案为 max(l1[i], l2[i])；枚举删除中间元素 i（1 <= i <= n-2），若 nums[i-1] < nums[i+1]，则可将左侧以「下降」结尾的 l2[i-1] 与右侧以「下降」开头的 r2[i+1] 拼接；若 nums[i-1] > nums[i+1]，则拼接 l1[i-1] 与 r1[i+1]，取最大值即为答案。
//
// 【图示推演】
// 以 nums = [3, 2, 1, 2, 3, 2, 1] 为例：
//   移除下标 i=3 (值 2) 后，相邻变为 nums[2]=1 < nums[4]=3：
//   左侧以 1 结尾且最后为下降(>): [2, 1]，l2[2] = 2
//   右侧以 3 开头且首步为下降(>): [3, 2]，r2[4] = 2
//   拼接得 [2, 1, 3, 2]，长度 = l2[2] + r2[4] = 4。
//
// 【复杂度分析】
// - 时间复杂度：O(n)，三次线性遍历分别计算前缀、后缀与枚举删除点。
// - 空间复杂度：O(n)，用于存储四个长度为 n 的 DP 数组。
// ============================================================================
// clang-format on

class Solution {
    public int longestAlternating(int[] nums) {
        int n = nums.length;
        int[] l1 = new int[n];
        int[] l2 = new int[n];
        int[] r1 = new int[n];
        int[] r2 = new int[n];

        for (int i = 0; i < n; i++) {
            l1[i] = 1;
            l2[i] = 1;
            r1[i] = 1;
            r2[i] = 1;
        }

        int ans = 0;

        for (int i = 1; i < n; i++) {
            if (nums[i - 1] < nums[i]) {
                // nums[i-1] < nums[i] 时，以 i 结尾的上升交替段承接 i-1 的下降段
                l1[i] = l2[i - 1] + 1;
            } else if (nums[i - 1] > nums[i]) {
                l2[i] = l1[i - 1] + 1;
            }
            ans = Math.max(ans, l1[i]);
            ans = Math.max(ans, l2[i]);
        }

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i + 1] > nums[i]) {
                // nums[i] < nums[i+1] 时，以 i 开头的上升交替段承接 i+1 的下降段
                r1[i] = r2[i + 1] + 1;
            } else if (nums[i + 1] < nums[i]) {
                r2[i] = r1[i + 1] + 1;
            }
        }

        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] < nums[i + 1]) {
                // 删去 i 后 nums[i-1] < nums[i+1]，拼接左侧下降结尾与右侧下降开头
                ans = Math.max(ans, l2[i - 1] + r2[i + 1]);
            } else if (nums[i - 1] > nums[i + 1]) {
                ans = Math.max(ans, l1[i - 1] + r1[i + 1]);
            }
        }

        return ans;
    }
}
