// clang-format off
// ============================================================================
// 3868. 通过交换使数组相等的最小花费 - 方法一：哈希表频次抵消
//
// 【算法思路】
// 同数组内部交换免费，因此两数组可以任意重排，最终相等当且仅当它们的元素多重集完全相同。
// 先用哈希表 cnt2 统计 nums2 中各元素频次，再遍历 nums1：若元素在 cnt2 中有剩余则直接抵消（无需跨数组交换），否则计入 cnt1。
// 抵消后，cnt1 和 cnt2 各自保存的是多出来的元素。要通过跨数组交换使两多重集对齐，每个多出元素的剩余频次必须为偶数（将其中一半换到另一侧），若存在奇数频次则无解返回 -1；否则最小花费等于 cnt1 中所有剩余频次的一半之和。
//
// 【图示推演】
// 示例: nums1 = [10, 10, 30], nums2 = [20, 20, 30]
//   1. 统计 nums2: cnt2 = {20: 2, 30: 1}
//   2. 遍历 nums1 抵消 30: cnt1 = {10: 2}, cnt2 = {20: 2, 30: 0}
//   3. 检查剩余频次: 10 剩余 2 (偶), 20 剩余 2 (偶) -> 均合法
//   4. 将 cnt1 中 1 个 10 与 cnt2 中 1 个 20 跨数组交换，花费 = 2 / 2 = 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，线性遍历两数组及哈希表。
// 空间复杂度：O(n)，两个哈希表最多存储 n 个元素。
// ============================================================================
// clang-format on

class Solution {
    public int minCost(int[] nums1, int[] nums2) {
        Map<Integer, Integer> cnt2 = new HashMap<>();
        for (int x : nums2) {
            cnt2.merge(x, 1, Integer::sum);
        }

        Map<Integer, Integer> cnt1 = new HashMap<>();
        for (int x : nums1) {
            int c = cnt2.getOrDefault(x, 0);
            // 与 nums2 中相同元素抵消，剩余部分计入 cnt1
            if (c > 0) {
                cnt2.put(x, c - 1);
            } else {
                cnt1.merge(x, 1, Integer::sum);
            }
        }

        int ans = 0;

        for (int v : cnt1.values()) {
            // 任意侧剩余频次为奇数则无解
            if ((v & 1) == 1) {
                return -1;
            }
            // 累加 cnt1 中每个多出元素需要换出的一半次数
            ans += v / 2;
        }

        for (int v : cnt2.values()) {
            if ((v & 1) == 1) {
                return -1;
            }
        }

        return ans;
    }
}
