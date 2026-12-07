// clang-format off
// ============================================================================
// 3476. 最大化任务分配的利润 - 方法一：哈希表 + 优先队列
// 【算法思路】
// 每个普通工人只能完成与其技能等级完全相同的任务，因此按任务所需技能分组，将同一技能的所有任务利润存入大根堆（优先队列）中。
// 贪心地先遍历所有普通工人：若其技能对应的堆非空，则弹出堆顶最大利润累加到答案中，保证高利润任务优先由匹配技能的工人完成。
// 最后，额外工人可以无视技能限制承接任意一个剩余任务，因此遍历所有非空堆的堆顶，取全局最大值加入答案即可。
// 【图示推演】
// 以 workers = [1, 2, 3, 4, 5], tasks = [[1,100],[2,400],[3,100],[3,400]] 为例：
//   按技能建大根堆：d[1]=[100], d[2]=[400], d[3]=[400, 100]
//   普通工人分配：
//     skill=1 -> 取 100 (ans=100), d[1] 空删除
//     skill=2 -> 取 400 (ans=500), d[2] 空删除
//     skill=3 -> 取 400 (ans=900), d[3] 剩 [100]
//     skill=4,5 -> 无对应任务
//   额外工人：剩余堆顶最大值 mx = 100 -> 总利润 ans = 1000。
// 【复杂度分析】
// 时间复杂度：O((n + m) log m)，其中 n 为工人数，m 为任务数，建堆与弹出操作均耗时 O(log m)。
// 空间复杂度：O(m)，用于哈希表与优先队列存储全部任务利润。
// ============================================================================
// clang-format on

class Solution {
    public long maxProfit(int[] workers, int[][] tasks) {
        Map<Integer, PriorityQueue<Integer>> d = new HashMap<>();
        for (var t : tasks) {
            int skill = t[0], profit = t[1];
            // 按技能将任务利润加入对应的大根堆（降序优先队列）
            d.computeIfAbsent(skill, k -> new PriorityQueue<>((a, b) -> b - a)).offer(profit);
        }
        long ans = 0;
        for (int skill : workers) {
            if (d.containsKey(skill)) {
                var pq = d.get(skill);
                // 匹配到技能的工人贪心弹出当前最大利润任务
                ans += pq.poll();
                if (pq.isEmpty()) {
                    d.remove(skill);
                }
            }
        }
        int mx = 0;
        for (var pq : d.values()) {
            // 额外工人从剩余各技能堆顶中取全局最大利润
            mx = Math.max(mx, pq.peek());
        }
        ans += mx;
        return ans;
    }
}
