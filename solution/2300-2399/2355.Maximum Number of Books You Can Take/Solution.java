// clang-format off
// ============================================================================
// 2355. 你能拿走的最大图书数量 - 方法一：单调栈 + 动态规划
//
// 【题目描述】
// 给定一个长度为 n 的 下标从 0 开始 的整数数组 books，其中 books[i] 表示书架的第 i 个书架上的书的数量。
//
// 你要从书架 l 到 r 的一个 连续 的部分中取书，其中 0 <= l <= r < n。对于 l <= i < r 范围内的每个索引 i，你从书架 i 取书的数量必须 严格小于 你从书架 i + 1 取书的数量。
//
// 返回你能从书架上拿走的书的 最大 数量。
//
// 示例 1:
//
// 输入: books = [8,5,2,7,9]
// 输出: 19
// 解释:
// - 从书架 1 上取 1 本书。
// - 从书架 2 上取 2 本书。
// - 从书架 3 上取 7 本书
// - 从书架 4 上取 9 本书
// 你已经拿了19本书，所以返回 19。
// 可以证明 19 本是你所能拿走的书的最大数量。
//
// 示例 2:
//
// 输入: books = [7,0,3,4,5]
// 输出: 12
// 解释:
// - 从书架 2 上取 3 本书。
// - 从书架 3 上取 4 本书。
// - 从书架 4 上取 5 本书。
// 你已经拿了 12 本书，所以返回 12。
// 可以证明 12 本是你所能拿走的书的最大数量。
//
// 示例 3:
//
// 输入: books = [8,2,3,7,3,4,0,1,4,3]
// 输出: 13
// 解释:
// - 从书架 0 上取 1 本书。
// - 从书架 1 上取 2 本书。
// - 从书架 2 上取 3 本书。
// - 从书架 3 上取 7 本书。
// 你已经拿了 13 本书，所以返回 13。
// 可以证明 13 本是你所能拿走的书的最大数量。
//
// 提示:
//
// - 1 <= books.length <= 10^5
//
// - 0 <= books[i] <= 10^5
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