// clang-format off
// ============================================================================
// 752. 打开转盘锁 - 方法二：双向 BFS
// 【算法思路】
// 单向 BFS 在最坏情况下可能扩展近半个状态空间；由于起点 「0000」 和终点 target 均已知，可同时从两端出发进行双向 BFS，在中间相遇时即可拼出最短路径。
// 维护两个队列 q1、q2 及对应的距离哈希表 m1、m2，每轮优先选择元素数量更少的队列向外扩展一层。若扩展出的合法邻居已出现在另一方向的哈希表中，则两方向步数之和加 1 即为最短旋转次数。
// 【图示推演】
// 以起点 「0000」、终点 「0202」 为例：
//   正向 q1: 「0000」(0) -> 「1000」(1) -> 「1100」(2) -> 「1200」(3)
//   反向 q2: 「0202」(0) -> 「1202」(1) -> 「1201」(2) -> 「1200」(3)
//   状态 「1200」 在 m1 和 m2 中相遇，总步数 = 3 + 3 = 6。
// 【复杂度分析】
// 时间复杂度：O(b^d * d^2 + m * d)，双向扩展显著减少实际访问的状态数，其中 b = 10, d = 4。
// 空间复杂度：O(b^d * d + m * d)，用于存储双端队列、距离哈希表与死亡数字集合。
// ============================================================================
// clang-format on

class Solution {
    private String start;
    private String target;
    private Set<String> s = new HashSet<>();

    public int openLock(String[] deadends, String target) {
        if ("0000".equals(target)) {
            return 0;
        }
        start = "0000";
        this.target = target;
        for (String d : deadends) {
            s.add(d);
        }
        if (s.contains(start)) {
            return -1;
        }
        return bfs();
    }

    private int bfs() {
        Map<String, Integer> m1 = new HashMap<>();
        Map<String, Integer> m2 = new HashMap<>();
        Deque<String> q1 = new ArrayDeque<>();
        Deque<String> q2 = new ArrayDeque<>();
        m1.put(start, 0);
        m2.put(target, 0);
        q1.offer(start);
        q2.offer(target);
        while (!q1.isEmpty() && !q2.isEmpty()) {
            // 每次挑选元素更少的队列扩展一层
            int t = q1.size() <= q2.size() ? extend(m1, m2, q1) : extend(m2, m1, q2);
            if (t != -1) {
                return t;
            }
        }
        return -1;
    }

    private int extend(Map<String, Integer> m1, Map<String, Integer> m2, Deque<String> q) {
        for (int n = q.size(); n > 0; --n) {
            String p = q.poll();
            int step = m1.get(p);
            for (String t : next(p)) {
                // 跳过本侧已访问状态与死亡数字
                if (m1.containsKey(t) || s.contains(t)) {
                    continue;
                }
                // 若对侧已到达状态 t，直接拼接两侧步数返回
                if (m2.containsKey(t)) {
                    return step + 1 + m2.get(t);
                }
                m1.put(t, step + 1);
                q.offer(t);
            }
        }
        return -1;
    }

    private List<String> next(String t) {
        List res = new ArrayList<>();
        char[] chars = t.toCharArray();
        for (int i = 0; i < 4; ++i) {
            char c = chars[i];
            chars[i] = c == '0' ? '9' : (char) (c - 1);
            res.add(String.valueOf(chars));
            chars[i] = c == '9' ? '0' : (char) (c + 1);
            res.add(String.valueOf(chars));
            chars[i] = c;
        }
        return res;
    }
}