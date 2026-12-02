// clang-format off
// ============================================================================
// 533. 孤独像素 II - 方法一：行计数 + 按列分组校验行模板
//
// 【算法思路】
// 条件要求第 r 行与第 c 列均有恰好 target 个 「B」，且第 c 列所有 「B」 所在的行必须与第 r 行完全一致。
// 第一遍扫描统计每行的 「B」 个数 rows[i]，并用邻接表 g[j] 收集第 j 列中所有出现 「B」 的行号。
// 随后遍历每一列 j：取首个行号 i1 = g[j][0] 作为模板，仅当 rows[i1] == target、g[j].size() == target（该列也有 target 个 「B」）且 g[j] 中每一行都与第 i1 行逐格相同时，该列的 target 个黑像素全部合法，累加到答案。
//
// 【图示推演】
// 示例：第 1 列含 「B」 的行 g[1] = [0, 1, 2]，target = 3
// 模板行 i1=0 共有 rows[0]=3 个 「B」，且列长度 len(g[1]) == 3
// 逐一核对第 0、1、2 行整行完全相同 -> 第 1 列的 3 个黑像素均合法，ans += 3
//
// 【复杂度分析】
// - 时间复杂度：O(m * n^2)，最坏情况下对 n 列分别校验最多 m 行的长度 n 的行相等性（总计不超过 m*n 格比对时也可视作 O(mn) 至 O(mn^2)）。
// - 空间复杂度：O(m * n)，列分组表 g 共存储矩阵中所有 「B」 的行号，行计数数组占 O(m)。
// ============================================================================
// clang-format on

class Solution {
public:
    int findBlackPixel(vector<vector<char>>& picture, int target) {
        int m = picture.size();
        int n = picture[0].size();
        vector<int> g[n];
        vector<int> rows(m);
        // 统计每行黑像素个数 rows[i]，并按列记录含 「B」 的行下标 g[j]
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (picture[i][j] == 'B') {
                    ++rows[i];
                    g[j].push_back(i);
                }
            }
        }

        int ans = 0;
        for (int j = 0; j < n; ++j) {
            // 若该列为空或首个黑像素所在行黑点数不等于 target，直接跳过
            if (g[j].empty() || (rows[g[j][0]] != target)) {
                continue;
            }
            int i1 = g[j][0];
            int ok = 0;
            // 要求该列黑点数也等于 target，且这些行均与模板行 i1 完全一致
            if (g[j].size() == rows[i1]) {
                ok = target;
                for (int i2 : g[j]) {
                    if (picture[i1] != picture[i2]) {
                        ok = 0;
                        break;
                    }
                }
            }
            ans += ok;
        }
        return ans;
    }
};