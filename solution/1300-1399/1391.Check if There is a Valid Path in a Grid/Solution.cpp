// clang-format off
// ============================================================================
// 1391. 检查网格中是否存在有效路径 - 方法一：并查集
// 【算法思路】
// 将 m x n 网格中的每个单元格 (i, j) 映射为一维节点 i * n + j，使用并查集维护格子的连通性。
// 遍历每个单元格，根据街道类型 1~6 对应的两个开口方向，检查相邻格子是否存在反向开口（如向左连要求左侧为 1/4/6）；若两端开口互相衔接，则将两节点合并。最后判断起点 0 与终点 m * n - 1 是否属于同一连通分量。
// 【图示推演】
// 以 grid = [[2,4,3],[6,5,2]]（2x3 网格，编号 0~5）为例：
// (0,0)=2(上下) 与 (1,0)=6(右上) 在上下方向衔接 -> union(0, 3)
// (1,0)=6(右上) 与 (1,1)=5(左上) 在左右方向衔接 -> union(3, 4)
// (1,1)=5(左上) 与 (0,1)=4(右下) 在上下方向衔接 -> union(4, 1)
// (0,1)=4(右下) 与 (0,2)=3(左下) -> union(1, 2)；(0,2)=3 与 (1,2)=2 -> union(2, 5)
// 最终 find(0) == find(5)，返回 true
// 【复杂度分析】
// 时间复杂度：O(m * n * alpha(m * n))，其中 alpha 为反阿克曼函数；空间复杂度：O(m * n)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> p;

    bool hasValidPath(vector<vector<int>>& grid) {
        int m = grid.size();
        int n = grid[0].size();
        p.resize(m * n);
        // 初始化并查集，每个网格节点自成集合
        for (int i = 0; i < p.size(); ++i) p[i] = i;
        auto left = [&](int i, int j) {
            // 向左连通：要求左侧格子有向右开口（1/4/6）
            if (j > 0 && (grid[i][j - 1] == 1 || grid[i][j - 1] == 4 || grid[i][j - 1] == 6)) {
                p[find(i * n + j)] = find(i * n + j - 1);
            }
        };
        auto right = [&](int i, int j) {
            // 向右连通：要求右侧格子有向左开口（1/3/5）
            if (j < n - 1 && (grid[i][j + 1] == 1 || grid[i][j + 1] == 3 || grid[i][j + 1] == 5)) {
                p[find(i * n + j)] = find(i * n + j + 1);
            }
        };
        auto up = [&](int i, int j) {
            // 向上连通：要求上方格子有向下开口（2/3/4）
            if (i > 0 && (grid[i - 1][j] == 2 || grid[i - 1][j] == 3 || grid[i - 1][j] == 4)) {
                p[find(i * n + j)] = find((i - 1) * n + j);
            }
        };
        auto down = [&](int i, int j) {
            // 向下连通：要求下方格子有向上开口（2/5/6）
            if (i < m - 1 && (grid[i + 1][j] == 2 || grid[i + 1][j] == 5 || grid[i + 1][j] == 6)) {
                p[find(i * n + j)] = find((i + 1) * n + j);
            }
        };
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                int e = grid[i][j];
                if (e == 1) {
                    left(i, j);
                    right(i, j);
                } else if (e == 2) {
                    up(i, j);
                    down(i, j);
                } else if (e == 3) {
                    left(i, j);
                    down(i, j);
                } else if (e == 4) {
                    right(i, j);
                    down(i, j);
                } else if (e == 5) {
                    left(i, j);
                    up(i, j);
                } else {
                    right(i, j);
                    up(i, j);
                }
            }
        }
        // 检查左上角起点与右下角终点是否连通
        return find(0) == find(m * n - 1);
    }

    int find(int x) {
        // 路径压缩查找根节点
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }
};