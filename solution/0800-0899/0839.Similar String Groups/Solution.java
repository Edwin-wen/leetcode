// clang-format off
// ============================================================================
// 839. 相似字符串组 - 方法一：并查集
// 【题目描述】
// 如果交换字符串 X 中的两个不同位置的字母，使得它和字符串 Y 相等，那么称 X 和 Y 两个字符串相似。如果这两个字符串本身是相等的，那它们也是相似的。
//
// 例如，"tars" 和 "rats" 是相似的 (交换 0 与 2 的位置)； "rats" 和 "arts" 也是相似的，但是 "star" 不与 "tars"，"rats"，或 "arts" 相似。
//
// 总之，它们通过相似性形成了两个关联组：{"tars", "rats", "arts"} 和 {"star"}。注意，"tars" 和 "arts" 是在同一组中，即使它们并不相似。形式上，对每个组而言，要确定一个单词在组中，只需要这个词和该组中至少一个单词相似。
//
// 给你一个字符串列表 strs。列表中的每个字符串都是 strs 中其它所有字符串的一个字母异位词。请问 strs 中有多少个相似字符串组？
//
// 示例 1：
//
// 输入：strs = ["tars","rats","arts","star"]
// 输出：2
//
// 示例 2：
//
// 输入：strs = ["omv","ovm"]
// 输出：1
//
// 提示：
//
// - 1 <= strs.length <= 300
//
// - 1 <= strs[i].length <= 300
//
// - strs[i] 只包含小写字母。
//
// - strs 中的所有单词都具有相同的长度，且是彼此的字母异位词。
//
// 【算法思路】
// 题目保证 strs 中所有字符串互为字母异位词，因此两个字符串相似（相等或交换两个位置后相等）当且仅当它们对应位置字符不同的个数 diff <= 2。
// 相似关系具有传递性，相似字符串组的数量即无向图的连通分量个数，适合用带路径压缩和按秩合并的并查集维护。
// 初始连通分量数为 n，枚举所有字符串对 (i, j)：若 diff <= 2 且并查集合并成功，则连通分量数减 1；最终剩余的连通分量数即为答案。
// 【图示推演】
// 以 strs = [「tars」, 「rats」, 「arts」, 「star」] 为例（初始 cnt = 4）：
//   (0,1) tars vs rats: diff=2 -> 合并，cnt=3 ({0,1}, {2}, {3})
//   (1,2) rats vs arts: diff=2 -> 合并，cnt=2 ({0,1,2}, {3})
//   star 与其余串 diff 均 > 2 -> 独立成组，最终返回 2。
// 【复杂度分析】
// 时间复杂度：O(n^2 * (m + α(n)))，枚举 O(n^2) 对字符串，每对比较耗时 O(m)。
// 空间复杂度：O(n)，用于并查集的父指针数组与集合大小数组。
// ============================================================================
// clang-format on

class UnionFind {
    private final int[] p;
    private final int[] size;

    public UnionFind(int n) {
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        if (p[x] != x) {
            // 带路径压缩的并查集 find 操作
            p[x] = find(p[x]);
        }
        return p[x];
    }

    public boolean union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }
}

class Solution {
    public int numSimilarGroups(String[] strs) {
        int n = strs.length, m = strs[0].length();
        UnionFind uf = new UnionFind(n);
        int cnt = n;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                int diff = 0;
                for (int k = 0; k < m; ++k) {
                    // 统计两字符串对应位置字符不同的个数
                    if (strs[i].charAt(k) != strs[j].charAt(k)) {
                        ++diff;
                    }
                }
                // diff <= 2 说明相似，成功合并后分组数减 1
                if (diff <= 2 && uf.union(i, j)) {
                    --cnt;
                }
            }
        }
        return cnt;
    }
}
