// clang-format off
// ============================================================================
// 857. 雇佣 K 名工人的最低成本 - 方法一：贪心 + 优先队列（大根堆）
// 【算法思路】
// 若选定 k 名工人，设总工作质量为 tot、组内统一时薪（单位质量工资）为 r，则每名工人所得 r * q_i >= w_i 要求 r >= max(w_i / q_i)。
// 总成本为 tot * r，因此将所有工人按性价比倒数（单位质量期望工资 ratio = w_i / q_i）升序排列并依次枚举作为组内最大比率。
// 遍历时用大根堆维护当前已选工人的质量 q_i：当堆内超过或等于 k 人时先计算 tot * ratio 更新最小成本，随后弹出堆顶最大质量以保证后续候选人的质量总和 tot 最小。
//
// 【图示推演】
// quality = [10,20,5], wage = [70,50,30], k = 2
// 按 wage/quality 升序: (2.5, q=20), (6.0, q=5), (7.0, q=10)
// 加入 (2.5, 20): 堆=[20], tot=20 (<k)
// 加入 (6.0, 5):  堆=[20, 5], tot=25 (==k) ─> ans=25*6.0=150; 弹出堆顶 20, tot=5
// 加入 (7.0, 10): 堆=[10, 5], tot=15 (==k) ─> ans=min(150, 15*7.0)=105; 弹出 10
// 返回最低总成本 105.0
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，每个工人至多入堆出堆一次。
// 空间复杂度：O(n)，用于存储排序数组与大小为 k 的优先队列。
// ============================================================================
// clang-format on

class Solution {
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        Pair<Double, Integer>[] t = new Pair[n];
        for (int i = 0; i < n; ++i) {
            t[i] = new Pair<>((double) wage[i] / quality[i], quality[i]);
        }
        // 按 wage/quality 升序排序，确保遍历到第 i 人时前序工人均满足最低期望
        Arrays.sort(t, (a, b) -> Double.compare(a.getKey(), b.getKey()));
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        double ans = 1e18;
        int tot = 0;
        for (var e : t) {
            tot += e.getValue();
            // 维护容量不超过 k 的大根堆，动态保留质量最小的工人集合
            pq.offer(e.getValue());
            if (pq.size() == k) {
                // 恰好 k 人时计算总工资并弹出质量最大者
                ans = Math.min(ans, tot * e.getKey());
                tot -= pq.poll();
            }
        }
        return ans;
    }
}
