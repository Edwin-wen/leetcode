// clang-format off
// ============================================================================
// 2782. 唯一类别的数量 - 方法一：并查集
// 【算法思路】
// 1. 初始化大小为 n 的并查集，每个元素初始自成一个集合（p[i] = i）。
// 2. 枚举所有元素对 (a, b)（0 <= a < b < n），调用 haveSameCategory(a, b)，若返回 true 则合并两者所在集合。
// 3. 最终统计满足 p[i] == i 的根节点个数，即为唯一类别总数。
// 【图示推演】
// 例: n = 6, 类别 = [1, 1, 2, 2, 3, 3]
// 初始集合: {0}, {1}, {2}, {3}, {4}, {5}
// 合并同类对: (0,1), (2,3), (4,5) -> 形成 3 个连通分量 {0,1}, {2,3}, {4,5}
// 根节点个数 (i == p[i]) = 3 -> 返回 3
// 【复杂度分析】
// 时间复杂度：O(n^2 * α(n))；空间复杂度：O(n)，其中 α 为反阿克曼函数。
// ============================================================================
// clang-format on

/**
 * Definition for a category handler.
 * class CategoryHandler {
 *     public CategoryHandler(int[] categories);
 *     public boolean haveSameCategory(int a, int b);
 * };
 */
class Solution {
    private int[] p;

    public int numberOfCategories(int n, CategoryHandler categoryHandler) {
        p = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
        }
        for (int a = 0; a < n; ++a) {
            for (int b = a + 1; b < n; ++b) {
                // 若元素 a 与 b 属于同一类别，则合并两者所在集合
                if (categoryHandler.haveSameCategory(a, b)) {
                    p[find(a)] = find(b);
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 统计根节点数量，即最终不同类别的总数
            if (i == p[i]) {
                ++ans;
            }
        }
        return ans;
    }

    private int find(int x) {
        // 带路径压缩的并查集查找函数
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }
}