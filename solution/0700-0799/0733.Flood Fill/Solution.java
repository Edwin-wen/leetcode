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
    private int[][] image;
    private int oc;
    private int color;
    private final int[] dirs = {-1, 0, 1, 0, -1};

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        oc = image[sr][sc];
        // 若初始像素已是目标色则直接返回原图像
        if (oc == color) {
            return image;
        }
        this.image = image;
        this.color = color;
        dfs(sr, sc);
        return image;
    }

    private void dfs(int i, int j) {
        // 先将当前格子改成新颜色 color，防止四向扩展时走回头路
        image[i][j] = color;
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k], y = j + dirs[k + 1];
            // 合法边界内凡是颜色仍为 oc 的相邻像素继续深度搜索
            if (x >= 0 && x < image.length && y >= 0 && y < image[0].length && image[x][y] == oc) {
                dfs(x, y);
            }
        }
    }
}
