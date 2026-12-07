// clang-format off
// ============================================================================
// 2092. 找出知晓秘密的所有专家 - 方法一：按时间分组 + BFS 图遍历
//
// 【题目描述】
// 给你一个整数 n ，表示有 n 个专家从 0 到 n - 1 编号。另外给你一个下标从 0 开始的二维整数数组 meetings ，其中 meetings[i] = [x_i, y_i, time_i] 表示专家 x_i 和专家 y_i 在时间 time_i 要开一场会。一个专家可以同时参加 多场会议 。最后，给你一个整数 firstPerson 。
//
// 专家 0 有一个 秘密 ，最初，他在时间 0 将这个秘密分享给了专家 firstPerson 。接着，这个秘密会在每次有知晓这个秘密的专家参加会议时进行传播。更正式的表达是，每次会议，如果专家 x_i 在时间 time_i 时知晓这个秘密，那么他将会与专家 y_i 分享这个秘密，反之亦然。
//
// 秘密共享是 瞬时发生 的。也就是说，在同一时间，一个专家不光可以接收到秘密，还能在其他会议上与其他专家分享。
//
// 在所有会议都结束之后，返回所有知晓这个秘密的专家列表。你可以按 任何顺序 返回答案。
//
// 示例 1：
//
// 输入：n = 6, meetings = [[1,2,5],[2,3,8],[1,5,10]], firstPerson = 1
// 输出：[0,1,2,3,5]
// 解释：
// 时间 0 ，专家 0 将秘密与专家 1 共享。
// 时间 5 ，专家 1 将秘密与专家 2 共享。
// 时间 8 ，专家 2 将秘密与专家 3 共享。
// 时间 10 ，专家 1 将秘密与专家 5 共享。
// 因此，在所有会议结束后，专家 0、1、2、3 和 5 都将知晓这个秘密。
//
// 示例 2：
//
// 输入：n = 4, meetings = [[3,1,3],[1,2,2],[0,3,3]], firstPerson = 3
// 输出：[0,1,3]
// 解释：
// 时间 0 ，专家 0 将秘密与专家 3 共享。
// 时间 2 ，专家 1 与专家 2 都不知晓这个秘密。
// 时间 3 ，专家 3 将秘密与专家 0 和专家 1 共享。
// 因此，在所有会议结束后，专家 0、1 和 3 都将知晓这个秘密。
//
// 示例 3：
//
// 输入：n = 5, meetings = [[3,4,2],[1,2,1],[2,3,1]], firstPerson = 1
// 输出：[0,1,2,3,4]
// 解释：
// 时间 0 ，专家 0 将秘密与专家 1 共享。
// 时间 1 ，专家 1 将秘密与专家 2 共享，专家 2 将秘密与专家 3 共享。
// 注意，专家 2 可以在收到秘密的同一时间分享此秘密。
// 时间 2 ，专家 3 将秘密与专家 4 共享。
// 因此，在所有会议结束后，专家 0、1、2、3 和 4 都将知晓这个秘密。
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - 1 <= meetings.length <= 10^5
//
// - meetings[i].length == 3
//
// - 0 <= x_i, y_i <= n - 1
//
// - x_i != y_i
//
// - 1 <= time_i <= 10^5
//
// - 1 <= firstPerson <= n - 1
//
// 【算法思路】
// 1. 秘密共享在同一时刻是瞬时且可传递的，但不同时刻之间不会逆向传播。因此先将所有会议按时间 time 升序排序。
// 2. 维护布尔数组 vis 表示每位专家是否已知晓秘密，初始 vis[0] = vis[firstPerson] = true。
// 3. 双指针 [i, j] 切分出同一时刻的所有会议，建立该时刻的临时无向图 g 并收集参与者集合 s；将 s 中所有已知情者入队，执行 BFS 将同一连通分量内的专家全部标记为知情，再推进到下一时刻。
//
// 【图示推演】
// n = 6, firstPerson = 1, 初始 vis = {0, 1}
// 按时间分组处理 meetings:
//   t = 5:  边 (1,2)   -> 1 已知情 -> BFS 传播至 2, vis = {0, 1, 2}
//   t = 8:  边 (2,3)   -> 2 已知情 -> BFS 传播至 3, vis = {0, 1, 2, 3}
//   t = 10: 边 (1,5)   -> 1 已知情 -> BFS 传播至 5, vis = {0, 1, 2, 3, 5}
//
// 【复杂度分析】
// 时间复杂度：O(m log m + n)，其中 m 为会议数、n 为专家数，排序耗时 O(m log m)，每条会议边建图与 BFS 仅处理常数次。
// 空间复杂度：O(m + n)，用于存储临时图、队列及访问数组。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findAllPeople(int n, int[][] meetings, int firstPerson) {
        boolean[] vis = new boolean[n];
        vis[0] = true;
        vis[firstPerson] = true;
        int m = meetings.length;
        // 按会议时间升序排序
        Arrays.sort(meetings, Comparator.comparingInt(a -> a[2]));
        for (int i = 0; i < m;) {
            int j = i;
            // 双指针定位同一时刻的会议区间 [i, j]
            for (; j + 1 < m && meetings[j + 1][2] == meetings[i][2];) {
                ++j;
            }
            Map<Integer, List<Integer>> g = new HashMap<>();
            Set<Integer> s = new HashSet<>();
            for (int k = i; k <= j; ++k) {
                int x = meetings[k][0], y = meetings[k][1];
                // 建立当前时刻的临时无向图并收集参与者
                g.computeIfAbsent(x, key -> new ArrayList<>()).add(y);
                g.computeIfAbsent(y, key -> new ArrayList<>()).add(x);
                s.add(x);
                s.add(y);
            }
            Deque<Integer> q = new ArrayDeque<>();
            for (int u : s) {
                if (vis[u]) {
                    q.offer(u);
                }
            }
            // 多源 BFS 从已知情者出发传播秘密
            while (!q.isEmpty()) {
                int u = q.poll();
                for (int v : g.getOrDefault(u, List.of())) {
                    if (!vis[v]) {
                        vis[v] = true;
                        q.offer(v);
                    }
                }
            }
            i = j + 1;
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (vis[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}
