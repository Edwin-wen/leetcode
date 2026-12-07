// clang-format off
// ============================================================================
// 3478. 选出和最大的 K 个元素 - 方法一：排序 + 优先队列（小根堆）
// 【算法思路】
// 将 (nums1[i], i) 组成二元组并按 nums1 值升序排序，这样遍历到当前元素 (x, i) 时，所有满足 nums1[j] < x 的候选元素都在左侧且单调递增。
// 使用双指针 j 推进：仅当 arr[j].first < x 时才将对应的 nums2[arr[j].second] 加入小根堆 pq 并累加到总和 s，从而正确处理 nums1 相等的元素（相等时暂不入堆）。
// 维护小根堆大小不超过 k：一旦堆大小大于 k，弹出堆顶最小值并从 s 中减去，使得 s 始终等于当前可用元素中最大的至多 k 个之和，将其记录到 ans[i]。
// 【图示推演】
// 以 nums1 = [4,2,1,5,3], nums2 = [10,20,30,40,50], k = 2 为例：
//   按 nums1 排序：arr = [(1,2), (2,1), (3,4), (4,0), (5,3)]
//   h=0 (x=1,i=2): 无更小元素 -> pq=[], s=0 -> ans[2]=0
//   h=1 (x=2,i=1): j=0 入堆 30 -> pq=[30], s=30 -> ans[1]=30
//   h=2 (x=3,i=4): j=1 入堆 20 -> pq=[20,30], s=50 -> ans[4]=50
//   h=3 (x=4,i=0): j=2 入堆 50 -> 弹 20 -> pq=[30,50], s=80 -> ans[0]=80
//   h=4 (x=5,i=3): j=3 入堆 10 -> 弹 10 -> pq=[30,50], s=80 -> ans[3]=80
//   最终 ans = [80, 30, 0, 80, 50]。
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度，排序耗时 O(n log n)，每个元素至多入堆出堆一次耗时 O(n log k)。
// 空间复杂度：O(n)，用于存储排序二元组数组与小根堆。
// ============================================================================
// clang-format on

class Solution {
    public long[] findMaxSum(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        int[][] arr = new int[n][0];
        for (int i = 0; i < n; ++i) {
            arr[i] = new int[] {nums1[i], i};
        }
        // 按 nums1 值升序排序二元组数组 arr
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        long s = 0;
        long[] ans = new long[n];
        int j = 0;
        for (int h = 0; h < n; ++h) {
            int x = arr[h][0], i = arr[h][1];
            // 双指针将所有 nums1 严格小于 x 的对应 nums2 元素加入小根堆
            while (j < h && arr[j][0] < x) {
                int y = nums2[arr[j][1]];
                pq.offer(y);
                s += y;
                // 若堆内元素超过 k 个，弹出最小值并更新当前前 k 大之和 s
                if (pq.size() > k) {
                    s -= pq.poll();
                }
                ++j;
            }
            ans[i] = s;
        }
        return ans;
    }
}
