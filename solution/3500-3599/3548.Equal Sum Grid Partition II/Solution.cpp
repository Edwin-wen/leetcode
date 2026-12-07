// clang-format off
// ============================================================================
// 3548. 等和矩阵分割 II - 方法一：枚举分割线
// 【算法思路】
// 编写 check(g) 枚举所有水平分割线（将矩阵分为上部分 0..i 和下部分 i+1..m-1），并通过转置矩阵复用 check(rotate(grid)) 覆盖所有垂直分割线。
// 用 s1、s2 与哈希表 cnt1、cnt2 动态维护上下两部分的元素和与元素频次。若 s1 == s2 直接返回 true；否则设 diff = |s1 - s2|，在和较大的一侧查找是否存在值为 diff 的单元格。
// 为保证移除该单元格后该侧仍连通，需满足以下条件之一：(1) 该侧行数 > 1 且列数 > 1；(2) 该侧仅 1 行且 diff 位于该行首尾端点；(3) 该侧仅 1 列（n == 1）且 diff 位于该列首尾端点。
// 【图示推演】
// 以 grid = [[1, 2], [3, 4]] 为例：
// 1. 水平分割 i=0：上 [1,2] (s1=3)，下 [3,4] (s2=7)，diff = 4，下侧仅 1 行且右端 g[1][1]=4==diff -> 可移除 4 但需检查，实际上例转置后同样可切
// 2. 垂直分割（转置后 [[1,3],[2,4]]）：上 s1=4, 下 s2=6, diff=2，下侧 1 行且首端为 2 -> 移除后仍连通，返回 true
// 【复杂度分析】
// 时间复杂度：O(m * n)，水平和转置后各线性扫描一次矩阵。
// 空间复杂度：O(m * n)，哈希表与转置矩阵占用 O(m * n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    bool canPartitionGrid(vector<vector<int>>& grid) {
        // 分别检查水平分割与转置后的垂直分割
        return check(grid) || check(rotate(grid));
    }

private:
    bool check(const vector<vector<int>>& g) {
        int m = g.size(), n = g[0].size();
        long long s1 = 0, s2 = 0;

        unordered_map<long long, int> cnt1, cnt2;

        for (auto& row : g) {
            for (int x : row) {
                s2 += x;
                cnt2[x]++;
            }
        }

        for (int i = 0; i < m - 1; i++) {
            // 将第 i 行从下部分移入上部分，同步更新元素和与频次表
            for (int x : g[i]) {
                s1 += x;
                s2 -= x;
                cnt1[x]++;
                cnt2[x]--;
            }

            if (s1 == s2) return true;

            if (s1 < s2) {
                long long diff = s2 - s1;
                if (cnt2[diff] > 0) {
                    if (
                        // 验证从下部分移除 diff 后仍保持连通：多行多列、单行端点或单列端点
                        (m - i - 1 > 1 && n > 1) || (i == m - 2 && (g[i + 1][0] == diff || g[i + 1][n - 1] == diff)) || (n == 1 && (g[i + 1][0] == diff || g[m - 1][0] == diff))) return true;
                }
            } else {
                long long diff = s1 - s2;
                if (cnt1[diff] > 0) {
                    if (
                        // 验证从上部分移除 diff 后仍保持连通
                        (i + 1 > 1 && n > 1) || (i == 0 && (g[0][0] == diff || g[0][n - 1] == diff)) || (n == 1 && (g[0][0] == diff || g[i][0] == diff))) return true;
                }
            }
        }

        return false;
    }

    vector<vector<int>> rotate(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<vector<int>> t(n, vector<int>(m));
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                t[j][i] = grid[i][j];
            }
        }
        return t;
    }
};
