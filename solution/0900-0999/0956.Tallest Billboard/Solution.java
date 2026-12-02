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
    private Integer[][] f;
    private int[] rods;
    private int n;

    public int tallestBillboard(int[] rods) {
        int s = 0;
        for (int x : rods) {
            s += x;
        }
        n = rods.length;
        this.rods = rods;
        f = new Integer[n][s + 1];
        return dfs(0, 0);
    }

    private int dfs(int i, int j) {
        if (i >= n) {
            // 边界：处理完所有钢筋，差值为 0 才有效
            return j == 0 ? 0 : -(1 << 30);
        }
        if (f[i][j] != null) {
            return f[i][j];
        }
        // 不选当前钢筋，或焊接到较高支架
        int ans = Math.max(dfs(i + 1, j), dfs(i + 1, j + rods[i]));
        // 焊接到较低支架，更新差值并增加公共高度 min(j, rods[i])
        ans = Math.max(ans, dfs(i + 1, Math.abs(rods[i] - j)) + Math.min(j, rods[i]));
        return f[i][j] = ans;
    }
}