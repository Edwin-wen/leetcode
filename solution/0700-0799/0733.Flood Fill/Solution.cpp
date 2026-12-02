// clang-format off
// ============================================================================
// 733. 图像渲染 - 方法一：深度优先搜索 (DFS)
//
// 【算法思路】
// 记录起点像素的原始颜色 oc = image[sr][sc]。若 oc == color，说明无需任何修改，直接返回原图即可（也避免了无限递归）。
// 否则从 (sr, sc) 开始 DFS：先把当前格改为新颜色 color（兼作已访问标记，防止重复访问），再枚举上下左右四个方向。
// 若相邻坐标未越界且像素值仍等于原始颜色 oc，则递归渲染该相邻像素。
//
// 【图示推演】
// image = [[1,1,1],[1,1,0],[1,0,1]], sr=1, sc=1, color=2 (oc=1)
// DFS(1,1) -> 染 2, 扩向 (0,1),(2,1)[0跳过],(1,0),(1,2)[0跳过]
// DFS(0,1) -> 染 2 -> DFS(0,0) -> 染 2 -> DFS(1,0) -> 染 2 -> DFS(2,0) -> 染 2; DFS(0,2) -> 染 2
// 结果: [[2,2,2],[2,2,0],[2,0,1]] (右下角 (2,2) 不连通，保持 1)
//
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)（递归调用栈深度），其中 m、n 为图像行数和列数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> floodFill(vector<vector<int>>& image, int sr, int sc, int color) {
        int m = image.size(), n = image[0].size();
        int oc = image[sr][sc];
        // 若起点原色已等于目标色，直接返回以防改色标记失效引发死循环
        if (oc == color) {
            return image;
        }
        const int dirs[5] = {-1, 0, 1, 0, -1};
        auto dfs = [&](this auto&& dfs, int i, int j) -> void {
            // 将当前像素染成目标色 color，同时起到 visited 去重标记作用
            image[i][j] = color;
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                // 仅向未越界且保持原始颜色 oc 的四邻域像素递归扩散
                if (x >= 0 && x < m && y >= 0 && y < n && image[x][y] == oc) {
                    dfs(x, y);
                }
            }
        };
        dfs(sr, sc);
        return image;
    }
};
