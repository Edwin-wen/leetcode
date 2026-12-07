// clang-format off
// ============================================================================
// 2561. 重排水果 - 方法一：贪心 + 构造
//
// 【题目描述】
// 你有两个果篮，每个果篮中有 n 个水果。给你两个下标从 0 开始的整数数组 basket1 和 basket2 ，用以表示两个果篮中每个水果的交换成本。你想要让两个果篮相等。为此，可以根据需要多次执行下述操作：
//
// - 选中两个下标 i 和 j ，并交换 basket1 中的第 i 个水果和 basket2 中的第 j 个水果。
//
// - 交换的成本是 min(basket1_i,basket2_j) 。
//
// 根据果篮中水果的成本进行排序，如果排序后结果完全相同，则认为两个果篮相等。
//
// 返回使两个果篮相等的最小交换成本，如果无法使两个果篮相等，则返回 -1 。
//
// 示例 1：
//
// 输入：basket1 = [4,2,2,2], basket2 = [1,4,1,2]
// 输出：1
// 解释：交换 basket1 中下标为 1 的水果和 basket2 中下标为 0 的水果，交换的成本为 1 。此时，basket1 = [4,1,2,2] 且 basket2 = [2,4,1,2] 。重排两个数组，发现二者相等。
//
// 示例 2：
//
// 输入：basket1 = [2,3,4,1], basket2 = [3,2,5,1]
// 输出：-1
// 解释：可以证明无法使两个果篮相等。
//
// 提示：
//
// - basket1.length == basket2.length
//
// - 1 <= basket1.length <= 10^5
//
// - 1 <= basket1_i,basket2_i <= 10^9
//
// 【算法思路】
// 统计两个果篮中每种水果的频次差 cnt[x] = count1[x] - count2[x]。
// 若存在某种水果的频次差为奇数，则无论如何交换都无法使两篮相等，直接返回 -1；
// 否则每种水果需移出 |cnt[x]| / 2 个参与交换，将所有待交换的水果统一收集到数组 nums 并升序排序。
// 贪心配对时，最小的一半元素应与最大的一半元素配对，直接交换的代价为较小元素 nums[i]；
// 此外还可借助全局最小水果 mi 作为跳板交换两次，代价为 2 * mi，故每对取 min(nums[i], 2 * mi) 累加。
//
// 【图示推演】
// 以 basket1 = [4, 2, 2, 2], basket2 = [1, 4, 1, 2] 为例：
//   频次差 cnt：{4: 0, 2: +2, 1: -2}，全为偶数，全局最小值 mi = 1
//   待交换列表 nums = [1, 2]（各取 |v|/2 = 1 个），排序后长度 m = 2
//   只需处理前 m/2 = 1 个：min(nums[0]=1, 2*mi=2) = 1，返回 1。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为果篮长度，排序待交换数组耗时 O(n log n)。
// 空间复杂度：O(n)，哈希表与待交换数组占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public long minCost(int[] basket1, int[] basket2) {
        int n = basket1.length;
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int i = 0; i < n; ++i) {
            // 正负累加统计两篮各水果频次差
            cnt.merge(basket1[i], 1, Integer::sum);
            cnt.merge(basket2[i], -1, Integer::sum);
        }
        int mi = 1 << 30;
        List<Integer> nums = new ArrayList<>();
        for (var e : cnt.entrySet()) {
            int x = e.getKey(), v = e.getValue();
            // 频次差为奇数说明无法配平，返回 -1
            if (v % 2 != 0) {
                return -1;
            }
            for (int i = Math.abs(v) / 2; i > 0; --i) {
                nums.add(x);
            }
            mi = Math.min(mi, x);
        }
        Collections.sort(nums);
        int m = nums.size();
        long ans = 0;
        for (int i = 0; i < m / 2; ++i) {
            // 对较小的一半待交换水果，累加 min(直接交换, 借 mi 中转) 的代价
            ans += Math.min(nums.get(i), mi * 2);
        }
        return ans;
    }
}