// ============================================================================
// 2458. 移除子树后的二叉树高度 - 方法二：一次 DFS + 排序
//
// 【题目描述】
// 给你一棵 二叉树 的根节点 root ，树中有 n 个节点。每个节点都可以被分配一个从 1 到 n 且互不相同的值。另给你一个长度为 m 的数组 queries 。
//
// 你必须在树上执行 m 个 独立 的查询，其中第 i 个查询你需要执行以下操作：
//
// - 从树中 移除 以 queries[i] 的值作为根节点的子树。题目所用测试用例保证 queries[i] 不 等于根节点的值。
//
// 返回一个长度为 m 的数组 answer ，其中 answer[i] 是执行第 i 个查询后树的高度。
//
// 注意：
//
// - 查询之间是独立的，所以在每个查询执行后，树会回到其 初始 状态。
//
// - 树的高度是从根到树中某个节点的 最长简单路径中的边数 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,3,4,2,null,6,5,null,null,null,null,null,7], queries = [4]
// 输出：[2]
// 解释：上图展示了从树中移除以 4 为根节点的子树。
// 树的高度是 2（路径为 1 -> 3 -> 2）。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [5,8,9,2,1,3,7,4,6], queries = [3,2,4,8]
// 输出：[3,2,3,2]
// 解释：执行下述查询：
// - 移除以 3 为根节点的子树。树的高度变为 3（路径为 5 -> 8 -> 2 -> 4）。
// - 移除以 2 为根节点的子树。树的高度变为 2（路径为 5 -> 8 -> 1）。
// - 移除以 4 为根节点的子树。树的高度变为 3（路径为 5 -> 8 -> 2 -> 6）。
// - 移除以 8 为根节点的子树。树的高度变为 2（路径为 5 -> 9 -> 3）。
//
// 提示：
//
// - 树中节点的数目是 n
//
// - 2 <= n <= 10^5
//
// - 1 <= Node.val <= n
//
// - 树中的所有值 互不相同
//
// - m == queries.length
//
// - 1 <= m <= min(n, 10^4)
//
// - 1 <= queries[i] <= n
//
// - queries[i] != root.val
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

function treeQueries(root: TreeNode | null, queries: number[]): number[] {
    const ans: number[] = [];
    const levels: Map<number, [number, number][]> = new Map();
    const valToLevel = new Map<number, number>();

    const dfs = (node: TreeNode | null, level = 0): number => {
        if (!node) return level - 1;

        // 递归求当前子树能到达的最大深度并归入对应层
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
        // 对每层节点按最大深度降序排列
        l.sort(([a], [b]) => b - a);
    }

    for (const q of queries) {
        const level = valToLevel.get(q)!;
        const maxes = levels.get(level)!;

        if (maxes.length === 1) {
            ans.push(level - 1);
        } else {
            const [val0, max0, max1] = [maxes[0][1], maxes[0][0], maxes[1][0]];
            // 若查询节点贡献了该层最大深度则选用次大值，否则仍用最大值
            const max = val0 === q ? max1 : max0;
            ans.push(max);
        }
    }

    return ans;
}
