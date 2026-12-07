// clang-format off
// ============================================================================
// 3143. 正方形中的最多点数 - 方法一：哈希表 + 排序
//
// 【算法思路】
// 以原点为中心、边平行于坐标轴的正方形，其半边长为 d 时，能包含所有满足 max(|x|, |y|) <= d 的点（切比雪夫距离）。
// 按切比雪夫距离 key = max(|x|, |y|) 将所有点分桶并按 key 从小到大遍历：每层依次检查该层所有点的标签是否已在之前或本层出现过，若出现重复则该层及更大正方形均不合法，立即返回已累计点数；否则将本层点数全部计入答案。
//
// 【图示推演】
// 示例：points = [[2,2],[-1,-2],[-4,4],[-3,1],[3,-3]], s = 「abdca」
//   按切比雪夫距离 max(|x|,|y|) 分桶排序：
//     d = 2: 点 0 (「a」), 点 1 (「b」) -> 标签均未重复，vis={a,b}，ans = 2
//     d = 3: 点 3 (「c」), 点 4 (「a」) -> 「a」 已在 vis 中，冲突！立即返回 ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，按切比雪夫距离排序或有序映射插入耗时 O(n log n)，n 为点数。
// 空间复杂度：O(n)，用于按距离分桶存储所有点的下标。
// ============================================================================
// clang-format on

class Solution {
    public int maxPointsInsideSquare(int[][] points, String s) {
        TreeMap<Integer, List<Integer>> g = new TreeMap<>();
        for (int i = 0; i < points.length; ++i) {
            int x = points[i][0], y = points[i][1];
            // 使用 TreeMap 按切比雪夫距离升序分桶
            int key = Math.max(Math.abs(x), Math.abs(y));
            g.computeIfAbsent(key, k -> new ArrayList<>()).add(i);
        }
        boolean[] vis = new boolean[26];
        int ans = 0;
        for (var idx : g.values()) {
            for (int i : idx) {
                int j = s.charAt(i) - 'a';
                if (vis[j]) {
                    // 当前层遇到已出现的标签，立即返回此前合法点数
                    return ans;
                }
                vis[j] = true;
            }
            // 本层无重复标签，将整层点数累加到答案
            ans += idx.size();
        }
        return ans;
    }
}