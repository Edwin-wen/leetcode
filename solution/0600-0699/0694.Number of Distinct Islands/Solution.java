// clang-format off
// ============================================================================
// 694. 不同岛屿的数量 - 方法一：哈希表 + DFS 路径序列化
//
// 【算法思路】
// 两座岛屿形状相同（仅允许平移，不允许旋转或翻转），等价于以相同扫描顺序（从最上最左起点出发按固定四方向顺序）做深度优先搜索时，所经历的「进入方向」与「回溯退出」轨迹序列完全一致。
// 注意仅记录进入方向不足以区分结构（例如 L 形与拐折分支可能在某个时刻有相同的步数序列，但回溯时机不同），因此必须在进入节点时记录方向编号 k，并在递归退出该节点时再次追加标记（k 或 -k），从而唯一确定一棵 DFS 遍历树。
// 遍历网格遇到未访问陆地 1 时，将其原地置 0 避免重复访问，DFS 收集完路径串后加入哈希集合去重，最终集合大小即为不同岛屿的形状总数。
//
// 【图示推演】
// 示例：两个不同结构的 3 格岛屿（1=上, 2=右, 3=下, 4=左，0=起点）
// 岛 A: [1,1]       -> 0 -> 右(2) -> 下(3) -> 退3 -> 退2 -> 退0 => 路径「023320」
//       [0,1]
// 岛 B: [1,1]       -> 0 -> 右(2) -> 退2 -> 下(3) -> 退3 -> 退0 => 路径「022330」
//       [1,0]
// 两座岛由于回溯位置不同，路径串不同，因此被正确区分为 2 种不同形状
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，网格中每个陆地格子至多被 DFS 访问一次，m、n 为网格行列数。
// - 空间复杂度：O(m * n)，递归栈深度、单次路径缓冲与哈希集合共占用 O(m * n) 空间。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int n;
    private int[][] grid;
    private StringBuilder path = new StringBuilder();

    public int numDistinctIslands(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        this.grid = grid;
        Set<String> paths = new HashSet<>();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    dfs(i, j, 0);
                    // 将当前岛屿的 DFS 轨迹字符串加入 Set 去重
                    paths.add(path.toString());
                    path.setLength(0);
                }
            }
        }
        return paths.size();
    }

    private void dfs(int i, int j, int k) {
        // 原地标记当前陆地为已访问
        grid[i][j] = 0;
        // 记录进入方向 k，配合末尾回溯标记唯一刻画岛屿形状
        path.append(k);
        int[] dirs = {-1, 0, 1, 0, -1};
        for (int h = 1; h < 5; ++h) {
            int x = i + dirs[h - 1];
            int y = j + dirs[h];
            if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                dfs(x, y, h);
            }
        }
        // 退出当前节点时再次追加 k，防止不同分支结构发生碰撞
        path.append(k);
    }
}