// ============================================================================
// 3253. 最小代价构造字符串（简单） - 方法一：字典树 + 记忆化搜索
// 【算法思路】
// 将所有 words 插入字典树，并在每个单词结尾节点维护最小代价 node.cost。
// 定义 dfs(i) 表示构造后缀 target[i:] 的最小代价：从字典树根出发沿 target[i..n-1] 向下走，每走到一个有效节点就尝试转移 node.cost + dfs(j + 1)，若某字符无对应子节点则立即终止当前匹配。使用记忆化数组 f 避免重复计算。
// 【图示推演】
// 以 target = 「abcdef」, words = [「abc」,「d」,「ef」], costs = [1,1,5] 为例：
// dfs(0): 沿字典树匹配 「abc」(j=2, cost=1) -> 1 + dfs(3)
// dfs(3): 匹配 「d」(j=3, cost=1) -> 1 + dfs(4)
// dfs(4): 匹配 「ef」(j=5, cost=5) -> 5 + dfs(6)=5 -> dfs(0) = 1+1+5 = 7。
// 【复杂度分析】
// 时间复杂度 O(n^2 + L)，空间复杂度 O(n + L)，其中 n 为 target 长度，L 为 words 总长度。
// ============================================================================

const inf = 1 << 29;

class Trie {
    children: (Trie | null)[];
    cost: number;

    constructor() {
        this.children = Array(26).fill(null);
        this.cost = inf;
    }

    insert(word: string, cost: number): void {
        let node: Trie = this;
        for (const c of word) {
            const idx = c.charCodeAt(0) - 97;
            if (!node.children[idx]) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx]!;
        }
        // 在字典树终点保留最小代价
        node.cost = Math.min(node.cost, cost);
    }
}

function minimumCost(target: string, words: string[], costs: number[]): number {
    const trie = new Trie();
    for (let i = 0; i < words.length; ++i) {
        trie.insert(words[i], costs[i]);
    }

    const n = target.length;
    const f: number[] = Array(n).fill(0);
    const dfs = (i: number): number => {
        if (i >= n) {
            return 0;
        }
        // 记忆化数组命中时直接返回
        if (f[i]) {
            return f[i];
        }
        f[i] = inf;
        let node: Trie | null = trie;
        for (let j = i; j < n; ++j) {
            const idx = target.charCodeAt(j) - 97;
            if (!node?.children[idx]) {
                return f[i];
            }
            node = node.children[idx];
            // 沿字典树匹配 target[i..j] 并转移至 dfs(j + 1)
            f[i] = Math.min(f[i], node!.cost + dfs(j + 1));
        }
        return f[i];
    };

    const ans = dfs(0);
    return ans < inf ? ans : -1;
}
