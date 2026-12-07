// clang-format off
// ============================================================================
// 1197. 进击的骑士 - 方法二：双向 BFS
// 【题目描述】
// 一个坐标可以从 -infinity 延伸到 +infinity 的 无限大的 棋盘上，你的 骑士 驻扎在坐标为 [0, 0] 的方格里。
//
// 骑士的走法和中国象棋中的马相似，走 “日” 字：即先向左（或右）走 1 格，再向上（或下）走 2 格；或先向左（或右）走 2 格，再向上（或下）走 1 格。
//
// 每次移动，他都可以按图示八个方向之一前进。
//
// [图示见题面]
//
// 返回 骑士前去征服坐标为 [x, y] 的部落所需的最小移动次数 。本题确保答案是一定存在的。
//
// 示例 1：
//
// 输入：x = 2, y = 1
// 输出：1
// 解释：[0, 0] → [2, 1]
//
// 示例 2：
//
// 输入：x = 5, y = 5
// 输出：4
// 解释：[0, 0] → [2, 1] → [4, 2] → [3, 4] → [5, 5]
//
// 提示：
//
// - -300 <= x, y <= 300
//
// - 0 <= |x| + |y| <= 300
//
// 【算法思路】
// 1. 维护从起点 (0, 0) 与终点 (x, y) 同时出发的两个队列 q1、q2，以及对应的已访问步数映射 m1、m2。
// 2. 每次优先扩展节点数较少的一侧队列一整层，若扩展出的新坐标已存在于另一侧的映射中，则两侧相遇，返回两段步数之和。
// 【图示推演】
// 起点 (0,0) -> q1, 终点 (5,5) -> q2
// 两侧交替扩展更小队列，各自记录到起点/终点的步数 m1、m2
// 当某步扩展到交点 p 使 p 同时属于 m1 与 m2 时，最短步数 = step + 1 + m2[p] = 4
// 【复杂度分析】
// 时间复杂度：O((|x| + |y|)^2)，实际扩展节点数远少于单向 BFS；空间复杂度：O((|x| + |y|)^2)。
// ============================================================================
// clang-format on

class Solution {
    private int n = 700;

    public int minKnightMoves(int x, int y) {
        if (x == 0 && y == 0) {
            return 0;
        }
        x += 310;
        y += 310;
        Map<Integer, Integer> m1 = new HashMap<>();
        Map<Integer, Integer> m2 = new HashMap<>();
        m1.put(310 * n + 310, 0);
        m2.put(x * n + y, 0);
        Queue<int[]> q1 = new ArrayDeque<>();
        Queue<int[]> q2 = new ArrayDeque<>();
        q1.offer(new int[] {310, 310});
        q2.offer(new int[] {x, y});
        while (!q1.isEmpty() && !q2.isEmpty()) {
            // 优先从较小的队列扩展一层，降低搜索空间
            int t = q1.size() <= q2.size() ? extend(m1, m2, q1) : extend(m2, m1, q2);
            if (t != -1) {
                return t;
            }
        }
        return -1;
    }

    private int extend(Map<Integer, Integer> m1, Map<Integer, Integer> m2, Queue<int[]> q) {
        int[][] dirs = {{-2, 1}, {-1, 2}, {1, 2}, {2, 1}, {2, -1}, {1, -2}, {-1, -2}, {-2, -1}};
        for (int k = q.size(); k > 0; --k) {
            int[] p = q.poll();
            int step = m1.get(p[0] * n + p[1]);
            for (int[] dir : dirs) {
                int x = p[0] + dir[0];
                int y = p[1] + dir[1];
                if (m1.containsKey(x * n + y)) {
                    continue;
                }
                // 若另一侧已记录该坐标，则两侧相遇返回总步数
                if (m2.containsKey(x * n + y)) {
                    return step + 1 + m2.get(x * n + y);
                }
                // 记录当前侧到达新坐标的步数并入队
                m1.put(x * n + y, step + 1);
                q.offer(new int[] {x, y});
            }
        }
        return -1;
    }
}