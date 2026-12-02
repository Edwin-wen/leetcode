// ============================================================================
// 652. 寻找重复的子树 - 方法一：后序遍历序列化 + 哈希表计数
//
// 【算法思路】
// 两棵子树结构与节点值完全相同，当且仅当它们包含空节点占位符的序列化字符串完全相同。
// 对二叉树进行后序遍历：若当前节点为空则返回占位符「#」；否则将当前节点值与左右子树的序列化结果用分隔符「,」拼接，构成以当前节点为根的子树唯一标识串 v = 「val,left,right」。
// 使用哈希表 counter 统计每个序列化字符串出现的次数：当 counter[v] 恰好增加到 2 时，说明该结构的子树首次被判定为重复，将当前根节点加入答案列表 ans，后续再次出现（次数 >= 3）时不再重复添加。
//
// 【图示推演】
// 示例：root = [2, 1, 1]
// 左叶 1: v = 「1,#,#」 -> counter[「1,#,#」] = 1
// 右叶 1: v = 「1,#,#」 -> counter[「1,#,#」] = 2 -> 将该节点 1 加入 ans
// 根 2  : v = 「2,1,#,#,1,#,#」 -> counter[...] = 1
// 最终返回 [[1]]
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，其中 n 为树节点数，共有 n 个节点，每个节点的序列化字符串长度最坏可达 O(n)。
// - 空间复杂度：O(n^2)，哈希表存储所有子树的序列化字符串占用最坏 O(n^2) 空间。
// ============================================================================

/**
 * Definition for a binary tree node.
 * class TreeNode {
 *     val: number
 *     left: TreeNode | null
 *     right: TreeNode | null
 *     constructor(val?: number, left?: TreeNode | null, right?: TreeNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *     }
 * }
 */

function findDuplicateSubtrees(root: TreeNode | null): Array<TreeNode | null> {
    const map = new Map<string, number>();
    const res = [];
    const dfs = (root: TreeNode | null) => {
        // 空节点统一序列化为 '#'，确保形态与值双唯一
        if (root == null) {
            return '#';
        }
        const { val, left, right } = root;
        // 后序遍历得到左右子树序列并拼接为当前子树标识
        const s = `${val},${dfs(left)},${dfs(right)}`;
        map.set(s, (map.get(s) ?? 0) + 1);
        // 仅当计数恰好达到 2 时把当前节点推入结果数组
        if (map.get(s) === 2) {
            res.push(root);
        }
        return s;
    };
    dfs(root);
    return res;
}
