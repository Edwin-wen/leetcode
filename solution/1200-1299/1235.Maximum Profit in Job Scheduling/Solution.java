// clang-format off
// ============================================================================
// 1235. 规划兼职工作 - 方法一：记忆化搜索 + 二分查找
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
