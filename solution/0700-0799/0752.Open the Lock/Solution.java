// clang-format off
// ============================================================================
// 752. 打开转盘锁 - 方法一：朴素 BFS
// 【算法思路】
// 将四位转盘锁的每个状态看作图中的一个节点，每次将任意一位数字加 1 或减 1（0 与 9 环形相连）可视为向 8 个相邻状态连边，求从 「0000」 到 target 的最少旋转次数即无权图最短路问题。
// 使用广度优先搜索（BFS）按层扩展状态：先将所有死亡数字 deadends 放入哈希集合 s 中充当已访问标记，若起点 「0000」 在 s 中则直接无解返回 -1，若目标即 「0000」 则返回 0。每层扩展时步数加 1，首次到达 target 时即得到最小旋转次数。
// 【图示推演】
// 以 deadends = [「8888」], target = 「0009」 为例：
// 第 0 层队列：[「0000」]，已访问 = {「8888」, 「0000」}
// 第 1 层扩展 「0000」 的 8 个邻居：
//   「9000」, 「1000」, 「0900」, 「0100」, 「0090」, 「0010」, 「0009」, 「0001」
//   命中 target = 「0009」，返回层数 ans = 1。
// 【复杂度分析】
// 时间复杂度：O(b^d * d^2 + m * d)，其中 b = 10 为进制，d = 4 为拨轮位数，m 为 deadends 长度。
// 空间复杂度：O(b^d * d + m * d)，哈希集合与队列最多存储 10^4 个长度为 4 的状态字符串。
// ============================================================================
// clang-format on

class Solution {
    public int openLock(String[] deadends, String target) {
        if ("0000".equals(target)) {
            return 0;
        }
        // 死亡数字集合同时用于记录已访问状态
        Set<String> s = new HashSet<>(Arrays.asList(deadends));
        if (s.contains("0000")) {
            return -1;
        }
        Deque<String> q = new ArrayDeque<>();
        q.offer("0000");
        s.add("0000");
        int ans = 0;
        while (!q.isEmpty()) {
            // 当前层所有状态步数统一加 1
            ++ans;
            for (int n = q.size(); n > 0; --n) {
                String p = q.poll();
                for (String t : next(p)) {
                    if (target.equals(t)) {
                        return ans;
                    }
                    // 过滤死亡数字与已访问节点，新节点入队
                    if (!s.contains(t)) {
                        q.offer(t);
                        s.add(t);
                    }
                }
            }
        }
        return -1;
    }

    private List<String> next(String t) {
        List res = new ArrayList<>();
        char[] chars = t.toCharArray();
        for (int i = 0; i < 4; ++i) {
            char c = chars[i];
            // 拨轮减 1（0 环形回绕至 9）
            chars[i] = c == '0' ? '9' : (char) (c - 1);
            res.add(String.valueOf(chars));
            chars[i] = c == '9' ? '0' : (char) (c + 1);
            res.add(String.valueOf(chars));
            chars[i] = c;
        }
        return res;
    }
}