// clang-format off
// ============================================================================
// 841. 钥匙和房间 - 方法二：广度优先搜索（BFS）
// 【算法思路】
// 同样将房间与钥匙抽象为有向图的可达性判定问题，改用队列执行广度优先搜索，避免长链递归深度过大。
// 初始将 0 号房间入队，每次出队房间 i：若已访问则跳过，否则标记为已访问、计数加 1，并将 rooms[i] 中的全部钥匙对应房间加入队尾。
// 队列为空后，检查访问过的房间总数是否等于 n。
// 【图示推演】
// 以 rooms = [[1], [2], [3], []] 为例：
//   初始队列 q=[0]
//   弹出 0 -> 标记 0, 入队 1 -> 弹出 1 -> 标记 1, 入队 2
//   弹出 2 -> 标记 2, 入队 3 -> 弹出 3 -> 标记 3，共访问 4 == n，返回 true。
// 【复杂度分析】
// 时间复杂度：O(n + m)，n 为房间数，m 为钥匙总数。
// 空间复杂度：O(n + m)（队列中可能存在重复入队的钥匙，vis 数组占 O(n)）。
// ============================================================================
// clang-format on

class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] vis = new boolean[n];
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(0);
        int cnt = 0;
        while (!q.isEmpty()) {
            int i = q.poll();
            // 若已访问过则跳过，避免重复入队展开
            if (vis[i]) {
                continue;
            }
            vis[i] = true;
            ++cnt;
            for (int j : rooms.get(i)) {
                // 将当前房间的钥匙对应房间加入队列
                q.offer(j);
            }
        }
        // 判断是否访问了全部 n 个房间
        return cnt == n;
    }
}
