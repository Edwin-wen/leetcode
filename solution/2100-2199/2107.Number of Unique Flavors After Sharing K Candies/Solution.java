// clang-format off
// ============================================================================
// 2107. 分享 K 个糖果后独特口味的数量 - 方法一：滑动窗口 + 哈希表
//
// 【算法思路】
// 1. 分享给妹妹的是连续 k 颗糖果（固定长度为 k 的滑动窗口），自己保留的是窗口之外的全部糖果。
// 2. 用哈希表 cnt 统计窗口之外每种口味的剩余数量，初始窗口为 [0, k-1]，故先将 candies[k..n-1] 放入 cnt，初始答案 ans = cnt.size()。
// 3. 窗口右移一格（i 从 k 到 n-1）：原窗口左端 candies[i - k] 回到自己手中（频次 +1），新进入窗口的 candies[i] 分给妹妹（频次 -1，归零则删除键），每次更新 ans = max(ans, cnt.size())。
//
// 【图示推演】
// candies = [1, 2, 2, 3, 4, 3], k = 3
//   初始窗口 [1,2,2], 保留 [3,4,3] -> cnt={3:2, 4:1}, ans=2
//   i=3: 窗口 [2,2,3], +1 -3 -> cnt={3:1, 4:1, 1:1}, size=3 -> ans=3
//   i=4: 窗口 [2,3,4], +2 -4 -> cnt={3:1, 1:1, 2:1}, size=3 -> ans=3
//   i=5: 窗口 [3,4,3], +2 -3 -> cnt={1:1, 2:2}, size=2 -> 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素进出哈希表各常数次。
// 空间复杂度：O(n)，哈希表最多存储 n 种不同口味。
// ============================================================================
// clang-format on

class Solution {
    public int shareCandies(int[] candies, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        int n = candies.length;
        for (int i = k; i < n; ++i) {
            // 初始化窗口外的保留糖果口味频次
            cnt.merge(candies[i], 1, Integer::sum);
        }
        int ans = cnt.size();
        for (int i = k; i < n; ++i) {
            // 窗口右移：收回 candies[i-k]，分出 candies[i]
            cnt.merge(candies[i - k], 1, Integer::sum);
            // 频次减至 0 时删除该口味键，更新最大独特口味数
            if (cnt.merge(candies[i], -1, Integer::sum) == 0) {
                cnt.remove(candies[i]);
            }
            ans = Math.max(ans, cnt.size());
        }
        return ans;
    }
}