// clang-format off
// ============================================================================
// 826. 安排工作以达到最大收益 - 方法二：前缀最大值（动态规划）
// 【题目描述】
// 你有 n 个工作和 m 个工人。给定三个数组： difficulty, profit 和 worker ，其中:
//
// - difficulty[i] 表示第 i 个工作的难度，profit[i] 表示第 i 个工作的收益。
//
// - worker[i] 是第 i 个工人的能力，即该工人只能完成难度小于等于 worker[i] 的工作。
//
// 每个工人 最多 只能安排 一个 工作，但是一个工作可以 完成多次 。
//
// - 举个例子，如果 3 个工人都尝试完成一份报酬为 $1 的同样工作，那么总收益为 $3 。如果一个工人不能完成任何工作，他的收益为 $0 。
//
// 返回 在把工人分配到工作岗位后，我们所能获得的最大利润 。
//
// 示例 1：
//
// 输入: difficulty = [2,4,6,8,10], profit = [10,20,30,40,50], worker = [4,5,6,7]
// 输出: 100
// 解释: 工人被分配的工作难度是 [4,4,6,6] ，分别获得 [20,20,30,30] 的收益。
//
// 示例 2:
//
// 输入: difficulty = [85,47,57], profit = [24,66,99], worker = [40,25,25]
// 输出: 0
//
// 提示:
//
// - n == difficulty.length
//
// - n == profit.length
//
// - m == worker.length
//
// - 1 <= n, m <= 10^4
//
// - 1 <= difficulty[i], profit[i], worker[i] <= 10^5
//
// 【算法思路】
// 记最大工作难度为 m = max(difficulty)，开辟长度为 m + 1 的数组 f，初始全为 0。
// 先遍历所有工作，用 f[d] = max(f[d], profit[i]) 记录难度恰好为 d 时的最大收益；再从 1 到 m 做一次前缀最大值递推 f[i] = max(f[i], f[i - 1])，使 f[i] 表示难度不超过 i 的最大收益。
// 最后遍历每个工人 w，直接查表累加 f[min(w, m)]，无需对工人排序。
// 【图示推演】
// 以 difficulty=[2,4,6], profit=[10,20,30], worker=[4,5,7] 为例 (m=6)：
//   填入各难度最大收益: f = [0, 0, 10, 0, 20, 0, 30]
//   前缀最大值递推后:   f = [0, 0, 10, 10, 20, 20, 30]
//   查表累加: f[4]=20 + f[5]=20 + f[min(7,6)]=30 = 70。
// 【复杂度分析】
// 时间复杂度：O(n + m + M)，其中 M = max(difficulty) 为最大难度值。
// 空间复杂度：O(M)，用于存储长度为 M + 1 的前缀最大值数组 f。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxProfitAssignment(vector<int>& difficulty, vector<int>& profit, vector<int>& worker) {
        int m = *max_element(begin(difficulty), end(difficulty));
        int f[m + 1];
        memset(f, 0, sizeof(f));
        int n = profit.size();
        for (int i = 0; i < n; ++i) {
            int d = difficulty[i];
            // 记录难度恰好为 d 时的最大收益
            f[d] = max(f[d], profit[i]);
        }
        for (int i = 1; i <= m; ++i) {
            // 前缀最大值递推，使 f[i] 表示难度 <= i 的最大收益
            f[i] = max(f[i], f[i - 1]);
        }
        int ans = 0;
        for (int w : worker) {
            // 工人能力超过最大难度 m 时按 m 查表累加
            ans += f[min(w, m)];
        }
        return ans;
    }
};
