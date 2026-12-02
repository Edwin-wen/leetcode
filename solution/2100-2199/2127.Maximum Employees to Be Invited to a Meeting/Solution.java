// clang-format off
// ============================================================================
// 2127. 参加会议的最多员工数 - 方法一：图的最大环 + 最长链
// 【算法思路】
// 每位员工恰有一条出边指向喜欢的员工，因此有向图由若干互不相交的基环内向树组成。圆桌安排只有两种合法形态：
// 1）选取一个长度 >= 3 的最大环单独入座；2）选取所有长度为 2 的互喜欢二元环，每个端点各接上指向它的最长入链，且多个二元环组件可以同时入座。通过遍历找最大环、拓扑排序求各点最长入链 dist，取两者较大值。
// 【图示推演】
// 以 favorite = [2, 2, 1, 2] 为例 (0->2, 3->2, 1<->2)：
//   二元环: 1 <-> 2，指向 2 的最长链为 0->2 (或 3->2)，故 dist[2] = 2, dist[1] = 1
//   所有二元环贡献和 = dist[1] + dist[2] = 1 + 2 = 3
//   最大环长 = 2，最终答案 = max(2, 3) = 3
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为员工数量。
// ============================================================================
// clang-format on

class Solution {
    public int maximumInvitations(int[] favorite) {
        // 取「最大环长度」与「所有二元环及其最长入链之和」的较大值
        return Math.max(maxCycle(favorite), topologicalSort(favorite));
    }

    private int maxCycle(int[] fa) {
        int n = fa.length;
        boolean[] vis = new boolean[n];
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (vis[i]) {
                continue;
            }
            List<Integer> cycle = new ArrayList<>();
            int j = i;
            while (!vis[j]) {
                cycle.add(j);
                vis[j] = true;
                j = fa[j];
            }
            for (int k = 0; k < cycle.size(); ++k) {
                // 若终点 j 在本次路径 cycle 中，则形成长度为 cycle.size() - k 的环
                if (cycle.get(k) == j) {
                    ans = Math.max(ans, cycle.size() - k);
                }
            }
        }
        return ans;
    }

    private int topologicalSort(int[] fa) {
        int n = fa.length;
        int[] indeg = new int[n];
        int[] dist = new int[n];
        Arrays.fill(dist, 1);
        for (int v : fa) {
            indeg[v]++;
        }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }
        int ans = 0;
        while (!q.isEmpty()) {
            int i = q.pollFirst();
            // 拓扑剥离非环节点，递推更新指向 fa[i] 的最长链长度
            dist[fa[i]] = Math.max(dist[fa[i]], dist[i] + 1);
            if (--indeg[fa[i]] == 0) {
                q.offer(fa[i]);
            }
        }
        for (int i = 0; i < n; ++i) {
            if (i == fa[fa[i]]) {
                ans += dist[i];
            }
        }
        return ans;
    }
}