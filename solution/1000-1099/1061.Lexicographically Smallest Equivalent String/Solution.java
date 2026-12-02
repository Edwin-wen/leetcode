// clang-format off
// ============================================================================
// 1061. 按字典序排列最小的等效字符串 - 方法一：并查集（按最小字母合并）
//
// 【算法思路】
// 字符的等价关系具有自反性、对称性与传递性，恰好对应并查集维护的连通分量。
// 为 26 个小写字母建立父节点数组 p，合并一对等价字符的根节点 px 与 py 时，始终将字典序较大的根挂到较小的根下面，使每个等价类的代表元始终是该类中的最小字母。
// 处理完 s1 与 s2 后，将 baseStr 中的每个字符替换为 find(c) 对应的代表元字母即得字典序最小的等价串。
//
// 【图示推演】
// s1 = 「parker」, s2 = 「morris」, baseStr = 「parser」
// 合并等价对: (p,m)->m, (a,o)->a, (r,r)->r, (k,r)->k, (e,i)->e, (r,s)->k
// 等价类及最小代表元: {m,p}->m, {a,o}->a, {k,r,s}->k, {e,i}->e
// 逐位映射 「parser」: p->m, a->a, r->k, s->k, e->e, r->k -> 输出 「makkek」
//
// 【复杂度分析】
// 时间复杂度：O((n + m) * alpha(26))，其中 n = len(s1)，m = len(baseStr)；空间复杂度：O(26) = O(1)。
// ============================================================================
// clang-format on

class Solution {
    private final int[] p = new int[26];

    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        for (int i = 0; i < p.length; ++i) {
            p[i] = i;
        }
        for (int i = 0; i < s1.length(); ++i) {
            int x = s1.charAt(i) - 'a';
            int y = s2.charAt(i) - 'a';
            int px = find(x), py = find(y);
            // 合并两个等价类时总是将较大的根连向较小的根
            if (px < py) {
                p[py] = px;
            } else {
                p[px] = py;
            }
        }
        char[] s = baseStr.toCharArray();
        for (int i = 0; i < s.length; ++i) {
            // 把 baseStr 每个位置替换为其等价类的最小字母
            s[i] = (char) ('a' + find(s[i] - 'a'));
        }
        return String.valueOf(s);
    }

    private int find(int x) {
        // 递归查找并执行路径压缩
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }
}