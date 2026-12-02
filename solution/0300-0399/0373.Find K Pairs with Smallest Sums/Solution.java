// clang-format off
// ============================================================================
// 373. 查找和最小的 K 对数字 - 方法一：多路归并（最小堆）
//
// 【算法思路】
// 由于 nums1 和 nums2 均按非递减顺序排列，固定第一个下标 i 时，数对 (nums1[i], nums2[j]) 的和随 j 单调递增。
// 这相当于有 m 个已排好序的有序列表，第 i 个列表由 (nums1[i], nums2[0]), (nums1[i], nums2[1]), ... 构成，
// 只需执行类似「合并 k 个有序链表」的多路归并过程，找出前 k 个最小的数对。
// 具体做法：先将前 min(k, len(nums1)) 行的首元素下标对 (i, 0) 放入最小堆（按 nums1[i] + nums2[j] 排序）；
// 每次从堆顶弹出和最小的数对 (i, j) 收入结果，若 j + 1 < len(nums2)，再将同行下一个候选 (i, j + 1) 入堆，重复至多 k 次。
//
// 【图示推演】
// 示例 nums1 = [1, 7, 11], nums2 = [2, 4, 6], k = 3：
//   初始最小堆：[(1+2, i=0, j=0), (7+2, i=1, j=0), (11+2, i=2, j=0)]
//   1) 弹出 (0, 0) -> 输出 [1, 2]，压入 (0, 1)（和 1+4=5）
//   2) 弹出 (0, 1) -> 输出 [1, 4]，压入 (0, 2)（和 1+6=7）
//   3) 弹出 (0, 2) -> 输出 [1, 6]，j+1==3 越界不压入 -> 已得 3 对，结束。
//
// 【复杂度分析】
// 时间复杂度：O(k log(min(k, m)))，堆大小不超过 min(k, m)，最多弹出和压入 k 次；空间复杂度：O(min(k, m))，用于优先队列。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        // 小顶堆存储三元组 [数对和, i, j]，按数对和升序出队
        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        // 初始化多路归并的起点，只需放入前 min(nums1.length, k) 行的第 0 列
        for (int i = 0; i < Math.min(nums1.length, k); ++i) {
            q.offer(new int[] {nums1[i] + nums2[0], i, 0});
        }
        List<List<Integer>> ans = new ArrayList<>();
        while (!q.isEmpty() && k > 0) {
            int[] e = q.poll();
            ans.add(Arrays.asList(nums1[e[1]], nums2[e[2]]));
            --k;
            // 弹出 (i, j) 后，若 j+1 合法则将同行后继 (i, j+1) 入堆
            if (e[2] + 1 < nums2.length) {
                q.offer(new int[] {nums1[e[1]] + nums2[e[2] + 1], e[1], e[2] + 1});
            }
        }
        return ans;
    }
}