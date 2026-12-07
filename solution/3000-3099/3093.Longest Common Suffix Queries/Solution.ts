// ============================================================================
// 3093. 最长公共后缀查询 - 方法一：字典树
//
// 【题目描述】
// 给你两个字符串数组 wordsContainer 和 wordsQuery 。
//
// 对于每个 wordsQuery[i] ，你需要从 wordsContainer 中找到一个与 wordsQuery[i] 有 最长公共后缀 的字符串。如果 wordsContainer 中有两个或者更多字符串有最长公共后缀，那么答案为长度 最短 的。如果有超过两个字符串有 相同 最短长度，那么答案为它们在 wordsContainer 中出现 更早 的一个。
//
// 请你返回一个整数数组 ans ，其中 ans[i]是 wordsContainer中与 wordsQuery[i] 有 最长公共后缀 字符串的下标。
//
// 示例 1：
//
// 输入：wordsContainer = ["abcd","bcd","xbcd"], wordsQuery = ["cd","bcd","xyz"]
//
// 输出：[1,1,1]
//
// 解释：
//
// 我们分别来看每一个 wordsQuery[i] ：
//
// - 对于 wordsQuery[0] = "cd" ，wordsContainer 中有最长公共后缀 "cd" 的字符串下标分别为 0 ，1 和 2 。这些字符串中，答案是下标为 1 的字符串，因为它的长度为 3 ，是最短的字符串。
//
// - 对于 wordsQuery[1] = "bcd" ，wordsContainer 中有最长公共后缀 "bcd" 的字符串下标分别为 0 ，1 和 2 。这些字符串中，答案是下标为 1 的字符串，因为它的长度为 3 ，是最短的字符串。
//
// - 对于 wordsQuery[2] = "xyz" ，wordsContainer 中没有字符串跟它有公共后缀，所以最长公共后缀为 "" ，下标为 0 ，1 和 2 的字符串都得到这一公共后缀。这些字符串中， 答案是下标为 1 的字符串，因为它的长度为 3 ，是最短的字符串。
//
// 示例 2：
//
// 输入：wordsContainer = ["abcdefgh","poiuygh","ghghgh"], wordsQuery = ["gh","acbfgh","acbfegh"]
//
// 输出：[2,0,2]
//
// 解释：
//
// 我们分别来看每一个 wordsQuery[i] ：
//
// - 对于 wordsQuery[0] = "gh" ，wordsContainer 中有最长公共后缀 "gh" 的字符串下标分别为 0 ，1 和 2 。这些字符串中，答案是下标为 2 的字符串，因为它的长度为 6 ，是最短的字符串。
//
// - 对于 wordsQuery[1] = "acbfgh" ，只有下标为 0 的字符串有最长公共后缀 "fgh" 。所以尽管下标为 2 的字符串是最短的字符串，但答案是 0 。
//
// - 对于 wordsQuery[2] = "acbfegh" ，wordsContainer 中有最长公共后缀 "gh" 的字符串下标分别为 0 ，1 和 2 。这些字符串中，答案是下标为 2 的字符串，因为它的长度为 6 ，是最短的字符串。
//
// 提示：
//
// - 1 <= wordsContainer.length, wordsQuery.length <= 10^4
//
// - 1 <= wordsContainer[i].length <= 5 * 10^3
//
// - 1 <= wordsQuery[i].length <= 5 * 10^3
//
// - wordsContainer[i] 只包含小写英文字母。
//
// - wordsQuery[i] 只包含小写英文字母。
//
// - wordsContainer[i].length 的和至多为 5 * 10^5 。
//
// - wordsQuery[i].length 的和至多为 5 * 10^5 。
//
// 【算法思路】
// 1. 公共后缀等价于字符串反转后的公共前缀，因此将 wordsContainer 中每个字符串倒序插入字典树。
// 2. 字典树每个节点维护经过该节点的最短字符串长度 length 和对应下标 idx；按顺序插入时，仅当新字符串严格更短（len < node.length）才更新，天然满足「同最短长度取更早下标」。
// 3. 查询 wordsQuery[i] 时同样倒序沿字典树向下匹配，尽可能走深；遇到空子节点时停止，当前节点的 idx 即为最长公共后缀对应的最优下标。
//
// 【图示推演】
// 以 wordsContainer = [「abcd」, 「bcd」, 「xbcd」], wordsQuery = [「cd」, 「xyz」] 为例：
// 倒序插入：root 记最短 len=3, idx=1 (「bcd」)；路径 'd'->'c'->'b' 沿途节点均记 len=3, idx=1。
// 查询 「cd」：倒序走 'd'->'c'，停在节点 'c'，返回 idx = 1。
// 查询 「xyz」：倒序首字符 'z' 无子节点，停在 root，返回 root.idx = 1。
//
// 【复杂度分析】
// 时间复杂度：O(L1 * |Σ| + L2)，其中 L1、L2 分别为 wordsContainer 与 wordsQuery 的总字符数，|Σ| = 26。
// 空间复杂度：O(L1 * |Σ|)，为字典树节点占用的空间。
// ============================================================================

class Trie {
    private children: Trie[] = new Array<Trie>(26);
    private length: number = Infinity;
    private idx: number = Infinity;

    public insert(w: string, i: number): void {
        let node: Trie = this;
        // 根节点维护全局最短字符串下标以应对无公共后缀情况
        if (node.length > w.length) {
            node.length = w.length;
            node.idx = i;
        }
        // 倒序插入字符串，沿途仅在长度严格更小时更新 idx
        for (let k: number = w.length - 1; k >= 0; --k) {
            let idx: number = w.charCodeAt(k) - 'a'.charCodeAt(0);
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
            if (node.length > w.length) {
                node.length = w.length;
                node.idx = i;
            }
        }
    }

    public query(w: string): number {
        let node: Trie = this;
        // 倒序匹配最长公共后缀，无法继续时返回当前节点的 idx
        for (let k: number = w.length - 1; k >= 0; --k) {
            let idx: number = w.charCodeAt(k) - 'a'.charCodeAt(0);
            if (node.children[idx] == null) {
                break;
            }
            node = node.children[idx];
        }
        return node.idx;
    }
}

function stringIndices(wordsContainer: string[], wordsQuery: string[]): number[] {
    const trie: Trie = new Trie();
    for (let i: number = 0; i < wordsContainer.length; ++i) {
        trie.insert(wordsContainer[i], i);
    }
    const n: number = wordsQuery.length;
    const ans: number[] = new Array<number>(n);
    for (let i: number = 0; i < n; ++i) {
        ans[i] = trie.query(wordsQuery[i]);
    }
    return ans;
}
