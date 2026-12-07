// clang-format off
// ============================================================================
// 2856. 删除数对后的最小数组长度 - 方法一：贪心 + 优先队列（大根堆）
//
// 【算法思路】
// 每次可以删除两个值不同的元素。为使剩余长度最小，贪心地优先把出现次数最多的两种不同元素配对消除。
// 先用哈希表 cnt 统计各元素频次，将所有频次加入大根堆 pq。
// 只要堆中至少有 2 种元素，就弹出最大的两个频次 x、y 各减 1（若仍 > 0 则重新入堆），并将剩余长度 ans 减 2。
//
// 【图示推演】
// 以 nums = [2, 3, 4, 4, 4] 为例：
//   频次：{2:1, 3:1, 4:3} -> 大根堆 [3, 1, 1], ans = 5
//   第1轮：弹出 3, 1 -> 剩余 2 入堆 -> 堆 [2, 1], ans = 3
//   第2轮：弹出 2, 1 -> 剩余 1 入堆 -> 堆 [1], ans = 1
//   堆大小 <= 1 结束 => 返回 1
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，最多执行 n/2 次堆弹出与入堆。
// 空间复杂度：O(n)，哈希表与大根堆最多存储 n 个元素。
// ============================================================================
// clang-format on

class Solution {
    public int minLengthAfterRemovals(List<Integer> nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        // 构建大根堆存放各元素的出现频次
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for (int x : cnt.values()) {
            pq.offer(x);
        }
        int ans = nums.size();
        while (pq.size() > 1) {
            // 每次贪心弹出频次最大的两种元素配对消除
            int x = pq.poll();
            int y = pq.poll();
            x--;
            y--;
            if (x > 0) {
                pq.offer(x);
            }
            if (y > 0) {
                pq.offer(y);
            }
            // 成功消除一对元素，剩余长度减 2
            ans -= 2;
        }
        return ans;
    }
}