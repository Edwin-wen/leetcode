// clang-format off
// ============================================================================
// 3383. 施法所需最低符文数量 - 方法一：BFS 闭包 + 逆后序贪心
// 【题目描述】
// Alice 刚刚从巫师学校毕业，并且希望施展一个魔法咒语来庆祝。魔法咒语包含某些需要集中魔力的焦点，其中一些焦点含有作为咒语能量源的魔法水晶。焦点可以通过 有向符文 进行连接，这些符文将魔力流从一个焦点传输到另一个焦点。
//
// 给定一个整数 n 表示焦点的数量，以及一个整数数组 crystals，其中 crystals[i] 表示有魔法水晶的焦点。同时给定两个整数数组 flowFrom 和 flowTo，表示存在的 有向符文。第 i^th 个符文允许魔力流从焦点 flowFrom[i] 传输到焦点 flowTo[i]。
//
// 你需要找到 Alice 必须添加到她的咒语中的定向符文数量，使得每个焦点要么：
//
// - 包含 一个魔法水晶。
//
// - 从其它焦点 接收 魔力流。
//
// 返回她所需要添加的 最少 有向符文数量。
//
// 示例 1：
//
// 输入：n = 6, crystals = [0], flowFrom = [0,1,2,3], flowTo = [1,2,3,0]
//
// 输出：2
//
// 解释：
//
// [图示见题面]
//
// 添加两个有向符文：
//
// - 从焦点 0 到焦点 4。
//
// - 从焦点 0 到焦点 5。
//
// 示例 2：
//
// 输入：n = 7, crystals = [3,5], flowFrom = [0,1,2,3,5], flowTo = [1,2,0,4,6]
//
// 输出：1
//
// 解释：
//
// [图示见题面]
//
// 添加从焦点 4 到焦点 2 的有向符文。
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - 1 <= crystals.length <= n
//
// - 0 <= crystals[i] <= n - 1
//
// - 1 <= flowFrom.length == flowTo.length <= min(2 * 10^5, (n * (n - 1)) / 2)
//
// - 0 <= flowFrom[i], flowTo[i] <= n - 1
//
// - flowFrom[i] != flowTo[i]
//
// - 所有的有向符文 互不相同。
//
// 【算法思路】
// 先从所有魔法水晶 crystals 出发做多源 BFS，将所有已能接收到魔力的焦点标记为 vis = 1。
// 对剩余未点亮的节点执行 DFS，标记 vis = 2 并记录后序遍历序列 seq；逆序遍历 seq（等价于在缩点后的 DAG 上按拓扑序从源点开始处理），每遇到仍未点亮（vis == 2）的节点，就必须向其添加 1 条新符文，再从该点 BFS 点亮其所有可达节点。
// 【图示推演】
// 示例 2: n=7, crystals=[3,5], 边 0->1->2->0, 3->4, 5->6
// 1. 多源 BFS(3, 5) 点亮 {3, 4, 5, 6} (vis=1)
// 2. 剩余 {0, 1, 2} 做 DFS 得后序 seq = [2, 1, 0] (vis=2)
// 3. 逆序遍历 seq: 遇到 0 (vis==2) -> ans++(=1), BFS(0) 点亮 {0, 1, 2}
// 4. 后续 1, 2 已是 vis==1 跳过 -> 返回 1
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为节点数，m 为边数，每个点最多被 BFS 和 DFS 各访问一次。空间复杂度：O(n + m)。
// ============================================================================
// clang-format on

class Solution {
    private int[] vis;
    private List<Integer>[] g;
    private List<Integer> seq = new ArrayList<>();

    public int minRunesToAdd(int n, int[] crystals, int[] flowFrom, int[] flowTo) {
        g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int i = 0; i < flowFrom.length; ++i) {
            g[flowFrom[i]].add(flowTo[i]);
        }
        Deque<Integer> q = new ArrayDeque<>();
        vis = new int[n];
        for (int i : crystals) {
            vis[i] = 1;
            q.offer(i);
        }
        // 从所有初始水晶做多源 BFS 标记已点亮区域
        bfs(q);
        // 对未点亮节点做 DFS 并记录完成序 seq
        for (int i = 0; i < n; ++i) {
            if (vis[i] == 0) {
                dfs(i);
            }
        }
        int ans = 0;
        // 逆序遍历完成序，每次遇到未点亮节点则加符文并 BFS 扩展
        for (int i = seq.size() - 1; i >= 0; --i) {
            int a = seq.get(i);
            if (vis[a] == 2) {
                vis[a] = 1;
                q.clear();
                q.offer(a);
                bfs(q);
                ++ans;
            }
        }
        return ans;
    }

    private void bfs(Deque<Integer> q) {
        while (!q.isEmpty()) {
            int a = q.poll();
            for (int b : g[a]) {
                if (vis[b] == 1) {
                    continue;
                }
                vis[b] = 1;
                q.offer(b);
            }
        }
    }

    private void dfs(int a) {
        vis[a] = 2;
        for (int b : g[a]) {
            if (vis[b] > 0) {
                continue;
            }
            dfs(b);
        }
        seq.add(a);
    }
}
