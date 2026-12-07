// clang-format off
// ============================================================================
// 4016. 两个不重叠子正方形的最大面积 - 方法一：动态规划 + 枚举分割线
// 【算法思路】
// 两个不重叠的轴对齐正方形必然可被一条水平分割线或垂直分割线分开；垂直分割可通过将矩阵转置后复用水平分割逻辑处理。
// 水平分割时：分别自底向上（以 (i,j) 为左上角）和自顶向下（以 (i-1,j-1) 为右下角）做最大全 1 正方形 DP，得到行后缀最大边长 suf[i] 和行前缀最大边长 pre[i]。枚举分割线 i，取 t = min(pre[i], suf[i]) 更新 t*t。
// 【图示推演】
// mat = [[1,1,1,0], [1,1,1,1], [0,0,1,1]] (m=3, n=4)
// 水平分割: pre = [0, 1, 2, 2], suf = [0, 2, 1, 0]
//   i=1: min(1, 2)=1 -> 面积 1; i=2: min(2, 1)=1 -> 面积 1
// 转置后垂直分割(对应原列分割 c=2): 左侧最大边长 2, 右侧最大边长 2
//   min(2, 2) = 2 -> 面积 4，最终返回 max(1, 4) = 4
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxArea(vector<vector<int>>& mat) {
        // 分别求解水平分割与垂直分割（转置矩阵）的最大面积
        return max(calc(mat), calc(transpose(mat)));
    }

private:
    int calc(const vector<vector<int>>& mat) {
        int m = mat.size(), n = mat[0].size();

        vector<vector<int>> f(m + 1, vector<int>(n + 1));
        vector<int> g(m + 1), suf(m + 1);

        for (int i = m - 1; i > 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (mat[i][j]) {
                    f[i][j] = min({f[i + 1][j],
                                  f[i][j + 1],
                                  f[i + 1][j + 1]})
                        + 1;
                    g[i] = max(g[i], f[i][j]);
                }
            }
            // suf[i] 维护行区间 [i, m) 内的最大全 1 正方形边长
            suf[i] = max(suf[i + 1], g[i]);
        }

        f.assign(m + 1, vector<int>(n + 1));
        g.assign(m + 1, 0);
        vector<int> pre(m + 1);

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (mat[i - 1][j - 1]) {
                    f[i][j] = min({f[i - 1][j],
                                  f[i][j - 1],
                                  f[i - 1][j - 1]})
                        + 1;
                    g[i] = max(g[i], f[i][j]);
                }
            }
            pre[i] = max(pre[i - 1], g[i]);
        }

        int ans = 0;
        for (int i = 1; i < m; i++) {
            // 分割线 i 上下两侧取较小边长，保证两正方形等大
            int t = min(pre[i], suf[i]);
            ans = max(ans, t * t);
        }

        return ans;
    }

    vector<vector<int>> transpose(const vector<vector<int>>& mat) {
        int m = mat.size(), n = mat[0].size();

        vector<vector<int>> ans(n, vector<int>(m));

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                ans[j][i] = mat[i][j];
            }
        }

        return ans;
    }
};