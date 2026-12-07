// clang-format off
// ============================================================================
// 3672. 子数组中加权众数的总和 - 方法一：哈希表 + 优先队列 + 滑动窗口 + 懒删除
// 【算法思路】
// 维护长度为 k 的滑动窗口，用哈希表 cnt 记录窗口内各元素的实时频次，用优先队列 pq 按「频次降序、元素值升序」维护候选众数。
// 窗口右移时，将新移入元素 x 频次加一、移出元素 y 频次减一，并将两者的最新 (freq, val) 压入堆中；查询当前窗口众数时采用懒删除策略，循环弹出堆顶与 cnt[val] 不一致的过时记录，直至堆顶有效后返回 freq * val。
// 【图示推演】
// 示例 nums = [1, 2, 2, 3], k = 3：
//   窗口 [1,2,2]：cnt={1:1,2:2} -> 堆顶 (2, 2) 有效 -> 权重 2*2=4
//   右移至 [2,2,3]：x=3(++), y=1(--) -> 堆顶 (2, 2) 仍有效 -> 权重 2*2=4
//   总权重和 = 4 + 4 = 8
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个元素至多入堆和出堆常数次；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public long modeWeight(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));

        for (int i = 0; i < k; i++) {
            int x = nums[i];
            cnt.merge(x, 1, Integer::sum);
            // 将 {-频次, 元素值} 压入小根堆，实现频次降序、值升序
            pq.offer(new int[] {-cnt.get(x), x});
        }

        long ans = 0;

        Supplier<Long> getMode = () -> {
            while (true) {
                int[] top = pq.peek();
                int val = top[1];
                int freq = -top[0];
                // 懒删除：若堆顶频次与哈希表实时频次一致，则为当前窗口众数
                if (cnt.getOrDefault(val, 0) == freq) {
                    return 1L * freq * val;
                }
                pq.poll();
            }
        };

        ans += getMode.get();

        for (int i = k; i < nums.length; i++) {
            int x = nums[i], y = nums[i - k];
            cnt.merge(x, 1, Integer::sum);
            // 窗口滑动时将新旧元素更新后的频次分别入堆
            pq.offer(new int[] {-cnt.get(x), x});
            cnt.merge(y, -1, Integer::sum);
            pq.offer(new int[] {-cnt.get(y), y});
            ans += getMode.get();
        }

        return ans;
    }
}
