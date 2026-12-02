// clang-format off
// ============================================================================
// 2059. 转化数字的最小运算数 - 方法三：双向 BFS
// 【算法思路】
// 加、减、异或三种运算互为可逆操作，因此可从 start 和 goal 两端同时执行分层 BFS，分别用哈希表 m1、m2 记录两端到达各状态的步数。
// 每轮优先扩展队列较短的一侧以控制搜索树规模；若扩展出的状态 y 已在另一侧哈希表中出现，则两端相遇，直接返回 step + 1 + m2[y]；否则仅将落在 [0, 1000] 内的未访问状态入队。
// 【图示推演】
// 示例：nums = [2, 4, 12], start = 2, goal = 12
//   初始：m1={2:0}, q1=[2]；m2={12:0}, q2=[12]
//   扩展 q1：2+12=14 入队，m1[14]=1
//   扩展 q2：12+2=14 命中 m1[14]=1 -> 返回 0 + 1 + 1 = 2。
// 【复杂度分析】
// 时间复杂度：O(M * n)，双向扩展在平均情况下显著减少实际访问的状态数。
// 空间复杂度：O(M + n)，用于存储双向队列与距离哈希表。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;

    public int minimumOperations(int[] nums, int start, int goal) {
        this.nums = nums;
        Map<Integer, Integer> m1 = new HashMap<>();
        Map<Integer, Integer> m2 = new HashMap<>();
        Deque<Integer> q1 = new ArrayDeque<>();
        Deque<Integer> q2 = new ArrayDeque<>();
        m1.put(start, 0);
        m2.put(goal, 0);
        q1.offer(start);
        q2.offer(goal);
        while (!q1.isEmpty() && !q2.isEmpty()) {
            // 双向 BFS：优先扩展规模较小的队列
            int t = q1.size() <= q2.size() ? extend(m1, m2, q1) : extend(m2, m1, q2);
            if (t != -1) {
                return t;
            }
        }
        return -1;
    }

    private int extend(Map<Integer, Integer> m1, Map<Integer, Integer> m2, Deque<Integer> q) {
        for (int i = q.size(); i > 0; --i) {
            int x = q.poll();
            int step = m1.get(x);
            for (int y : next(x)) {
                if (m1.containsKey(y)) {
                    continue;
                }
                // 若状态 y 在另一侧出现，返回两侧步数之和
                if (m2.containsKey(y)) {
                    return step + 1 + m2.get(y);
                }
                // 仅将 [0, 1000] 内的未访问状态入队
                if (y >= 0 && y <= 1000) {
                    m1.put(y, step + 1);
                    q.offer(y);
                }
            }
        }
        return -1;
    }

    private List<Integer> next(int x) {
        List<Integer> res = new ArrayList<>();
        for (int num : nums) {
            res.add(x + num);
            res.add(x - num);
            res.add(x ^ num);
        }
        return res;
    }
}