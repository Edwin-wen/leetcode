// clang-format off
// ============================================================================
// 956. 最高的广告牌 - 方法一：记忆化搜索
// 【算法思路】
// 每根钢筋有 3 种选择：丢弃、焊到较高支架、焊到较低支架。定义 dfs(i, j) 表示从第 i 根钢筋开始考虑、当前左右支架高度差为 j 时，后续能额外获得的最大公共高度。
// 边界条件：当 i == n 时，若 j == 0 返回 0，否则返回负无穷表示无效。转移时对第 i 根钢筋取三种决策的最大值：不选 dfs(i+1, j)、加到高边 dfs(i+1, j + rods[i])、加到低边 dfs(i+1, |j - rods[i]|) + min(j, rods[i])（公共高度增加 min(j, rods[i])）。
// 【图示推演】
// 例：rods = [1, 2, 3, 6]
// 0(1) 加高边 -> j=1；1(2) 加高边 -> j=3；2(3) 加高边 -> j=6
// 3(6) 加低边 -> 新差值 |6-6|=0，公共高度 +min(6,6)=6
// 最终 dfs(0, 0) 返回最大公共高度 6。
// 【复杂度分析】
// 时间复杂度：O(n * S)，n 为钢筋数、S 为钢筋总长度。空间复杂度：O(n * S)。
// ============================================================================
// clang-format on

class Solution {
public:
    int tallestBillboard(vector<int>& rods) {
        int s = accumulate(rods.begin(), rods.end(), 0);
        int n = rods.size();
        int f[n][s + 1];
        memset(f, -1, sizeof(f));
        function<int(int, int)> dfs = [&](int i, int j) -> int {
            if (i >= n) {
                // 所有钢筋处理完毕，仅当高度差为 0 时合法
                return j == 0 ? 0 : -(1 << 30);
            }
            if (f[i][j] != -1) {
                return f[i][j];
            }
            // 决策 1 与 2：不选当前钢筋，或将其焊到较高的一边
            int ans = max(dfs(i + 1, j), dfs(i + 1, j + rods[i]));
            // 决策 3：焊到较低一边，公共高度增加 min(j, rods[i])
            ans = max(ans, dfs(i + 1, abs(j - rods[i])) + min(j, rods[i]));
            return f[i][j] = ans;
        };
        return dfs(0, 0);
    }
};