// clang-format off
// ============================================================================
// 3160. 所有球里面不同颜色的数目 - 方法一：双哈希表动态维护
//
// 【算法思路】
// 由于 limit 可达 10^9，不能直接开数组，改用哈希表 g 记录「球编号 -> 当前颜色」，用哈希表 cnt 记录「颜色 -> 该颜色的球数量」。
// 处理染色操作 (x, y) 时：先将新颜色 y 的计数加 1；若球 x 此前已被染过色，则将其旧颜色的计数减 1，若归零则从 cnt 中删除该颜色。
// 随后更新 g[x] = y，此时哈希表 cnt 的键数量即为当前所有球中不同颜色的总数。
//
// 【图示推演】
// 以 queries = [[1,4], [2,5], [1,3], [3,4]] 为例：
//   [1,4]: g={1:4}, cnt={4:1}                -> 颜色数 1
//   [2,5]: g={1:4,2:5}, cnt={4:1,5:1}        -> 颜色数 2
//   [1,3]: 旧色 4 归零删除, cnt={5:1,3:1}     -> 颜色数 2
//   [3,4]: g={1:3,2:5,3:4}, cnt={5:1,3:1,4:1}-> 颜色数 3，返回 [1,2,2,3]。
//
// 【复杂度分析】
// 时间复杂度：O(m)，其中 m 为 queries 长度，每次查询的哈希表操作均为均摊 O(1)。
// 空间复杂度：O(m)，两个哈希表最多各存储 m 个键值对。
// ============================================================================
// clang-format on

class Solution {
    public int[] queryResults(int limit, int[][] queries) {
        Map<Integer, Integer> g = new HashMap<>();
        Map<Integer, Integer> cnt = new HashMap<>();
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            int x = queries[i][0], y = queries[i][1];
            // 将新颜色 y 的出现次数加 1
            cnt.merge(y, 1, Integer::sum);
            // 若球 x 已有旧颜色，则旧颜色计数减 1，若减为 0 则从 cnt 中移除
            if (g.containsKey(x) && cnt.merge(g.get(x), -1, Integer::sum) == 0) {
                cnt.remove(g.get(x));
            }
            g.put(x, y);
            // 记录本次染色后不同颜色的总数
            ans[i] = cnt.size();
        }
        return ans;
    }
}