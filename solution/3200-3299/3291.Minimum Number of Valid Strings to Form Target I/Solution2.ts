// ============================================================================
// 3291. 形成目标字符串需要的最少字符串数 I - 方法二：字典树 + 动态规划
// 【算法思路】
// 将 words 插入字典树以快速判断 target[i..j] 是否为某个单词的前缀。
// 定义 f[i] 表示拼出后缀 target[i..] 所需的最少有效字符串数，边界 f[n] = 0；倒序枚举起点 i，从字典树根沿 target[i..] 向下匹配，每经过一个存在节点即用 1 + f[j+1] 更新 f[i]。
// 【图示推演】
// target = 「aabcdabc」, n = 8, f[8] = 0
// i=5 (「abc」): Trie 匹配到 j=7 -> f[5] = 1 + f[8] = 1
// i=2 (「bcd」): Trie 匹配到 j=4 -> f[2] = 1 + f[5] = 2
// i=0 (「aa」):  Trie 匹配到 j=1 -> f[0] = 1 + f[2] = 3
// 【复杂度分析】
// 时间复杂度：O(n^2 + L)，其中 n = len(target)，L 为 words 所有字符串总长度。
// 空间复杂度：O(n + L)，用于存储字典树与一维 DP 数组 f。
// ============================================================================

class Trie {
    children: (Trie | null)[] = Array(26).fill(null);

    // 将单词插入字典树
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
    const trie = new Trie();
    for (const w of words) {
        trie.insert(w);
    }
    const inf = 1 << 30;
    // 初始化 DP 表 f，f[n] = 0
    const f: number[] = Array(n + 1).fill(inf);
    f[n] = 0;
    for (let i = n - 1; i >= 0; --i) {
        let node: Trie | null = trie;
        for (let j = i; j < n; ++j) {
            const k = target.charCodeAt(j) - 97;
            // 子节点为空时停止继续匹配
            if (!node?.children[k]) {
                break;
            }
            node = node.children[k];
            // 用 1 + f[j+1] 更新拼出 target[i..] 的最少段数
            f[i] = Math.min(f[i], 1 + f[j + 1]);
        }
    }
    return f[0] < inf ? f[0] : -1;
}
