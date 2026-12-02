// clang-format off
// ============================================================================
// 1383. 最大的团队表现值 - 方法一：贪心 + 优先队列（小根堆）
// 【算法思路】
// 团队表现值 = 速度和 × 效率最小值。为消除两个变量的相互制约，将所有工程师按效率从大到小排序并依次枚举。
// 当遍历到第 i 位工程师 (s, e) 时，其效率 e 必为当前已考虑工程师中的最小效率；此时只需在已选工程师中保留速度最大的至多 k 个（包含当前工程师）。
// 使用小根堆维护已选工程师的速度，累加当前速度 tot += s 并用 tot * e 更新答案；若堆大小达到 k，则提前弹出堆顶最小速度并从 tot 中减去，为下一轮腾出位置。
// 【图示推演】
// n=6, k=2, 按效率降序: (1,9), (5,7), (2,5), (10,4), (3,3), (8,2)
// (1,9): tot=1, ans=1*9=9, 堆=[1]
// (5,7): tot=6, ans=max(9,6*7)=42, 堆=[1,5] 满k=2 -> 弹出1, tot=5, 堆=[5]
// (2,5): tot=7, ans=max(42,7*5)=42, 堆=[2,5] 满k=2 -> 弹出2, tot=5, 堆=[5]
// (10,4): tot=15, ans=max(42,15*4)=60, 堆=[5,10] 满k=2 -> 弹出5, tot=10
// 最终返回 ans % (10^9 + 7) = 60
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，每个元素最多入堆出堆一次耗时 O(n log k)。
// 空间复杂度：O(n)，用于存储排序后的工程师数组及大小不超过 k 的小根堆。
// ============================================================================
// clang-format on

class Solution {
    private static final int MOD = (int) 1e9 + 7;

    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        int[][] t = new int[n][2];
        for (int i = 0; i < n; ++i) {
            t[i] = new int[] {speed[i], efficiency[i]};
        }
        // 按效率降序排列，固定当前效率为团队最小效率
        Arrays.sort(t, (a, b) -> b[1] - a[1]);
        PriorityQueue<Integer> q = new PriorityQueue<>();
        long tot = 0;
        long ans = 0;
        for (var x : t) {
            int s = x[0], e = x[1];
            tot += s;
            // 计算当前团队表现值并更新最大值
            ans = Math.max(ans, tot * e);
            q.offer(s);
            // 堆中人数达到 k 时弹出速度最慢的工程师
            if (q.size() == k) {
                tot -= q.poll();
            }
        }
        return (int) (ans % MOD);
    }
}