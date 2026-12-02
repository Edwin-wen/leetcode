// clang-format off
// ============================================================================
// 733. 图像渲染 - 方法二：广度优先搜索 (BFS)
//
// 【算法思路】
// 先检查初始颜色 oc = image[sr][sc] 是否已等于 color，若相等直接返回避免死循环。
// 将起点 (sr, sc) 染色为 color 并入队，随后不断弹出队首坐标，检查上下左右四个邻居。
// 若邻居在网格范围内且颜色仍为 oc，则在入队前立刻将其染色为 color（入队即标记，防止同一格子被多次入队）。
//
// 【图示推演】
// image = [[1,1,1],[1,1,0],[1,0,1]], (1,1) 染 2 入队
// 第 1 层弹出 (1,1): 同色邻居 (0,1), (1,0) 染 2 入队
// 第 2 层弹出 (0,1),(1,0): 邻居 (0,0), (0,2), (2,0) 染 2 入队
// 第 3 层弹出剩余节点无新同色邻居，队列清空 -> [[2,2,2],[2,2,0],[2,0,1]]
//
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)（队列空间），其中 m、n 为图像行数和列数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> floodFill(vector<vector<int>>& image, int sr, int sc, int color) {
        // 若起点颜色已经等于 color，无需遍历直接返回
        if (image[sr][sc] == color) {
            return image;
        }
        int oc = image[sr][sc];
        // 起点先染成 color 再入队，防止后续被邻居重复入队
        image[sr][sc] = color;
        queue<pair<int, int>> q;
        q.push({sr, sc});
        int dirs[5] = {-1, 0, 1, 0, -1};
        while (!q.empty()) {
            auto [a, b] = q.front();
            q.pop();
            for (int k = 0; k < 4; ++k) {
                int x = a + dirs[k];
                int y = b + dirs[k + 1];
                // 发现合法且颜色为 oc 的邻格时，先入队并立刻改色标记
                if (x >= 0 && x < image.size() && y >= 0 && y < image[0].size() && image[x][y] == oc) {
                    q.push({x, y});
                    image[x][y] = color;
                }
            }
        }
        return image;
    }
};
