// ============================================================================
// 1061. 按字典序排列最小的等效字符串 - 方法一：并查集（按最小字母合并）
//
// 【题目描述】
// 给出长度相同的两个字符串s1 和 s2 ，还有一个字符串 baseStr 。
//
// 其中 s1[i] 和 s2[i] 是一组等价字符。
//
// - 举个例子，如果 s1 = "abc" 且 s2 = "cde"，那么就有 'a' == 'c', 'b' == 'd', 'c' == 'e'。
//
// 等价字符遵循任何等价关系的一般规则：
//
// - 自反性 ：'a' == 'a'
//
// - 对称性 ：'a' == 'b' 则必定有 'b' == 'a'
//
// - 传递性 ：'a' == 'b' 且 'b' == 'c' 就表明 'a' == 'c'
//
// 例如， s1 = "abc" 和 s2 = "cde" 的等价信息和之前的例子一样，那么 baseStr = "eed" , "acd" 或 "aab"，这三个字符串都是等价的，而 "aab" 是 baseStr 的按字典序最小的等价字符串
//
// 利用 s1 和 s2 的等价信息，找出并返回 baseStr 的按字典序排列最小的等价字符串。
//
// 示例 1：
//
// 输入：s1 = "parker", s2 = "morris", baseStr = "parser"
// 输出："makkek"
// 解释：根据 A 和 B 中的等价信息，我们可以将这些字符分为 [m,p], [a,o], [k,r,s], [e,i] 共 4 组。每组中的字符都是等价的，并按字典序排列。所以答案是 "makkek"。
//
// 示例 2：
//
// 输入：s1 = "hello", s2 = "world", baseStr = "hold"
// 输出："hdld"
// 解释：根据 A 和 B 中的等价信息，我们可以将这些字符分为 [h,w], [d,e,o], [l,r] 共 3 组。所以只有 S 中的第二个字符 'o' 变成 'd'，最后答案为 "hdld"。
//
// 示例 3：
//
// 输入：s1 = "leetcode", s2 = "programs", baseStr = "sourcecode"
// 输出："aauaaaaada"
// 解释：我们可以把 A 和 B 中的等价字符分为 [a,o,e,r,s,c], [l,p], [g,t] 和 [d,m] 共 4 组，因此 S 中除了 'u' 和 'd' 之外的所有字母都转化成了 'a'，最后答案为 "aauaaaaada"。
//
// 提示：
//
// - 1 <= s1.length, s2.length, baseStr <= 1000
//
// - s1.length == s2.length
//
// - 字符串s1, s2, and baseStr 仅由从 'a' 到 'z' 的小写英文字母组成。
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

function smallestEquivalentString(s1: string, s2: string, baseStr: string): string {
    const p: number[] = Array.from({ length: 26 }, (_, i) => i);

    const find = (x: number): number => {
        // 路径压缩查找字符所在集合的最小代表元
        if (p[x] !== x) {
            p[x] = find(p[x]);
        }
        return p[x];
    };

    for (let i = 0; i < s1.length; i++) {
        const x = s1.charCodeAt(i) - 'a'.charCodeAt(0);
        const y = s2.charCodeAt(i) - 'a'.charCodeAt(0);
        const px = find(x);
        const py = find(y);
        // 合并时令较小字母对应的根成为父节点
        if (px < py) {
            p[py] = px;
        } else {
            p[px] = py;
        }
    }

    const s: string[] = [];
    for (let i = 0; i < baseStr.length; i++) {
        const c = baseStr.charCodeAt(i) - 'a'.charCodeAt(0);
        // 映射 baseStr 中各字符为对应等价类的最小字符
        s.push(String.fromCharCode('a'.charCodeAt(0) + find(c)));
    }
    return s.join('');
}
