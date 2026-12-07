// clang-format off
// ============================================================================
// 3102. 最小化曼哈顿距离 - 方法一：有序集合
//
// 【算法思路】
// 1. 两点 (x1, y1) 与 (x2, y2) 的曼哈顿距离可转化为切比雪夫距离：|x1 - x2| + |y1 - y2| = max(|(x1+y1)-(x2+y2)|, |(x1-y1)-(x2-y2)|)。
// 2. 因此点集中任意两点的最大曼哈顿距离，等于「x+y 的极差」与「x-y 的极差」两者中的较大值。
// 3. 将所有点的 x+y 和 x-y 分别加入两个有序多重集合，随后枚举移除每个点，用剩余集合的 (最大值 - 最小值) 计算当前最大距离并取最小值，再将该点插回。
//
// 【图示推演】
// 以 points = [[3,10], [5,15], [10,2], [4,4]] 为例：
// x+y 集合：{8, 12, 13, 20}；x-y 集合：{-10, -7, 0, 8}
// 移除 (10,2)（x+y=12, x-y=8）：剩余 x+y 极差 = 20-8 = 12，x-y 极差 = 0-(-10) = 10 -> 最大距离 12
// 枚举移除其余点后最大距离分别为 18、15、18，故最小值为 12。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为点的数量，每个点在有序集合中插入、删除、查极值均为 O(log n)。
// 空间复杂度：O(n)，用于存储两个有序集合。
// ============================================================================
// clang-format on

class Solution {
    public int minimumDistance(int[][] points) {
        TreeMap<Integer, Integer> tm1 = new TreeMap<>();
        TreeMap<Integer, Integer> tm2 = new TreeMap<>();
        for (int[] p : points) {
            int x = p[0], y = p[1];
            // 用 TreeMap 维护 x+y 与 x-y 的有序频次表
            tm1.merge(x + y, 1, Integer::sum);
            tm2.merge(x - y, 1, Integer::sum);
        }
        int ans = Integer.MAX_VALUE;
        for (int[] p : points) {
            int x = p[0], y = p[1];
            // 临时移除当前点（频次归零时从 TreeMap 中删除键）
            if (tm1.merge(x + y, -1, Integer::sum) == 0) {
                tm1.remove(x + y);
            }
            if (tm2.merge(x - y, -1, Integer::sum) == 0) {
                tm2.remove(x - y);
            }
            // 计算剩余点的最大曼哈顿距离并更新最小值
            ans = Math.min(
                ans, Math.max(tm1.lastKey() - tm1.firstKey(), tm2.lastKey() - tm2.firstKey()));
            tm1.merge(x + y, 1, Integer::sum);
            tm2.merge(x - y, 1, Integer::sum);
        }
        return ans;
    }
}