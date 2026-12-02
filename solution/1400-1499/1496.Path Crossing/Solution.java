// clang-format off
// ============================================================================
// 1496. 判断路径是否相交 - 方法一：哈希表
// 【算法思路】
// 从原点 (0, 0) 出发按字符串 path 逐步更新二维坐标 (i, j)，并使用哈希集合记录所有访问过的坐标。
// 由于路径长度不超过 10^4，可将二维坐标编码为唯一整数 i * 20000 + j（或直接使用元组）存入集合；若某步到达的坐标已在集合中，说明路径相交。
// 【图示推演】
// path = 「NESWW」, 初始 (0,0), vis = {(0,0)}
// N -> (-1,0), E -> (-1,1), S -> (0,1), W -> (0,0)
// (0,0) 已存在于 vis 中 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为路径字符串长度。
// ============================================================================
// clang-format on

class Solution {
    public boolean isPathCrossing(String path) {
        int i = 0, j = 0;
        Set<Integer> vis = new HashSet<>();
        // 将起始原点加入已访问集合
        vis.add(0);
        for (int k = 0, n = path.length(); k < n; ++k) {
            switch (path.charAt(k)) {
                case 'N' -> --i;
                case 'S' -> ++i;
                case 'E' -> ++j;
                case 'W' -> --j;
            }
            // 将二维坐标无冲突编码为单个整数
            int t = i * 20000 + j;
            // add 返回 false 表示该坐标此前已访问，路径相交
            if (!vis.add(t)) {
                return true;
            }
        }
        return false;
    }
}