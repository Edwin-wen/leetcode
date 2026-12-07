// clang-format off
// ============================================================================
// 2780. 合法分割的最小下标 - 方法一：哈希表
// 【算法思路】
// 1. 若左右两段拥有相同的支配元素 x，则 x 在整段数组中也必严格超过半数，因此 x 必然是全局众数。
// 2. 先用哈希表统计频次找出全局支配元素 x 及其总次数 cnt。
// 3. 再从左到右扫描前缀（长度 i），累计 x 的出现次数 cur：当 cur * 2 > i 且 (cnt - cur) * 2 > n - i 时，返回 i - 1。
// 【图示推演】
// 例: nums = [1, 2, 2, 2], n = 4 -> 众数 x = 2, cnt = 3
// i=1 ([1]|[2,2,2]): cur=0, 0*2 > 1 不成立
// i=2 ([1,2]|[2,2]): cur=1, 1*2 > 2 不成立
// i=3 ([1,2,2]|[2]): cur=2, 2*2 > 3 且 (3-2)*2 > 1 成立 -> 返回 i - 1 = 2
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int minimumIndex(List<Integer> nums) {
        int x = 0, cnt = 0;
        Map<Integer, Integer> freq = new HashMap<>();
        // 统计频次并找出全局支配元素 x 及其总出现次数 cnt
        for (int v : nums) {
            int t = freq.merge(v, 1, Integer::sum);
            if (cnt < t) {
                cnt = t;
                x = v;
            }
        }
        int cur = 0;
        for (int i = 1; i <= nums.size(); ++i) {
            if (nums.get(i - 1) == x) {
                // 累加前缀 nums[0..i-1] 中支配元素 x 的出现次数
                ++cur;
                // 检查 x 是否在左半段和右半段同时严格超过一半
                if (cur * 2 > i && (cnt - cur) * 2 > nums.size() - i) {
                    return i - 1;
                }
            }
        }
        return -1;
    }
}