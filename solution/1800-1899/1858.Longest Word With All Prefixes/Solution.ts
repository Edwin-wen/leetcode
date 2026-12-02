// ============================================================================
// 1858. 包含所有前缀的最长单词 - 方法一：前缀树（Trie）
//
// 【算法思路】
// 1. 构建一棵前缀树 Trie，每个节点包含长度为 26 的子节点数组 children 和单词结尾标记 isEnd。
// 2. 第一遍遍历 words，将所有单词插入前缀树，并在每个单词的末尾节点将 isEnd 置为 true。
// 3. 第二遍遍历 words，若当前单词 w 比当前最优解 ans 更长（或等长且字典序更小），则在前缀树中沿 w 的路径检查每个节点是否均满足 isEnd == true（即所有前缀均在词表中）；若全部满足则更新 ans。
//
// 【图示推演】
// 以 words = [「a」, 「app」, 「ap」, 「appl」, 「apple」, 「apply」] 为例：
//   插入前缀树后路径 a(E) -> p(E) -> p(E) -> l(E) -> e(E) / y(E)（E 表示 isEnd=true）
//   检查 「apple」：a, ap, app, appl, apple 均 isEnd=true -> ans = 「apple」
//   检查 「apply」：等长但 「apply」 > 「apple」，不更新 -> 返回 「apple」
//
// 【复杂度分析】
// - 时间复杂度：O(sum(|w|))，插入与查询每个单词均线性遍历其字符。
// - 空间复杂度：O(sum(|w|) * 26)，前缀树节点数组空间。
// ============================================================================

class Trie {
    private children: (Trie | null)[] = Array(26).fill(null);
    private isEnd: boolean = false;

    insert(w: string): void {
        let node: Trie = this;
        for (const c of w) {
            const idx: number = c.charCodeAt(0) - 'a'.charCodeAt(0);
            if (!node.children[idx]) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx] as Trie;
        }
        // 标记单词结尾
        node.isEnd = true;
    }

    search(w: string): boolean {
        let node: Trie = this;
        for (const c of w) {
            const idx: number = c.charCodeAt(0) - 'a'.charCodeAt(0);
            node = node.children[idx] as Trie;
            // 检查每个前缀是否都在词表中
            if (!node.isEnd) {
                return false;
            }
        }
        return true;
    }
}

function longestWord(words: string[]): string {
    const trie: Trie = new Trie();
    for (const w of words) {
        trie.insert(w);
    }
    let ans: string = '';
    for (const w of words) {
        // 按长度和字典序更新满足条件的最长单词
        if ((w.length > ans.length || (w.length === ans.length && w < ans)) && trie.search(w)) {
            ans = w;
        }
    }
    return ans;
}
