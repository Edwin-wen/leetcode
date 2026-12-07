// clang-format off
// ============================================================================
// 1235. 规划兼职工作 - 方法一：记忆化搜索 + 二分查找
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
// 将所有兼职工作打包为 (startTime, endTime, profit) 并按开始时间升序排序。
// 定义 dfs(i) 表示从第 i 份工作开始考虑能获得的最大报酬：对于第 i 份工作，不选则收益为 dfs(i + 1)；选则通过二分查找找到第一份满足 startTime[j] >= endTime[i] 的工作 j，收益为 profit[i] + dfs(j)。
// 取两者最大值并记忆化存储 f[i]，避免重复子问题计算，最终答案为 dfs(0)。
//
// 【图示推演】
// 按开始时间排序: jobs = [(1,3,50), (2,4,10), (3,5,40), (3,6,70)]
// dfs(3): 选 70 -> 70; dfs(2): max(dfs(3)=70, 40+0) = 70
// dfs(1): 结束后无相容工作, max(dfs(2)=70, 10+0) = 70
// dfs(0): end=3 二分到 j=2, max(dfs(1)=70, 50+dfs(2)=120) = 120
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分查找均为 O(n log n)。
// 空间复杂度：O(n)，用于存储排序后的工作数组、记忆化数组与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int[][] jobs;
    private int[] f;
    private int n;

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        n = profit.length;
        jobs = new int[n][3];
        for (int i = 0; i < n; ++i) {
            jobs[i] = new int[] {startTime[i], endTime[i], profit[i]};
        }
        // 按开始时间升序排序工作数组
        Arrays.sort(jobs, (a, b) -> a[0] - b[0]);
        f = new int[n];
        return dfs(0);
    }

    private int dfs(int i) {
        if (i >= n) {
            return 0;
        }
        if (f[i] != 0) {
            return f[i];
        }
        int e = jobs[i][1], p = jobs[i][2];
        // 二分查找当前工作结束后可衔接的第一份工作 j
        int j = search(jobs, e, i + 1);
        // 在跳过与选择当前工作之间取较大报酬并记忆化
        int ans = Math.max(dfs(i + 1), p + dfs(j));
        f[i] = ans;
        return ans;
    }

    private int search(int[][] jobs, int x, int i) {
        int left = i, right = n;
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
