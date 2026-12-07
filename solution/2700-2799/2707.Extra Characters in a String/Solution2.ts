// ============================================================================
// 2707. 字符串中的额外字符 - 方法二：字典树 + 动态规划
//
// 【算法思路】
// 将字典中所有单词逆序插入字典树（Trie），从而避免方法一中重复构造子串的开销。
// 计算 f[i] 时，先置 f[i] = f[i - 1] + 1，再让指针 j 从 i - 1 向左扫描并沿字典树向下走；一旦失配立即提前结束，若遇到单词结尾节点则用 f[j] 更新 f[i]。
//
// 【图示推演】
// 逆序 Trie 存入 「teel」(leet) 与 「edoc」(code)：
//   i=4 (s[0..4)=「leet」): j=3(t)->2(e)->1(e)->0(l, isEnd=true)
//     命中单词，更新 f[4] = min(f[4], f[0]) = 0
//   i=5 (s[4]=「s」): 根节点无「s」子节点，直接 break，f[5] = 1
//
// 【复杂度分析】
// 时间复杂度：O(n^2 + L)，消除了子串切片拷贝。
// 空间复杂度：O(n + L * 26)，字典树节点与 DP 数组空间。
// ============================================================================

class Node {
    children: (Node | null)[] = Array(26).fill(null);
    isEnd: boolean = false;
}

function minExtraChar(s: string, dictionary: string[]): number {
    const root = new Node();
    for (const w of dictionary) {
        let node = root;
        // 将字典中的单词逆序插入字典树
        for (let k = w.length - 1; ~k; --k) {
            const i = w.charCodeAt(k) - 'a'.charCodeAt(0);
            if (node.children[i] === null) {
                node.children[i] = new Node();
            }
            node = node.children[i] as Node;
        }
        node.isEnd = true;
    }

    const n = s.length;
    const f: number[] = Array(n + 1).fill(0);
    for (let i = 1; i <= n; ++i) {
        f[i] = f[i - 1] + 1;
        let node = root;
        for (let j = i - 1; ~j; --j) {
            // 从 i-1 向左沿字典树匹配后缀
            node = (node.children[s.charCodeAt(j) - 'a'.charCodeAt(0)] as Node) || null;
            if (node === null) {
                break;
            }
            // 匹配到完整单词时尝试更新 f[i]
            if (node.isEnd && f[j] < f[i]) {
                f[i] = f[j];
            }
        }
    }

    return f[n];
}
