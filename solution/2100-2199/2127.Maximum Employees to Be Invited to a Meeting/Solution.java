// clang-format off
// ============================================================================
// 2127. 参加会议的最多员工数 - 方法一：图的最大环 + 最长链
// 【题目描述】
// 一个公司准备组织一场会议，邀请名单上有 n 位员工。公司准备了一张 圆形 的桌子，可以坐下 任意数目 的员工。
//
// 员工编号为 0 到 n - 1 。每位员工都有一位 喜欢 的员工，每位员工 当且仅当 他被安排在喜欢员工的旁边，他才会参加会议。每位员工喜欢的员工 不会 是他自己。
//
// 给你一个下标从 0 开始的整数数组 favorite ，其中 favorite[i] 表示第 i 位员工喜欢的员工。请你返回参加会议的 最多员工数目 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：favorite = [2,2,1,2]
// 输出：3
// 解释：
// 上图展示了公司邀请员工 0，1 和 2 参加会议以及他们在圆桌上的座位。
// 没办法邀请所有员工参与会议，因为员工 2 没办法同时坐在 0，1 和 3 员工的旁边。
// 注意，公司也可以邀请员工 1，2 和 3 参加会议。
// 所以最多参加会议的员工数目为 3 。
//
// 示例 2：
//
// 输入：favorite = [1,2,0]
// 输出：3
// 解释：
// 每个员工都至少是另一个员工喜欢的员工。所以公司邀请他们所有人参加会议的前提是所有人都参加了会议。
// 座位安排同图 1 所示：
// - 员工 0 坐在员工 2 和 1 之间。
// - 员工 1 坐在员工 0 和 2 之间。
// - 员工 2 坐在员工 1 和 0 之间。
// 参与会议的最多员工数目为 3 。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：favorite = [3,0,1,4,1]
// 输出：4
// 解释：
// 上图展示了公司可以邀请员工 0，1，3 和 4 参加会议以及他们在圆桌上的座位。
// 员工 2 无法参加，因为他喜欢的员工 1 旁边的座位已经被占领了。
// 所以公司只能不邀请员工 2 。
// 参加会议的最多员工数目为 4 。
//
// 提示：
//
// - n == favorite.length
//
// - 2 <= n <= 10^5
//
// - 0 <= favorite[i] <= n - 1
//
// - favorite[i] != i
//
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