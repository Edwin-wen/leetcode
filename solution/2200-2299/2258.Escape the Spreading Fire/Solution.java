// clang-format off
// ============================================================================
// 2258. 逃离火灾 - 方法一：二分答案 + 多源 BFS
// 【题目描述】
// 给你一个下标从 0 开始大小为 m x n 的二维整数数组 grid ，它表示一个网格图。每个格子为下面 3 个值之一：
//
// - 0 表示草地。
//
// - 1 表示着火的格子。
//
// - 2 表示一座墙，你跟火都不能通过这个格子。
//
// 一开始你在最左上角的格子 (0, 0) ，你想要到达最右下角的安全屋格子 (m - 1, n - 1) 。每一分钟，你可以移动到 相邻 的草地格子。每次你移动 之后 ，着火的格子会扩散到所有不是墙的 相邻 格子。
//
// 请你返回你在初始位置可以停留的 最多 分钟数，且停留完这段时间后你还能安全到达安全屋。如果无法实现，请你返回 -1 。如果不管你在初始位置停留多久，你 总是 能到达安全屋，请你返回 10^9 。
//
// 注意，如果你到达安全屋后，火马上到了安全屋，这视为你能够安全到达安全屋。
//
// 如果两个格子有共同边，那么它们为 相邻 格子。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：grid = [[0,2,0,0,0,0,0],[0,0,0,2,2,1,0],[0,2,0,0,1,2,0],[0,0,2,2,2,0,2],[0,0,0,0,0,0,0]]
// 输出：3
// 解释：上图展示了你在初始位置停留 3 分钟后的情形。
// 你仍然可以安全到达安全屋。
// 停留超过 3 分钟会让你无法安全到达安全屋。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：grid = [[0,0,0,0],[0,1,2,0],[0,2,0,0]]
// 输出：-1
// 解释：上图展示了你马上开始朝安全屋移动的情形。
// 火会蔓延到你可以移动的所有格子，所以无法安全到达安全屋。
// 所以返回 -1 。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：grid = [[0,0,0],[2,2,0],[1,2,0]]
// 输出：1000000000
// 解释：上图展示了初始网格图。
// 注意，由于火被墙围了起来，所以无论如何你都能安全到达安全屋。
// 所以返回 10^9 。
//
// 提示：
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 2 <= m, n <= 300
//
// - 4 <= m * n <= 2 * 10^4
//
// - grid[i][j] 是 0 ，1 或者 2 。
//
// - grid[0][0] == grid[m - 1][n - 1] == 0
//
// 【算法思路】
// 若在起点停留 t 分钟后仍能安全到达终点，则停留更短时间也一定可行，答案具有单调性，可在 [-1, m * n] 上二分最大停留时间。
// 判定 check(t)：先用多源 BFS 让火蔓延 t 分钟（若起点着火则直接失败）；随后人与火按分钟同步 BFS——每轮人先向未着火的相邻草地扩展一层，若到达安全屋 (m-1, n-1) 立即返回 true（允许与火同分钟抵达终点），本层结束后火再蔓延一分钟。
// 若二分结果 l == m * n，说明停留任意久都能到达，按题意返回 10^9；否则返回 l。
// 【图示推演】
// 二分上界 r = m * n, 下界 l = -1：
//   check(mid):
//     1. 火队列 q1 先执行 mid 次 spread -> 若 fire[0][0] 则返回 false
//     2. 人队列 q2 从 (0,0) 出发：每轮先扩展人一层（先跳过已着火格子，抵达 (m-1,n-1) 即成功），再执行一次 spread(q1)
//   若 l == m * n 返回 10^9，否则返回 l。
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，二分次数 O(log(mn))，每次 check 的 BFS 复杂度为 O(mn)。
// 空间复杂度：O(mn)，用于存储火势标记数组、访问标记数组及 BFS 队列。
// ============================================================================
// clang-format on

class Solution {
    private int[][] grid;
    private boolean[][] fire;
    private boolean[][] vis;
    private final int[] dirs = {-1, 0, 1, 0, -1};
    private int m;
    private int n;

    public int maximumMinutes(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        this.grid = grid;
        fire = new boolean[m][n];
        vis = new boolean[m][n];
        int l = -1, r = m * n;
        // 二分查找最大可行停留时间，上界 m*n 表示可无限停留
        while (l < r) {
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l == m * n ? 1000000000 : l;
    }

    private boolean check(int t) {
        for (int i = 0; i < m; ++i) {
            Arrays.fill(fire[i], false);
            Arrays.fill(vis[i], false);
        }
        Deque<int[]> q1 = new ArrayDeque<>();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    q1.offer(new int[] {i, j});
                    fire[i][j] = true;
                }
            }
        }
        // 先让火蔓延 t 分钟模拟在起点停留
        for (; t > 0 && !q1.isEmpty(); --t) {
            q1 = spread(q1);
        }
        if (fire[0][0]) {
            return false;
        }
        Deque<int[]> q2 = new ArrayDeque<>();
        q2.offer(new int[] {0, 0});
        vis[0][0] = true;
        // 人与火同步按层 BFS：人先走一步，每轮结束后火再扩散
        for (; !q2.isEmpty(); q1 = spread(q1)) {
            for (int d = q2.size(); d > 0; --d) {
                int[] p = q2.poll();
                if (fire[p[0]][p[1]]) {
                    continue;
                }
                for (int k = 0; k < 4; ++k) {
                    int x = p[0] + dirs[k], y = p[1] + dirs[k + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && !fire[x][y] && !vis[x][y]
                        && grid[x][y] == 0) {
                        if (x == m - 1 && y == n - 1) {
                            return true;
                        }
                        vis[x][y] = true;
                        q2.offer(new int[] {x, y});
                    }
                }
            }
        }
        return false;
    }

    // spread：将当前着火边界向外扩散一分钟
    private Deque<int[]> spread(Deque<int[]> q) {
        Deque<int[]> nq = new ArrayDeque<>();
        while (!q.isEmpty()) {
            int[] p = q.poll();
            for (int k = 0; k < 4; ++k) {
                int x = p[0] + dirs[k], y = p[1] + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && !fire[x][y] && grid[x][y] == 0) {
                    fire[x][y] = true;
                    nq.offer(new int[] {x, y});
                }
            }
        }
        return nq;
    }
}