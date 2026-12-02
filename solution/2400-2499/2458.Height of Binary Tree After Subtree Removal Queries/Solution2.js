// ============================================================================
// 2458. 移除子树后的二叉树高度 - 方法二：一次 DFS + 排序
//
// 【算法思路】
// 一次 DFS 记录每个节点所在层 level，以及经过该节点能到达的最大叶子深度 maxDepth，将 (maxDepth, val) 按层分组存入 levels[level]。
// 对每一层按 maxDepth 降序排序。查询移除节点 q 时：若该层仅有 q 一个节点，则移除后树高退化为 level - 1；否则若 q 恰好是该层最大深度贡献者，取次大值 maxes[1][0]，反之仍取最大值 maxes[0][0]。
//
// 【图示推演】
// 示例：层 1 有节点 3(最深2) 和 4(最深2)，排序后 levels[1] = [(2,3), (2,4)]
// 查询移除 4: 4 不是首位(3)，仍取首位最大深度 2 -> 返回 2
// 若某层仅有单个节点 q，则移除后该层及以下全空，树高为 level - 1
//
// 【复杂度分析】
// - 时间复杂度：O(n log n + m)，DFS 耗时 O(n)，各层排序总耗时 O(n log n)，查询 O(m)。
// - 空间复杂度：O(n)，存储每层节点信息与节点层号映射。
// ============================================================================

function treeQueries(root, queries) {
    const ans = [];
    const levels = new Map();
    const valToLevel = new Map();

    const dfs = (node, level = 0) => {
        if (!node) return level - 1;

        // 计算经过当前节点能到达的最大叶子深度并按层记录
        const max = Math.max(dfs(node.left, level + 1), dfs(node.right, level + 1));

        if (!levels.has(level)) {
            levels.set(level, []);
        }
        levels.get(level)?.push([max, node.val]);
        valToLevel.set(node.val, level);

        return max;
    };

    dfs(root, 0);

    for (const [_, l] of levels) {
        // 每层按最大叶子深度降序排序，便于 O(1) 取最大与次大值
        l.sort(([a], [b]) => b - a);
    }

    for (const q of queries) {
        const level = valToLevel.get(q);
        const maxes = levels.get(level);

        if (maxes.length === 1) {
            ans.push(level - 1);
        } else {
            const [val0, max0, max1] = [maxes[0][1], maxes[0][0], maxes[1][0]];
            // 若被移除节点恰为同层最深贡献者则改取次大值，否则保持最大值
            const max = val0 === q ? max1 : max0;
            ans.push(max);
        }
    }

    return ans;
}
