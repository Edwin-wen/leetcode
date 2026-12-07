// clang-format off
// ============================================================================
// 1711. 大餐计数 - 方法一：哈希表 + 枚举二的幂
// 【题目描述】
// 大餐 是指 恰好包含两道不同餐品 的一餐，其美味程度之和等于 2 的幂。
//
// 你可以搭配 任意 两道餐品做一顿大餐。
//
// 给你一个整数数组 deliciousness ，其中 deliciousness[i] 是第 i^ 道餐品的美味程度，返回你可以用数组中的餐品做出的不同 大餐 的数量。结果需要对 10^9 + 7 取余。
//
// 注意，只要餐品下标不同，就可以认为是不同的餐品，即便它们的美味程度相同。
//
// 示例 1：
//
// 输入：deliciousness = [1,3,5,7,9]
// 输出：4
// 解释：大餐的美味程度组合为 (1,3) 、(1,7) 、(3,5) 和 (7,9) 。
// 它们各自的美味程度之和分别为 4 、8 、8 和 16 ，都是 2 的幂。
//
// 示例 2：
//
// 输入：deliciousness = [1,1,1,3,3,3,7]
// 输出：15
// 解释：大餐的美味程度组合为 3 种 (1,1) ，9 种 (1,3) ，和 3 种 (1,7) 。
//
// 提示：
//
// - 1
//
// - 0
//
// 【算法思路】
// 数组中元素最大值为 M <= 2^20，因此两数之和的最大值为 2M <= 2^21，可能的 2 的幂至多 22 个。
// 边遍历数组边用哈希表 cnt 记录已出现元素的频次：对当前元素 d，枚举不超过 2M 的所有 2 的幂 s，将 cnt[s - d] 累加到答案（仅与左侧配对避免重复），再将 cnt[d] 加 1。
// 【图示推演】
// 以 deliciousness = [1, 3, 5, 7] 为例，mx = 14：
// d=1: 查无 -> cnt={1:1}
// d=3: s=4 查 cnt[1]=1 -> ans=1, cnt={1:1, 3:1}
// d=5: s=8 查 cnt[3]=1 -> ans=2, cnt={1:1, 3:1, 5:1}
// d=7: s=8 查 cnt[1]=1 -> ans=3
// 【复杂度分析】
// 时间复杂度：O(n log M)；空间复杂度：O(n)，其中 n 为数组长度，M = max(deliciousness)。
// ============================================================================
// clang-format on

class Solution {
    private static final int MOD = (int) 1e9 + 7;

    public int countPairs(int[] deliciousness) {
        // 计算两数之和的上界 2 * max
        int mx = Arrays.stream(deliciousness).max().getAsInt() << 1;
        int ans = 0;
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int d : deliciousness) {
            // 枚举所有可能的 2 的幂 s
            for (int s = 1; s <= mx; s <<= 1) {
                // 累加左侧已出现的补数 s - d 的频次
                ans = (ans + cnt.getOrDefault(s - d, 0)) % MOD;
            }
            cnt.merge(d, 1, Integer::sum);
        }
        return ans;
    }
}