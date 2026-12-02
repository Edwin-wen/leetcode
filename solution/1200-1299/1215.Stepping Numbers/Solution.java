// clang-format off
// ============================================================================
// 1215. 步进数 - 方法一：BFS 按位生成
// 【算法思路】
// 1. 步进数的相邻位数字绝对差为 1，因此以 1..9 为起点进行广度优先搜索，每次取队首 v（末位为 x = v % 10），按先小后大顺序扩展 v*10 + (x-1)（若 x > 0）与 v*10 + (x+1)（若 x < 9）。
// 2. BFS 生成的步进数天然按数值严格递增，出队时若 v > high 即可提前终止；若 v >= low 则收入答案（low == 0 时需先特判加入 0）。
// 【图示推演】
// low = 10, high = 15
// 初始队列: [1, 2, ..., 9] (均 < 10 不收入，但继续扩展)
// 1 扩展出 10, 12; 2 扩展出 21 (>15 停止)
// 落入 [10, 15] 的结果: [10, 12]
// 【复杂度分析】
// 时间复杂度：O(2^D)，D 为 high 的十进制位数（D <= 10）；空间复杂度：O(2^D)。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> countSteppingNumbers(int low, int high) {
        List<Integer> ans = new ArrayList<>();
        // 特判 low == 0 的情况，BFS 仅从 1..9 开始扩展
        if (low == 0) {
            ans.add(0);
        }
        Deque<Long> q = new ArrayDeque<>();
        for (long i = 1; i < 10; ++i) {
            q.offer(i);
        }
        while (!q.isEmpty()) {
            long v = q.pollFirst();
            // 使用 long 防溢出，超过 high 时提前终止
            if (v > high) {
                break;
            }
            if (v >= low) {
                ans.add((int) v);
            }
            int x = (int) v % 10;
            if (x > 0) {
                // 根据末位数字 x 扩展 x - 1 与 x + 1 两个后继步进数
                q.offer(v * 10 + x - 1);
            }
            if (x < 9) {
                q.offer(v * 10 + x + 1);
            }
        }
        return ans;
    }
}