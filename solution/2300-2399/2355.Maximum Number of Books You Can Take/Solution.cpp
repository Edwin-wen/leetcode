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

using ll = long long;

class Solution {
public:
    long long maximumBooks(vector<int>& books) {
        int n = books.size();
        vector<int> nums(n);
        // 构造差值数组 nums[i] = books[i] - i，将受限条件转化为找左侧更小值
        for (int i = 0; i < n; ++i) nums[i] = books[i] - i;
        vector<int> left(n, -1);
        stack<int> stk;
        for (int i = 0; i < n; ++i) {
            // 单调递增栈寻找左侧第一个满足 nums[j] < nums[i] 的断点 j
            while (!stk.empty() && nums[stk.top()] >= nums[i]) stk.pop();
            if (!stk.empty()) left[i] = stk.top();
            stk.push(i);
        }
        vector<ll> dp(n);
        dp[0] = books[0];
        ll ans = 0;
        for (int i = 0; i < n; ++i) {
            int v = books[i];
            int j = left[i];
            int cnt = min(v, i - j);
            int u = v - cnt + 1;
            // 计算区间 (j, i] 等差数列取书总和，并拼接断点左侧最优解 dp[j]
            ll s = 1ll * (u + v) * cnt / 2;
            dp[i] = s + (j == -1 ? 0 : dp[j]);
            ans = max(ans, dp[i]);
        }
        return ans;
    }
};