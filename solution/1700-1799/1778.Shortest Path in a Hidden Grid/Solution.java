// clang-format off
// ============================================================================
// 1778. 未知网格中的最短路径 - 方法一：DFS 建图 + BFS 求最短路
//
// 【算法思路】
// 网格布局未知，只能通过 GridMaster 接口逐步探测。设机器人初始位置为相对坐标 (0, 0)。
// 第一阶段使用 DFS 探索所有可达格子：向四个方向尝试 canMove，未访问则 move 过去递归探索，返回时向相反方向 (k + 2) % 4 移动实现回溯，将所有可达坐标存入集合 vis 并记录终点 target。
// 第二阶段若未发现终点则返回 -1；否则在已知可达集合 vis 上从 (0, 0) 出发执行按层 BFS，首次到达 target 的层数即为最短路径长度。
//
// 【图示推演】
// 相对坐标探测过程示例：
//   起点 (0,0) -> canMove('R') 为真 -> move('R') 到 (0,1) 加入 vis
//   若 (0,1) 处 isTarget() 为真 -> 记录 target=(0,1)
//   回溯 move('L') 返回 (0,0)，继续探索其余方向
//   建图完成后从 (0,0) 在 vis 上 BFS -> 第 1 层即达 target，返回 1
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，DFS 探索与 BFS 搜索每个可达格子最多各访问一次。
// 空间复杂度：O(m * n)，用于存储可达集合 vis、DFS 递归栈及 BFS 队列。
// ============================================================================
// clang-format on

/**
 * // This is the GridMaster's API interface.
 * // You should not implement it, or speculate about its implementation
 * class GridMaster {
 *     boolean canMove(char direction);
 *     void move(char direction);
 *     boolean isTarget();
 * }
 */

class Solution {
    private int[] target;
    private GridMaster master;
    private final int n = 2010;
    private final String s = "URDL";
    private final int[] dirs = {-1, 0, 1, 0, -1};
    private final Set<Integer> vis = new HashSet<>();

    public int findShortestPath(GridMaster master) {
        this.master = master;
        // 阶段一：DFS 探测未知网格，收集所有可达坐标并记录终点
        dfs(0, 0);
        if (target == null) {
            return -1;
        }
        vis.remove(0);
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[] {0, 0});
        for (int ans = 0; !q.isEmpty(); ++ans) {
            for (int m = q.size(); m > 0; --m) {
                var p = q.poll();
                // 阶段二：在已知可达集合上按层 BFS，命中 target 即返回步数
                if (p[0] == target[0] && p[1] == target[1]) {
                    return ans;
                }
                for (int k = 0; k < 4; ++k) {
                    int x = p[0] + dirs[k], y = p[1] + dirs[k + 1];
                    if (vis.remove(x * n + y)) {
                        q.offer(new int[] {x, y});
                    }
                }
            }
        }
        return -1;
    }

    private void dfs(int i, int j) {
        if (master.isTarget()) {
            target = new int[] {i, j};
            return;
        }
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k], y = j + dirs[k + 1];
            if (master.canMove(s.charAt(k)) && vis.add(x * n + y)) {
                // 移动机器人进入相邻格递归探索，回溯时沿反方向退回原格
                master.move(s.charAt(k));
                dfs(x, y);
                master.move(s.charAt((k + 2) % 4));
            }
        }
    }
}