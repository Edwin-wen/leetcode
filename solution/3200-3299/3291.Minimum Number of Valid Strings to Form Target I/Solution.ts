// ============================================================================
// 3291. 形成目标字符串需要的最少字符串数 I - 方法一：字典树 + 记忆化搜索
// 【算法思路】
// 任意单词的前缀都是有效字符串，将 words 全部插入字典树（Trie）后，从根节点沿路径走过的每个非空节点都对应一个有效前缀。
// 定义 dfs(i) 表示拼出 target[i..] 所需的最少有效字符串数；从字典树根出发沿 target[i..j] 匹配，每成功进入一个节点即可切分一次并用 1 + dfs(j+1) 更新答案，配合记忆化避免重复计算。
// 【图示推演】
// words = [「abc」, 「aaaaa」, 「bcdef」], target = 「aabcdabc」
// Trie 根 -> a -> a -> a..., a -> b -> c, b -> c -> d -> e -> f
// i=0: 匹配 「a」(1+dfs(1)), 「aa」(1+dfs(2))
// i=2: 匹配 「b」「bc」「bcd」 -> 1+dfs(5); i=5: 匹配 「abc」 -> 1+dfs(8)=1
// 最优切分: 「aa」 + 「bcd」 + 「abc」 => 3 段
// 【复杂度分析】
// 时间复杂度：O(n^2 + L)，其中 n = len(target)，L 为 words 中所有字符串的总长度。
// 空间复杂度：O(n + L)，字典树占用 O(L) 空间，记忆化数组与递归栈占用 O(n) 空间。
// ============================================================================

class Trie {
    children: (Trie | null)[] = Array(26).fill(null);

    // 将单词逐字符插入字典树
    insert(word: string): void {
        let node: Trie = this;
        for (const c of word) {
            const i = c.charCodeAt(0) - 'a'.charCodeAt(0);
            if (!node.children[i]) {
                node.children[i] = new Trie();
            }
            node = node.children[i];
        }
    }
}

function minValidStrings(words: string[], target: string): number {
    const n = target.length;
    // 构建字典树并插入所有单词
    const trie = new Trie();
    for (const w of words) {
        trie.insert(w);
    }
    const inf = 1 << 30;
    const f = Array(n).fill(0);

    const dfs = (i: number): number => {
        if (i >= n) {
            return 0;
        }
        if (f[i]) {
            return f[i];
        }
        f[i] = inf;
        let node: Trie | null = trie;
        for (let j = i; j < n; ++j) {
            const k = target[j].charCodeAt(0) - 'a'.charCodeAt(0);
            // 子节点不存在则停止向右扩展
            if (!node?.children[k]) {
                break;
            }
            node = node.children[k];
            // 成功匹配有效前缀 target[i..j]，递归更新 f[i]
            f[i] = Math.min(f[i], 1 + dfs(j + 1));
        }
        return f[i];
    };

    const ans = dfs(0);
    return ans < inf ? ans : -1;
}
