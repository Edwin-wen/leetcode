// clang-format off
// ============================================================================
// 1199. 建造街区的最短时间 - 方法一：贪心 + 优先队列（哈夫曼合并）
// 【算法思路】
// 1. 逆向思考：把工人分裂并行建造等价转化为将两个街区合并为一个新街区，合并耗时为 split + max(a, b)。
// 2. 为使耗时大的街区尽量少经历 split 代价，用小根堆维护所有街区耗时，每次弹出最小的两个值 a <= b，合并为 b + split 后重新入堆，直至堆中只剩一个元素。
// 【图示推演】
// blocks = [1, 2, 3], split = 1
// 初始小根堆: [1, 2, 3]
// 弹出 1, 2 -> 合并为 max(1,2)+1 = 3 -> 堆变为 [3, 3]
// 弹出 3, 3 -> 合并为 max(3,3)+1 = 4 -> 仅剩 4，返回 4
// 【复杂度分析】
// 时间复杂度：O(n log n)，共进行 n - 1 次堆操作；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int minBuildTime(int[] blocks, int split) {
        // Java 默认 PriorityQueue 为小根堆
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for (int x : blocks) {
            q.offer(x);
        }
        while (q.size() > 1) {
            q.poll();
            // 弹出最小两个元素，将较大值加 split 重新入堆
            q.offer(q.poll() + split);
        }
        return q.poll();
    }
}