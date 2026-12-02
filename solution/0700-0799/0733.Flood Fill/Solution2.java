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
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        // 原始颜色等于目标颜色时直接返回原数组
        if (image[sr][sc] == color) {
            return image;
        }
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {sr, sc});
        int oc = image[sr][sc];
        // 入队前将起点涂成 color，充当访问标记
        image[sr][sc] = color;
        int[] dirs = {-1, 0, 1, 0, -1};
        while (!q.isEmpty()) {
            int[] p = q.poll();
            int i = p[0], j = p[1];
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                // 对边界内颜色仍为 oc 的邻格执行入队与即时着色
                if (x >= 0 && x < image.length && y >= 0 && y < image[0].length
                    && image[x][y] == oc) {
                    q.offer(new int[] {x, y});
                    image[x][y] = color;
                }
            }
        }
        return image;
    }
}