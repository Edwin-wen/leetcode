// clang-format off
// ============================================================================
// 2204. 无向图中到环的距离 - 方法一：拓扑排序（剥洋葱）
// 【算法思路】
// 连通无向图恰有一个环（基环树），即一个环上挂着若干棵树。度为 1 的节点一定不在环上，通过类似拓扑排序的方式从外向内逐层剥离度为 1 的叶子节点。
// 剥离节点 i 时，将其唯一邻居 j 记录为更靠近环的父节点 f[i] = j，并按删除顺序存入 seq；删完所有树枝后，剩下的节点恰好都在环上（距离初始化为 0）。最后逆序遍历 seq，按 ans[i] = ans[f[i]] + 1 递推还原每个树节点到环的最短距离。
// 【图示推演】
// 以环 1-2-4-3-1 外挂 0-1 和 6-5-2 为例：
// 初始度为 1 入队：q = [0, 6]
// 剥 0 -> f[0]=1；剥 6 -> f[6]=5，5 度变 1 入队；剥 5 -> f[5]=2
// seq = [0, 6, 5]，环上点 {1,2,3,4} 的 ans 保持 0
// 逆序回填：ans[5]=ans[2]+1=1，ans[6]=ans[5]+1=2，ans[0]=ans[1]+1=1
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点和每条边均只处理常数次。
// 空间复杂度：O(n)，用于邻接表、队列、父指针数组 f 和删除序列 seq。
// ============================================================================
// clang-format on

class Solution {
    public int[] distanceToCycle(int n, int[][] edges) {
        Set<Integer>[] g = new Set[n];
        Arrays.setAll(g, k -> new HashSet<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        Deque<Integer> q = new ArrayDeque<>();
        // 将所有度为 1 的非环叶子节点加入队列
        for (int i = 0; i < n; ++i) {
            if (g[i].size() == 1) {
                q.offer(i);
            }
        }
        int[] f = new int[n];
        Deque<Integer> seq = new ArrayDeque<>();
        while (!q.isEmpty()) {
            int i = q.poll();
            seq.push(i);
            for (int j : g[i]) {
                // 剥离节点 i 并记录其朝向环的父节点 f[i]
                g[j].remove(i);
                f[i] = j;
                if (g[j].size() == 1) {
                    q.offer(j);
                }
            }
        }
        int[] ans = new int[n];
        while (!seq.isEmpty()) {
            int i = seq.pop();
            // 利用栈 seq 逆序弹出，由环向外计算距离 ans[i] = ans[f[i]] + 1
            ans[i] = ans[f[i]] + 1;
        }
        return ans;
    }
}