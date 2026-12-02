// clang-format off
// ============================================================================
// 826. 安排工作以达到最大收益 - 方法二：前缀最大值（动态规划）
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
