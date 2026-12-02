// clang-format off
// ============================================================================
// 2163. 删除元素后和的最小差值 - 方法一：优先队列（大小根堆）+ 前后缀和 + 枚举分割点
//
// 【算法思路】
// 从 3n 个元素中删除 n 个后，前 n 个与后 n 个必然被某个分割点 i（n <= i <= 2n）隔开：前一部分全部来自前 i 个元素，后一部分全部来自后 3n - i 个元素。
// 为使 sumfirst - sumsecond 最小，前一部分应尽量小（用大根堆维护前 i 个元素中最小的 n 个之和 pre[i]），后一部分应尽量大（用小根堆维护后段中最大的 n 个之和 suf[i]）；最后枚举所有分割点 i in [n, 2n]，取 pre[i] - suf[i+1] 的最小值。
//
// 【图示推演】
// 以 nums = [7, 9, 5, 8, 1, 3] (n = 2) 为例：
//   前缀最小 2 个元素和 pre (大根堆)：
//     i=2([7,9]): pre[2]=16 | i=3([7,9,5]): 弹出9 -> pre[3]=12 | i=4([7,9,5,8]): 弹出8 -> pre[4]=12
//   后缀最大 2 个元素和 suf (小根堆)：
//     i=5([1,3]): suf[5]=4  | i=4([8,1,3]): 弹出1 -> suf[4]=11 | i=3([5,8,1,3]): 弹出3 -> suf[3]=13
//   枚举分割点 i in [2, 4]：
//     i=2: 16-13=3 | i=3: 12-11=1 | i=4: 12-4=8 -> 最小差值为 1
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，其中 3n 为数组长度，每个元素至多入堆出堆一次。
// - 空间复杂度：O(n)，用于存储前后缀数组 pre、suf 以及大小为 n 的堆。
// ============================================================================
// clang-format on

class Solution {
    public long minimumDifference(int[] nums) {
        int m = nums.length;
        int n = m / 3;
        long s = 0;
        long[] pre = new long[m + 1];
        // 大根堆维护前 i 个元素中最小的 n 个数之和 pre[i]
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int i = 1; i <= n * 2; ++i) {
            int x = nums[i - 1];
            s += x;
            pq.offer(x);
            if (pq.size() > n) {
                s -= pq.poll();
            }
            pre[i] = s;
        }
        s = 0;
        long[] suf = new long[m + 1];
        // 小根堆维护后段中最大的 n 个数之和 suf[i]
        pq = new PriorityQueue<>();
        for (int i = m; i > n; --i) {
            int x = nums[i - 1];
            s += x;
            pq.offer(x);
            if (pq.size() > n) {
                s -= pq.poll();
            }
            suf[i] = s;
        }
        long ans = 1L << 60;
        for (int i = n; i <= n * 2; ++i) {
            // 枚举分割点 i in [n, 2n]，计算最小前后缀差值
            ans = Math.min(ans, pre[i] - suf[i + 1]);
        }
        return ans;
    }
}