// clang-format off
// ============================================================================
// 3092. 最高频率的 ID - 方法一：哈希表 + 优先队列（大根堆）
//
// 【题目描述】
// 你需要在一个集合里动态记录 ID 的出现频率。给你两个长度都为 n 的整数数组 nums 和 freq ，nums 中每一个元素表示一个 ID ，对应的 freq 中的元素表示这个 ID 在集合中此次操作后需要增加或者减少的数目。
//
// - 增加 ID 的数目：如果 freq[i] 是正数，那么 freq[i] 个 ID 为 nums[i] 的元素在第 i 步操作后会添加到集合中。
//
// - 减少 ID 的数目：如果 freq[i] 是负数，那么 -freq[i] 个 ID 为 nums[i] 的元素在第 i 步操作后会从集合中删除。
//
// 请你返回一个长度为 n 的数组 ans ，其中 ans[i] 表示第 i 步操作后出现频率最高的 ID 数目 ，如果在某次操作后集合为空，那么 ans[i] 为 0 。
//
// 示例 1：
//
// 输入：nums = [2,3,2,1], freq = [3,2,-3,1]
//
// 输出：[3,3,2,2]
//
// 解释：
//
// 第 0 步操作后，有 3 个 ID 为 2 的元素，所以 ans[0] = 3 。
//
// 第 1 步操作后，有 3 个 ID 为 2 的元素和 2 个 ID 为 3 的元素，所以 ans[1] = 3 。
//
// 第 2 步操作后，有 2 个 ID 为 3 的元素，所以 ans[2] = 2 。
//
// 第 3 步操作后，有 2 个 ID 为 3 的元素和 1 个 ID 为 1 的元素，所以 ans[3] = 2 。
//
// 示例 2：
//
// 输入：nums = [5,5,3], freq = [2,-2,1]
//
// 输出：[2,0,1]
//
// 解释：
//
// 第 0 步操作后，有 2 个 ID 为 5 的元素，所以 ans[0] = 2 。
//
// 第 1 步操作后，集合中没有任何元素，所以 ans[1] = 0 。
//
// 第 2 步操作后，有 1 个 ID 为 3 的元素，所以 ans[2] = 1 。
//
// 提示：
//
// - 1 <= nums.length == freq.length <= 10^5
//
// - 1 <= nums[i] <= 10^5
//
// - -10^5 <= freq[i] <= 10^5
//
// - freq[i] != 0
//
// - 输入保证任何操作后，集合中的元素出现次数不会为负数。
//
// 【算法思路】
// 1. 用哈希表 cnt 维护每个 ID 当前的真实出现次数，用大根堆 pq 维护历史出现过的频次，用哈希表 lazy 记录每个已失效旧频次的待删除次数（懒删除）。
// 2. 每步操作 (x, f) 到来时：将旧频次 cnt[x] 在 lazy 中加 1 标记失效，更新 cnt[x] += f 并将新频次压入大根堆 pq。
// 3. 不断检查堆顶频次，若其在 lazy 中计数 > 0 则弹出并扣减 lazy；清理完毕后，堆非空则堆顶即为当前最高频率，否则为 0。
//
// 【图示推演】
// 以 nums = [2, 3, 2, 1], freq = [3, 2, -3, 1] 为例：
// i=0 (2, +3)：cnt[2]=3，pq=[3] -> ans[0]=3
// i=1 (3, +2)：cnt[3]=2，pq=[3, 2] -> ans[1]=3
// i=2 (2, -3)：lazy[3]=1, cnt[2]=0，压入 0；堆顶 3 在 lazy 中被弹出 -> 堆顶为 2 -> ans[2]=2
// i=3 (1, +1)：cnt[1]=1，堆顶仍为 2 -> ans[3]=2。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为操作次数，每个元素最多入堆、出堆各一次。
// 空间复杂度：O(n)，用于存储哈希表与大根堆。
// ============================================================================
// clang-format on

class Solution {
    public long[] mostFrequentIDs(int[] nums, int[] freq) {
        Map<Integer, Long> cnt = new HashMap<>();
        Map<Long, Integer> lazy = new HashMap<>();
        int n = nums.length;
        long[] ans = new long[n];
        PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < n; ++i) {
            int x = nums[i], f = freq[i];
            // 将旧频次记入 lazy 懒删除表，并更新当前 ID 的真实频次
            lazy.merge(cnt.getOrDefault(x, 0L), 1, Integer::sum);
            cnt.merge(x, (long) f, Long::sum);
            pq.add(cnt.get(x));
            // 持续弹出大根堆顶已失效的频次
            while (!pq.isEmpty() && lazy.getOrDefault(pq.peek(), 0) > 0) {
                lazy.merge(pq.poll(), -1, Integer::sum);
            }
            // 堆顶即为当前最高频率（堆空则为 0）
            ans[i] = pq.isEmpty() ? 0 : pq.peek();
        }
        return ans;
    }
}