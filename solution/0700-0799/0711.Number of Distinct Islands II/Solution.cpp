// clang-format off
// ============================================================================
// 711. 不同岛屿的数量 II - 方法一：DFS + 八种对称变换规范化
//
// 【题目描述】
// 给定一个 m x n 二进制数组表示的网格 grid ，一个岛屿由 四连通 （上、下、左、右四个方向）的 1 组成（代表陆地）。你可以认为网格的四周被海水包围。
//
// 如果两个岛屿的形状相同，或者通过旋转（顺时针旋转 90°，180°，270°）、翻转（左右翻转、上下翻转）后形状相同，那么就认为这两个岛屿是相同的。
//
// 返回 这个网格中形状 不同 的岛屿的数量 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: grid = [[1,1,0,0,0],[1,0,0,0,0],[0,0,0,0,1],[0,0,0,1,1]]
// 输出: 1
// 解释: 这两个是相同的岛屿。因为我们通过 180° 旋转第一个岛屿，两个岛屿的形状相同。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: grid = [[1,1,0,0,0],[1,1,0,0,0],[0,0,0,1,1],[0,0,0,1,1]]
// 输出: 1
//
// 提示:
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 1 <= m, n <= 50
//
// - grid[i][j] 不是 0 就是 1.
//
// 【算法思路】
// 与 694 题仅支持平移不同，本题中两个岛屿只要经过「旋转（0/90/180/270 度）」或「镜像翻转（左右/上下）」后能够通过平移重合，即视为同一形状。
// 先用 DFS 找出每座岛屿的所有陆地坐标集合 shape（同时原地置 0 标记已访问）。
// 为了得到与方向、位置无关的唯一规范化签名（Canonical Form）：对每个点 (i, j) 生成二面体群 D4 的全部 8 种正交变换坐标：(±i, ±j) 与 (±j, ±i)。将这 8 组点集各自内部按坐标升序排序，并统一减去各自首个点坐标使之平移到原点 (0, 0)；最后从这 8 个标准点集中选取字典序最小的一个作为该岛屿的唯一签名存入集合去重。
//
// 【图示推演】
// 示例：grid = [[1,1,0,0,0],[1,0,0,0,0],[0,0,0,0,1],[0,0,0,1,1]]
// 岛 A 坐标：[(0,0), (0,1), (1,0)]
//   8 种变换平移归零后包含：[(0,0),(0,1),(1,0)]、[(0,0),(0,1),(1,1)] 等 -> 最小字典序为 [(0,0),(0,1),(1,0)]
// 岛 B 坐标：[(2,4), (3,3), (3,4)]
//   经 (-i, -j)（旋转 180 度）得 [(-2,-4), (-3,-3), (-3,-4)] -> 排序后平移归零同样得 [(0,0),(0,1),(1,0)]
// 两岛签名相同，集合去重后返回 1
//
// 【复杂度分析】
// - 时间复杂度：O(m * n * log(m * n))，每座岛屿需对 8 组共 8 * |island| 个点排序，所有岛屿总点数不超过 m * n。
// - 空间复杂度：O(m * n)，递归栈、变换数组与哈希集合共占用 O(m * n) 空间。
// ============================================================================
// clang-format on

typedef pair<int, int> PII;

class Solution {
public:
    int numDistinctIslands2(vector<vector<int>>& grid) {
        set<vector<PII>> s;
        for (int i = 0; i < grid.size(); ++i) {
            for (int j = 0; j < grid[0].size(); ++j) {
                if (grid[i][j]) {
                    vector<PII> shape;
                    dfs(i, j, grid, shape);
                    // 对每座新发现的岛屿计算旋转/翻转规范化签名并存入有序集合去重
                    s.insert(normalize(shape));
                }
            }
        }
        return s.size();
    }

    vector<PII> normalize(vector<PII>& shape) {
        vector<vector<PII>> shapes(8);
        for (auto& e : shape) {
            int i = e.first, j = e.second;
            // 生成当前坐标在 8 种旋转与翻转对称下的全部映射坐标
            shapes[0].push_back({i, j});
            shapes[1].push_back({i, -j});
            shapes[2].push_back({-i, j});
            shapes[3].push_back({-i, -j});
            shapes[4].push_back({j, i});
            shapes[5].push_back({j, -i});
            shapes[6].push_back({-j, -i});
            shapes[7].push_back({-j, i});
        }
        for (auto& e : shapes) {
            // 各变换内部排序后平移使首点落在原点 (0, 0)
            sort(e.begin(), e.end());
            for (int k = e.size() - 1; k >= 0; --k) {
                e[k].first -= e[0].first;
                e[k].second -= e[0].second;
            }
        }
        // 取 8 种规范化点集中字典序最小者作为唯一代表
        sort(shapes.begin(), shapes.end());
        return shapes[0];
    }

    void dfs(int i, int j, vector<vector<int>>& grid, vector<PII>& shape) {
        // DFS 收集四连通陆地坐标并将已访问格置 0
        shape.push_back({i, j});
        grid[i][j] = 0;
        vector<int> dirs = {-1, 0, 1, 0, -1};
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k], y = j + dirs[k + 1];
            if (x >= 0 && x < grid.size() && y >= 0 && y < grid[0].size() && grid[x][y] == 1)
                dfs(x, y, grid, shape);
        }
    }
};