// clang-format off
// ============================================================================
// 2857. 统计距离为 k 的点对 - 方法一：哈希表 + 枚举
//
// 【算法思路】
// 由于 (x1 ^ x2) >= 0 且 (y1 ^ y2) >= 0，且它们的和 k <= 100 很小，
// 遍历每个点 (x2, y2) 时，枚举 a = x1 ^ x2 ∈ [0, k]，则必有 b = y1 ^ y2 = k - a。
// 由异或自反性可得目标前驱点为 (x1, y1) = (a ^ x2, b ^ y2)。
// 用哈希表 cnt 维护已遍历过的点的频次，累加 cnt[(x1, y1)] 后再将 (x2, y2) 加入 cnt，自动保证 i < j 且不重不漏。
//
// 【图示推演】
// 以 coordinates = [[1,2], [4,2], [1,3], [5,2]], k = 5 为例：
//   点 (1,2): cnt 为空 -> 加入 cnt[(1,2)]=1
//   点 (4,2): 枚举 a=5,b=0 -> (5^4, 0^2)=(1,2) 在 cnt 中 (+1) -> 加入 (4,2)
//   点 (1,3): 无匹配 -> 加入 (1,3)
//   点 (5,2): 枚举 a=4,b=1 -> (4^5, 1^2)=(1,3) 在 cnt 中 (+1) => 共 2 对
//
// 【复杂度分析】
// 时间复杂度：O(n * k)（C++ 用 map 为 O(n * k * log n)），其中 n 为点数，k <= 100。
// 空间复杂度：O(n)，哈希表最多存储 n 个点。
// ============================================================================
// clang-format on

class Solution {
    public int countPairs(List<List<Integer>> coordinates, int k) {
        Map<List<Integer>, Integer> cnt = new HashMap<>();
        int ans = 0;
        for (var c : coordinates) {
            int x2 = c.get(0), y2 = c.get(1);
            // 枚举 x 方向异或值 a，y 方向异或值为 k - a
            for (int a = 0; a <= k; ++a) {
                int b = k - a;
                // 利用异或自反性反推目标点 (x1, y1)
                int x1 = a ^ x2, y1 = b ^ y2;
                ans += cnt.getOrDefault(List.of(x1, y1), 0);
            }
            // 先查询后插入，保证只统计 i < j 的点对
            cnt.merge(c, 1, Integer::sum);
        }
        return ans;
    }
}