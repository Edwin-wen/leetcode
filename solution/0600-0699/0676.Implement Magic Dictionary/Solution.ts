// ============================================================================
// 676. 实现一个魔法字典 - 方法一：前缀树 + DFS 容错匹配
//
// 【题目描述】
// 设计一个使用单词列表进行初始化的数据结构，单词列表中的单词 互不相同 。 如果给出一个单词，请判定能否只将这个单词中一个字母换成另一个字母，使得所形成的新单词存在于你构建的字典中。
//
// 实现 MagicDictionary 类：
//
// - MagicDictionary() 初始化对象
//
// - void buildDict(String[] dictionary) 使用字符串数组 dictionary 设定该数据结构，dictionary 中的字符串互不相同
//
// - bool search(String searchWord) 给定一个字符串 searchWord ，判定能否只将字符串中 一个 字母换成另一个字母，使得所形成的新字符串能够与字典中的任一字符串匹配。如果可以，返回 true ；否则，返回 false 。
//
// 示例：
//
// 输入
// ["MagicDictionary", "buildDict", "search", "search", "search", "search"]
// [[], [["hello", "leetcode"]], ["hello"], ["hhllo"], ["hell"], ["leetcoded"]]
// 输出
// [null, null, false, true, false, false]
//
// 解释
// MagicDictionary magicDictionary = new MagicDictionary();
// magicDictionary.buildDict(["hello", "leetcode"]);
// magicDictionary.search("hello"); // 返回 False
// magicDictionary.search("hhllo"); // 将第二个 'h' 替换为 'e' 可以匹配 "hello" ，所以返回 True
// magicDictionary.search("hell"); // 返回 False
// magicDictionary.search("leetcoded"); // 返回 False
//
// 提示：
//
// - 1
//
// - 1
//
// - dictionary[i] 仅由小写英文字母组成
//
// - dictionary 中的所有字符串 互不相同
//
// - 1
//
// - searchWord 仅由小写英文字母组成
//
// - buildDict 仅在 search 之前调用一次
//
// - 最多调用 100 次 search
//
// 【算法思路】
// 先在 buildDict 中把词典里所有单词插入一棵 26 叉前缀树 Trie，并在单词末尾节点标记 isEnd = true。
// 查询 searchWord 时，从前缀树根节点出发执行带容错次数的深度优先搜索 dfs(i, node, diff)，其中 i 为当前匹配到 searchWord 的下标，diff 表示到目前为止已经替换过的字符次数（0 或 1）：
// 1) 递归终止：当 i == len(w) 时，必须同时满足 diff == 1（题目要求恰好替换一个字符，不能不替换）且 node.isEnd == true；
// 2) 不消耗替换次数：若当前字符对应的子节点 children[j] 存在，尝试沿原字符继续向下搜索 dfs(i + 1, children[j], diff)；
// 3) 消耗唯一一次替换机会：若当前 diff == 0，枚举所有不同于 j 的其它字符分支 k（children[k] 非空），将 diff 置为 1 继续搜索 dfs(i + 1, children[k], 1)。
//
// 【图示推演】
// 示例：dictionary = [「hello」, 「leetcode」], 查询 「hhllo」
// i=0 ('h'): 沿 'h' 走 -> diff=0
// i=1 ('h'): 'h' 无子节点，且 diff=0 -> 枚举替代分支 'e' (diff 变为 1)
// i=2..4 ('llo'): 沿着 'l' -> 'l' -> 'o' 成功走完，到达末尾 isEnd=true 且 diff==1 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：建树 O(n * l)，单次查询最坏 O(l * |Σ|)，其中 n 为字典单词数，l 为单词长度，|Σ| = 26（只允许一次分支分叉）。
// - 空间复杂度：O(n * l * |Σ|)，用于存储前缀树节点，递归深度为 O(l)。
// ============================================================================

class Trie {
    private children: Trie[] = Array(26).fill(null);
    private isEnd: boolean = false;

    constructor() {}

    insert(w: string): void {
        let node: Trie = this;
        for (const c of w) {
            const i: number = c.charCodeAt(0) - 'a'.charCodeAt(0);
            if (!node.children[i]) {
                node.children[i] = new Trie();
            }
            node = node.children[i];
        }
        node.isEnd = true;
    }

    search(w: string): boolean {
        const dfs = (i: number, node: Trie, diff: number): boolean => {
            // 到达查询词尾时，需同时满足 diff === 1 且 node.isEnd 为真
            if (i >= w.length) {
                return diff === 1 && node.isEnd;
            }
            const j: number = w.charCodeAt(i) - 'a'.charCodeAt(0);
            // 优先沿原字符分支继续向下递归匹配
            if (node.children[j] && dfs(i + 1, node.children[j], diff)) {
                return true;
            }
            // 若尚未消耗修改次数（diff === 0），枚举其它字符分支尝试一次替换
            if (diff === 0) {
                for (let k = 0; k < 26; k++) {
                    if (k !== j && node.children[k] && dfs(i + 1, node.children[k], 1)) {
                        return true;
                    }
                }
            }
            return false;
        };
        return dfs(0, this, 0);
    }
}

class MagicDictionary {
    private trie: Trie;

    constructor() {
        this.trie = new Trie();
    }

    buildDict(dictionary: string[]): void {
        for (const w of dictionary) {
            this.trie.insert(w);
        }
    }

    search(searchWord: string): boolean {
        return this.trie.search(searchWord);
    }
}

/**
 * Your MagicDictionary object will be instantiated and called as such:
 * var obj = new MagicDictionary()
 * obj.buildDict(dictionary)
 * var param_2 = obj.search(searchWord)
 */
