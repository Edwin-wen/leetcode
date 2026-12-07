// clang-format off
// ============================================================================
// 2555. 两个线段获得的最多奖品 - 方法一：动态规划 + 二分查找
//
// 【题目描述】
// 在 X轴 上有一些奖品。给你一个整数数组 prizePositions ，它按照 非递减 顺序排列，其中 prizePositions[i] 是第 i 件奖品的位置。数轴上一个位置可能会有多件奖品。再给你一个整数 k 。
//
// 你可以同时选择两个端点为整数的线段。每个线段的长度都必须是 k 。你可以获得位置在任一线段上的所有奖品（包括线段的两个端点）。注意，两个线段可能会有相交。
//
// - 比方说 k = 2 ，你可以选择线段 [1, 3] 和 [2, 4] ，你可以获得满足 1 <= prizePositions[i] <= 3 或者 2 <= prizePositions[i] <= 4 的所有奖品 i 。
//
// 请你返回在选择两个最优线段的前提下，可以获得的 最多 奖品数目。
//
// 示例 1：
//
// 输入：prizePositions = [1,1,2,2,3,3,5], k = 2
// 输出：7
// 解释：这个例子中，你可以选择线段 [1, 3] 和 [3, 5] ，获得 7 个奖品。
//
// 示例 2：
//
// 输入：prizePositions = [1,2,3,4], k = 0
// 输出：2
// 解释：这个例子中，一个选择是选择线段 [3, 3] 和 [4, 4] ，获得 2 个奖品。
//
// 提示：
//
// - 1 <= prizePositions.length <= 10^5
//
// - 1 <= prizePositions[i] <= 10^9
//
// - 0 <= k <= 10^9
//
// - prizePositions 有序非递减。
//
// 【算法思路】
// 奖品坐标已按非递减有序排列，两条长度均为 k 的线段可看作互不重叠地覆盖两段连续下标（若重叠可平移分开而不减少覆盖数）。
// 定义 f[i] 表示仅在前 i 个奖品中放置一条长度为 k 的线段所能获得的最大奖品数（f[0] = 0）。
// 枚举第二条线段的右端点落在第 i 个奖品位置 x = prizePositions[i-1] 上，二分查找最左下标 j
// 使得 prizePositions[j] >= x - k，则第二条线段覆盖 i - j 个奖品，第一条线段在前 j 个奖品中最多覆盖 f[j] 个，
// 用 f[j] + i - j 更新答案，同时维护前缀最优 f[i] = max(f[i-1], i - j)。
//
// 【图示推演】
// 以 prizePositions = [1, 1, 2, 2, 3, 3, 5], k = 2 为例：
//   i=6, x=3: x-k=1 -> j=0, 本段覆盖 6 个, f[6]=6, ans=6
//   i=7, x=5: x-k=3 -> j=4 (首个 >=3 的下标), 本段覆盖 7-4=3 个
//   此时 f[4]=4（前 4 个 [1,1,2,2] 覆盖 4 个），ans = max(6, 4+3) = 7。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为奖品总数，每个位置做一次二分查找耗时 O(log n)。
// 空间复杂度：O(n)，前缀 DP 数组 f 占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int maximizeWin(int[] prizePositions, int k) {
        int n = prizePositions.length;
        int[] f = new int[n + 1];
        int ans = 0;
        for (int i = 1; i <= n; ++i) {
            int x = prizePositions[i - 1];
            // 二分查找大于等于 x - k 的首个奖品下标 j
            int j = search(prizePositions, x - k);
            // 更新两条线段合计最多可获得的奖品数
            ans = Math.max(ans, f[j] + i - j);
            // 维护前 i 个奖品中单条线段的最大覆盖数 f[i]
            f[i] = Math.max(f[i - 1], i - j);
        }
        return ans;
    }

    private int search(int[] nums, int x) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (nums[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}