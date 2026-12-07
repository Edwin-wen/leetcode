// ============================================================================
// 212. 单词搜索 II - 方法一：前缀树 + 网格 DFS 回溯
//
// 【题目描述】
// 给定一个 m x n 二维字符网格 board 和一个单词（字符串）列表 words， 返回所有二维网格上的单词 。
//
// 单词必须按照字母顺序，通过 相邻的单元格 内的字母构成，其中“相邻”单元格是那些水平相邻或垂直相邻的单元格。同一个单元格内的字母在一个单词中不允许被重复使用。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]], words = ["oath","pea","eat","rain"]
// 输出：["eat","oath"]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：board = [["a","b"],["c","d"]], words = ["abcb"]
// 输出：[]
//
// 提示：
//
// - m == board.length
//
// - n == board[i].length
//
// - 1 <= m, n <= 12
//
// - board[i][j] 是一个小写英文字母
//
// - 1 <= words.length <= 3 * 10^4
//
// - 1 <= words[i].length <= 10
//
// - words[i] 由小写英文字母组成
//
// - words 中的所有字符串互不相同
//
// 【算法思路】
// 将待查找列表 words 中的所有单词先插入同一棵前缀树，在词尾节点记录该单词在 words 中的下标 ref（非词尾置为 -1）。
// 从棋盘 board 的每个格子出发进行四方向 DFS 回溯，并同步在前缀树上向下走一步：若前缀树上不存在当前格子字符的子节点，立即剪枝返回，避免无效搜索。
// 到达节点时若 ref >= 0，将对应单词加入结果集并将 ref 重置为 -1 以去重；搜索期间用「#」原地标记已访问格子，回溯时恢复原字符。
//
// 【图示推演】
// board 首行 [o, a, a, n]，words = [「oath」, 「eat」]：
//   前缀树根孩子含 {o, e}
//   从 (0,0)='o' 出发 -> 命中树边 'o' -> 向右 (0,1)='a' -> 向下 (1,1)='t' -> 向左 ... -> 到达「oath」词尾(ref=0)
//   收集「oath」并置 ref=-1，防止另一条路径重复收集同一单词
//
// 【复杂度分析】
// 时间复杂度：O(m · n · 3^(L - 1))，m、n 为网格尺寸，L 为最长单词长度（除首步 4 向外每步至多 3 个新方向）。
// 空间复杂度：O(k · L)，k 为 words 单词总数，主要为前缀树节点占用。
// ============================================================================

class Trie {
    children: Trie[];
    ref: number;

    constructor() {
        this.children = new Array(26);
        this.ref = -1;
    }

    insert(w: string, ref: number): void {
        let node: Trie = this;
        for (let i = 0; i < w.length; i++) {
            const c = w.charCodeAt(i) - 97;
            if (node.children[c] == null) {
                node.children[c] = new Trie();
            }
            node = node.children[c];
        }
        node.ref = ref;
    }
}

function findWords(board: string[][], words: string[]): string[] {
    const tree = new Trie();
    // 预先把所有单词注入前缀树以便 DFS 同步剪枝
    for (let i = 0; i < words.length; ++i) {
        tree.insert(words[i], i);
    }
    const m = board.length;
    const n = board[0].length;
    const ans: string[] = [];
    const dirs: number[] = [-1, 0, 1, 0, -1];
    const dfs = (node: Trie, i: number, j: number) => {
        const idx = board[i][j].charCodeAt(0) - 97;
        // 若当前格子字符无法在前缀树中延续，立即剪枝返回
        if (node.children[idx] == null) {
            return;
        }
        node = node.children[idx];
        // 收集命中的单词并将 ref 置为 -1 避免重复统计
        if (node.ref != -1) {
            ans.push(words[node.ref]);
            node.ref = -1;
        }
        const c = board[i][j];
        // 用「#」临时占位防重访，回溯时复原
        board[i][j] = '#';
        for (let k = 0; k < 4; ++k) {
            const x = i + dirs[k];
            const y = j + dirs[k + 1];
            if (x >= 0 && x < m && y >= 0 && y < n && board[x][y] != '#') {
                dfs(node, x, y);
            }
        }
        board[i][j] = c;
    };
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            dfs(tree, i, j);
        }
    }
    return ans;
}
