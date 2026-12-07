// clang-format off
// ============================================================================
// 3851. 不违反限制的最大请求数 - 方法一：滑动窗口 + 双端队列
// 【算法思路】
// 不同用户的请求互不影响，先按用户分组并对每个用户的请求时间升序排序。
// 对同一用户用队列维护当前窗口 [t - window, t] 内已保留的请求：先弹出过期队首，若队列长度小于 k 则保留当前请求，否则贪心丢弃当前最晚请求（ans 减一）以给后续留出更多空间。
// 【图示推演】
// 以用户 1 的时间 [2, 2, 5, 6]，k = 2, window = 5 为例：
//   t=2: kept=[] -> len<2 保留 -> kept=[2]
//   t=2: kept=[2] -> len<2 保留 -> kept=[2,2]
//   t=5: 5-2<=5 无过期，len==2 满 -> 丢弃 5 (ans--)
//   t=6: 6-2<=5 无过期，len==2 满 -> 丢弃 6 (ans--) ==> 最终保留 2 个
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序占主导；空间复杂度：O(n)，其中 n 为请求总数。
// ============================================================================
// clang-format on

class Solution {
    public int maxRequests(int[][] requests, int k, int window) {
        // 按用户分组收集请求时间戳
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int[] r : requests) {
            int u = r[0], t = r[1];
            g.computeIfAbsent(u, x -> new ArrayList<>()).add(t);
        }

        int ans = requests.length;
        ArrayDeque<Integer> kept = new ArrayDeque<>();

        for (List<Integer> ts : g.values()) {
            // 将当前用户的请求时间升序排列
            Collections.sort(ts);
            kept.clear();
            for (int t : ts) {
                // 移除与当前时间距离超过 window 的队首元素
                while (!kept.isEmpty() && t - kept.peekFirst() > window) {
                    kept.pollFirst();
                }
                // 保留数小于 k 则入队保留
                if (kept.size() < k) {
                    kept.addLast(t);
                } else {
                    // 否则超出限制，丢弃当前请求
                    --ans;
                }
            }
        }
        return ans;
    }
}
