// clang-format off
// ============================================================================
// 1235. 规划兼职工作 - 方法三：动态规划 + 二分查找
//
// 【题目描述】
// 你打算利用空闲时间来做兼职工作赚些零花钱。
//
// 这里有 n 份兼职工作，每份工作预计从 startTime[i] 开始到 endTime[i] 结束，报酬为 profit[i]。
//
// 给你一份兼职工作表，包含开始时间 startTime，结束时间 endTime 和预计报酬 profit 三个数组，请你计算并返回可以获得的最大报酬。
//
// 注意，时间上出现重叠的 2 份工作不能同时进行。
//
// 如果你选择的工作在时间 X 结束，那么你可以立刻进行在时间 X 开始的下一份工作。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：startTime = [1,2,3,3], endTime = [3,4,5,6], profit = [50,10,40,70]
// 输出：120
// 解释：
// 我们选出第 1 份和第 4 份工作，
// 时间范围是 [1-3]+[3-6]，共获得报酬 120 = 50 + 70。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：startTime = [1,2,3,4,6], endTime = [3,5,10,6,9], profit = [20,20,100,70,60]
// 输出：150
// 解释：
// 我们选择第 1，4，5 份工作。
// 共获得报酬 150 = 20 + 70 + 60。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：startTime = [1,1,1], endTime = [2,3,4], profit = [5,6,4]
// 输出：6
//
// 提示：
//
// - 1 <= startTime.length == endTime.length == profit.length <= 5 * 10^4
//
// - 1 <= startTime[i] < endTime[i] <= 10^9
//
// - 1 <= profit[i] <= 10^4
//
// 【算法思路】
// 将方法一的记忆化搜索改写为自底向上的迭代动态规划，避免深递归带来的栈溢出风险。
// 将工作按开始时间升序排序，定义 f[i] 表示从第 i 份工作开始能获得的最大报酬，边界 f[n] = 0。
// 从 i = n - 1 倒序填表至 0：二分查找首个开始时间 >= endTime[i] 的工作 j（由于 j > i，f[j] 已计算），转移方程 f[i] = max(f[i + 1], profit[i] + f[j])，最终返回 f[0]。
//
// 【图示推演】
// 按开始时间排序: jobs = [(1,3,50), (2,4,10), (3,5,40), (3,6,70)], f[4]=0
// i=3 (3,6,70): j=4 -> f[3] = max(0, 70+0) = 70
// i=2 (3,5,40): j=4 -> f[2] = max(70, 40+0) = 70
// i=1 (2,4,10): j=4 -> f[1] = max(70, 10+0) = 70
// i=0 (1,3,50): j=2 -> f[0] = max(70, 50+f[2]) = 120
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与倒序填表中的 n 次二分查找均为 O(n log n)。
// 空间复杂度：O(n)，用于存储排序后的工作数组与 DP 表 f。
// ============================================================================
// clang-format on

class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = profit.length;
        int[][] jobs = new int[n][3];
        for (int i = 0; i < n; ++i) {
            jobs[i] = new int[] {startTime[i], endTime[i], profit[i]};
        }
        // 按开始时间升序排序工作列表
        Arrays.sort(jobs, (a, b) -> a[0] - b[0]);
        int[] f = new int[n + 1];
        for (int i = n - 1; i >= 0; --i) {
            int e = jobs[i][1], p = jobs[i][2];
            // 二分查找开始时间 >= 当前结束时间的首个工作 j
            int j = search(jobs, e, i + 1);
            // 倒序填表：在跳过与选择当前工作间取最大报酬
            f[i] = Math.max(f[i + 1], p + f[j]);
        }
        return f[0];
    }

    private int search(int[][] jobs, int x, int i) {
        int left = i, right = jobs.length;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (jobs[mid][0] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}
