// clang-format off
// ============================================================================
// 857. 雇佣 K 名工人的最低成本 - 方法一：贪心 + 优先队列（大根堆）
// 【题目描述】
// 有 n 名工人。 给定两个数组 quality 和 wage ，其中，quality[i] 表示第 i 名工人的工作质量，其最低期望工资为 wage[i] 。
//
// 现在我们想雇佣 k 名工人组成一个 工资组。在雇佣 一组 k 名工人时，我们必须按照下述规则向他们支付工资：
//
// - 对工资组中的每名工人，应当按其工作质量与同组其他工人的工作质量的比例来支付工资。
//
// - 工资组中的每名工人至少应当得到他们的最低期望工资。
//
// 给定整数 k ，返回 组成满足上述条件的付费群体所需的最小金额 。与实际答案误差相差在 10^-5 以内的答案将被接受。
//
// 示例 1：
//
// 输入： quality = [10,20,5], wage = [70,50,30], k = 2
// 输出： 105.00000
// 解释： 我们向 0 号工人支付 70，向 2 号工人支付 35。
//
// 示例 2：
//
// 输入： quality = [3,1,10,10,1], wage = [4,8,2,2,7], k = 3
// 输出： 30.66667
// 解释： 我们向 0 号工人支付 4，向 2 号和 3 号分别支付 13.33333。
//
// 提示：
//
// - n == quality.length == wage.length
//
// - 1 <= k <= n <= 10^4
//
// - 1 <= quality[i], wage[i] <= 10^4
//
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
