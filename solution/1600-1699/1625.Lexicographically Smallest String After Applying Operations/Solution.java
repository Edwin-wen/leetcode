// clang-format off
// ============================================================================
// 1625. 执行操作后字典序最小的字符串 - 方法一：BFS 状态搜索
// 【算法思路】
// 将每个可能得到的字符串视为图中的一个状态节点，每次可施加两种转移：奇数位统一加 a（模 10）得到 t1，或整体向右轮转 b 位得到 t2。
// 由于两种操作均具有较小的有限周期，从初始串 s 出发执行 BFS 并用哈希集合 vis 去重，遍历所有可达状态的同时维护字典序最小的字符串 ans。
// 【图示推演】
// 以 s = 「74」, a = 5, b = 1 为例：
// 队列初态：[「74」], ans = 「74」
// 出队 「74」 -> 累加得 「79」, 轮转得 「47」 入队，ans 更新为 「47」
// 出队 「47」 -> 累加得 「42」 入队 -> 出队 「42」 轮转得 「24」 -> 最终 ans = 「24」
// 【复杂度分析】
// 时间复杂度：O(10^2 * n^2)，可达状态数不超过 100n，每个状态构造与哈希耗时 O(n)。
// 空间复杂度：O(10^2 * n^2)，哈希集合与队列存储所有可达状态。
// ============================================================================
// clang-format on

class Solution {
    public String findLexSmallestString(String s, int a, int b) {
        Deque<String> q = new ArrayDeque<>();
        q.offer(s);
        Set<String> vis = new HashSet<>();
        vis.add(s);
        String ans = s;
        int n = s.length();
        while (!q.isEmpty()) {
            s = q.poll();
            if (ans.compareTo(s) > 0) {
                ans = s;
            }
            char[] cs = s.toCharArray();
            for (int i = 1; i < n; i += 2) {
                // 操作一：奇数位数字加 a 后模 10
                cs[i] = (char) (((cs[i] - '0' + a) % 10) + '0');
            }
            String t1 = String.valueOf(cs);
            // 操作二：字符串向右轮转 b 位
            String t2 = s.substring(n - b) + s.substring(0, n - b);
            for (String t : List.of(t1, t2)) {
                // 去重并将新状态加入 BFS 队列
                if (vis.add(t)) {
                    q.offer(t);
                }
            }
        }
        return ans;
    }
}