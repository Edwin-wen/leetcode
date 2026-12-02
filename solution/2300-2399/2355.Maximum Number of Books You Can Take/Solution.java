// clang-format off
// ============================================================================
// 2355. 你能拿走的最大图书数量 - 方法一：单调栈 + 动态规划
//
// 【算法思路】
// 设 dp[i] 为以书架 i 为右端点能拿走的最大图书数。若从 i 向左每步减 1 取书，在左侧某位置 j 处受限，则满足 books[j] < books[i] - (i - j)，等价于 books[j] - j < books[i] - i。
// 构造 nums[i] = books[i] - i，用单调递增栈求出每个位置左侧第一个严格小于 nums[i] 的下标 left[i] = j。区间 (j, i] 内取书构成公差为 1、末项为 books[i]、项数 cnt = min(books[i], i - j) 的等差数列，其和为 s，转移方程为 dp[i] = s + (j == -1 ? 0 : dp[j])。
//
// 【图示推演】
// 示例：books = [8, 5, 2, 7, 9]
//   nums = books[i]-i = [8, 4, 0, 4, 5]
//   left = [-1, -1, -1, 2, 3]
//   i=2: j=-1, cnt=min(2,3)=2 -> [1,2] 和=3, dp[2]=3
//   i=3: j=2,  cnt=min(7,1)=1 -> [7] 和=7, dp[3]=7+dp[2]=10
//   i=4: j=3,  cnt=min(9,1)=1 -> [9] 和=9, dp[4]=9+dp[3]=19 -> 返回 19
//
// 【复杂度分析】
// 时间复杂度：O(n)，单调栈与动态规划各线性扫描一次。
// 空间复杂度：O(n)，用于存储 nums、left、栈和 dp 数组。
// ============================================================================
// clang-format on

class Solution {
    public long maximumBooks(int[] books) {
        int n = books.length;
        int[] nums = new int[n];
        for (int i = 0; i < n; ++i) {
            // 构造辅助数组 nums[i] = books[i] - i
            nums[i] = books[i] - i;
        }
        int[] left = new int[n];
        Arrays.fill(left, -1);
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            // 单调栈求每个位置左侧第一个更小的 nums 下标 left[i]
            while (!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                left[i] = stk.peek();
            }
            stk.push(i);
        }
        long ans = 0;
        long[] dp = new long[n];
        dp[0] = books[0];
        for (int i = 0; i < n; ++i) {
            int j = left[i];
            int v = books[i];
            int cnt = Math.min(v, i - j);
            int u = v - cnt + 1;
            // 对 (j, i] 段的等差数列求和并转移 dp[i] = s + dp[j]
            long s = (long) (u + v) * cnt / 2;
            dp[i] = s + (j == -1 ? 0 : dp[j]);
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}