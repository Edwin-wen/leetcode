// clang-format off
// ============================================================================
// 347. 前 K 个高频元素 - 方法一：哈希表计数 + 小根堆
//
// 【算法思路】
// 首先遍历数组 nums，用哈希表 cnt 统计每个不同元素出现的频次。
// 随后维护一个大小为 k 的小根堆（按频次升序排列）：依次将 (频次, 元素) 压入堆中，若堆大小超过 k，则弹出堆顶频次最小的元素。
// 遍历完哈希表后，小根堆中留下的恰好是频次最高的 k 个元素。
//
// 【图示推演】
// 以 nums = [1, 1, 1, 2, 2, 3], k = 2 为例：
//   计数表 cnt = {1: 3, 2: 2, 3: 1}
//   入堆 (3, 1) -> [(3,1)]
//   入堆 (2, 2) -> [(2,2), (3,1)]
//   入堆 (1, 3) -> 堆大小 3 > 2, 弹出堆顶 (1,3) -> 剩余 [(2,2), (3,1)]
//   输出堆中元素: [2, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，其中 n 为数组长度，统计频次 O(n)，维护大小为 k 的堆耗时 O(n log k)。
// 空间复杂度：O(n)，哈希表最多存储 n 个元素，小根堆占用 O(k)。
// ============================================================================
// clang-format on

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        // 统计每个数值的出现次数
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> pq
            = new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
        for (var e : cnt.entrySet()) {
            // 将映射条目放入按频次排序的小根堆
            pq.offer(e);
            // 超出容量 k 时弹出频次最小的堆顶
            if (pq.size() > k) {
                pq.poll();
            }
        }
        // 提取堆中全部元素的键组成返回数组
        return pq.stream().mapToInt(Map.Entry::getKey).toArray();
    }
}
