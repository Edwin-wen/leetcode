// clang-format off
// ============================================================================
// 1005. K 次取反后最大化的数组和 - 方法一：贪心 + 计数
// 【算法思路】
// 元素值域仅为 [-100, 100]，使用哈希表 cnt 统计每个数值的出现频次。贪心地从 -100 到 -1 依次将负数取反为正数，每次最多翻转 m = min(cnt[x], k) 个并扣减 k。
// 若所有负数翻完后剩余 k 为奇数且数组中没有 0，则必须将当前最小的正数翻转一次；最后按频次加权求和即可。
// 【图示推演】
// 示例：nums = [2, -3, -1, 5, -4], k = 2
//   负数从小到大翻转：x=-4 翻 1 个变 4 (k=1)；x=-3 翻 1 个变 3 (k=0)
//   k 耗尽，当前计数：{2:1, 3:1, -1:1, 5:1, 4:1}
//   加权求和：2 + 3 - 1 + 5 + 4 = 13
// 【复杂度分析】
// 时间复杂度：O(n + M)，其中 M = 201 为值域大小。空间复杂度：O(M)。
// ============================================================================
// clang-format on

class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        // 从 -100 到 -1 依次把负数取反以最大化增益
        for (int x = -100; x < 0 && k > 0; ++x) {
            if (cnt.getOrDefault(x, 0) > 0) {
                int m = Math.min(cnt.get(x), k);
                cnt.merge(x, -m, Integer::sum);
                cnt.merge(-x, m, Integer::sum);
                k -= m;
            }
        }
        // 若剩余 k 为奇数且不含 0，将最小正数取反一次
        if ((k & 1) == 1 && cnt.getOrDefault(0, 0) == 0) {
            for (int x = 1; x <= 100; ++x) {
                if (cnt.getOrDefault(x, 0) > 0) {
                    cnt.merge(x, -1, Integer::sum);
                    cnt.merge(-x, 1, Integer::sum);
                    break;
                }
            }
        }
        int ans = 0;
        // 按频次加权求最终数组和
        for (var e : cnt.entrySet()) {
            ans += e.getKey() * e.getValue();
        }
        return ans;
    }
}