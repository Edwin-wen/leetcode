// clang-format off
// ============================================================================
// 990. 等式方程的可满足性 - 方法一：并查集
// 【算法思路】
// 等式关系具有自反性、对称性与传递性，构成等价类，适合使用大小为 26 的并查集维护所有小写字母的连通关系。
// 先遍历所有 「==」 方程，将两端字母所在的集合合并；再遍历所有 「!=」 方程，若两端字母已在同一集合中，则存在逻辑矛盾，返回 false，否则返回 true。
// 【图示推演】
// 示例：equations = [「a==b」, 「b!=c」, 「c==a」]
//   第一轮处理 「==」：合并 (a, b) -> {a, b}；合并 (c, a) -> {a, b, c}
//   第二轮处理 「!=」：检查 b!=c -> find(b) == find(c)，发生矛盾
//   返回 false
// 【复杂度分析】
// 时间复杂度：O(n + C * alpha(C))，其中 n 为方程数，C = 26。空间复杂度：O(C)。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public boolean equationsPossible(String[] equations) {
        p = new int[26];
        for (int i = 0; i < 26; ++i) {
            p[i] = i;
        }
        for (String e : equations) {
            int a = e.charAt(0) - 'a', b = e.charAt(3) - 'a';
            // 处理等式方程，合并两个变量的集合
            if (e.charAt(1) == '=') {
                p[find(a)] = find(b);
            }
        }
        for (String e : equations) {
            int a = e.charAt(0) - 'a', b = e.charAt(3) - 'a';
            // 处理不等式方程，若已在同一集合则返回 false
            if (e.charAt(1) == '!' && find(a) == find(b)) {
                return false;
            }
        }
        return true;
    }

    private int find(int x) {
        // 带路径压缩的并查集查找
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }
}