// clang-format off
// ============================================================================
// 675. 为高尔夫比赛砍树 - 方法一：排序 + A* 最短路搜索
//
// 【算法思路】
// 题目要求从 (0, 0) 出发，必须严格按照树高从低到高的顺序砍完所有高度 > 1 的树，且每棵树高度互不相同。因此可以先把所有树收集起来按高度升序排列，总最少步数就等于依次从起点走到第 1 棵树、第 1 棵树走到第 2 棵树……直到最后一棵树的最短路径长度之和；若任意两棵树之间不可达，直接返回 -1。
// 求网格上两点 (start -> end) 的最短步数时，采用 A* 启发式搜索加速：用小根堆代替普通队列，堆中存储优先级 prio = 已走步数 dist + 启发函数 f(state, end)，其中 f 为当前格到目标格的曼哈顿距离 |r1 - r2| + |c1 - c2|。
// 由于曼哈顿距离永远不超过网格上的真实最短步数（满足可采纳性），当目标点 end 首次从堆顶弹出时，即可保证此时 dist[end] 为最短步数。
//
// 【图示推演】
// 示例：forest = [[1, 2, 3], [0, 0, 4], [7, 6, 5]]
// 按树高排序目标点：(0,1)[2] -> (0,2)[3] -> (1,2)[4] -> (2,2)[5] -> (2,1)[6] -> (2,0)[7]
// 依次累加每段最短步数：
// (0,0)->(0,1): 1步 | (0,1)->(0,2): 1步 | (0,2)->(1,2): 1步
// (1,2)->(2,2): 1步 | (2,2)->(2,1): 1步 | (2,1)->(2,0): 1步 -> 总计 6 步
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 * n^2 * log(mn))（最坏情况），共有至多 mn 棵树，每次 A* 搜索最多遍历 mn 个格子并进行堆操作；若用普通 BFS（如 Rust 实现）则为 O(m^2 * n^2)。
// - 空间复杂度：O(m * n)，用于存储距离表、树列表及搜索队列。
// ============================================================================
// clang-format on

class Solution {
    private int[] dist = new int[3600];
    private List<List<Integer>> forest;
    private int m;
    private int n;

    public int cutOffTree(List<List<Integer>> forest) {
        this.forest = forest;
        m = forest.size();
        n = forest.get(0).size();
        List<int[]> trees = new ArrayList<>();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (forest.get(i).get(j) > 1) {
                    trees.add(new int[] {forest.get(i).get(j), i * n + j});
                }
            }
        }
        // 按树的高度升序排序，得到必须依次造访的目标序列
        trees.sort(Comparator.comparingInt(a -> a[0]));
        int ans = 0;
        int start = 0;
        for (int[] tree : trees) {
            int end = tree[1];
            int t = bfs(start, end);
            if (t == -1) {
                return -1;
            }
            ans += t;
            start = end;
        }
        return ans;
    }

    private int bfs(int start, int end) {
        // 使用小根堆按「当前步数 + 曼哈顿估价」驱动 A* 最短路搜索
        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        q.offer(new int[] {f(start, end), start});
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;
        int[] dirs = {-1, 0, 1, 0, -1};
        while (!q.isEmpty()) {
            int state = q.poll()[1];
            // 目标位置首次出堆即代表找到最短路
            if (state == end) {
                return dist[state];
            }
            for (int k = 0; k < 4; ++k) {
                int x = state / n + dirs[k];
                int y = state % n + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && forest.get(x).get(y) > 0) {
                    if (dist[x * n + y] > dist[state] + 1) {
                        dist[x * n + y] = dist[state] + 1;
                        q.offer(new int[] {dist[x * n + y] + f(x * n + y, end), x * n + y});
                    }
                }
            }
        }
        return -1;
    }

    // 计算两点之间的曼哈顿距离作为可采纳估价函数
    private int f(int start, int end) {
        int a = start / n;
        int b = start % n;
        int c = end / n;
        int d = end % n;
        return Math.abs(a - c) + Math.abs(b - d);
    }
}