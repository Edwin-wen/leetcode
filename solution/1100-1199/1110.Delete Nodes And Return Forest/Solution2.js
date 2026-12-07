// ============================================================================
// 1110. 删点成林 - 方法二：BFS
// 【题目描述】
// 给出二叉树的根节点 root，树上每个节点都有一个不同的值。
//
// 如果节点值在 to_delete 中出现，我们就把该节点从树上删去，最后得到一个森林（一些不相交的树构成的集合）。
//
// 返回森林中的每棵树。你可以按任意顺序组织答案。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,6,7], to_delete = [3,5]
// 输出：[[1,2,null,4],[6],[7]]
//
// 示例 2：
//
// 输入：root = [1,2,4,null,3], to_delete = [3]
// 输出：[[1,2,4]]
//
// 提示：
//
// - 树中的节点数最大为 1000。
//
// - 每个节点都有一个介于 1 到 1000 之间的值，且各不相同。
//
// - to_delete.length <= 1000
//
// - to_delete 包含一些从 1 到 1000、各不相同的值。
//
// 【算法思路】
// 将待删节点值存入哈希集合 del，使用层序遍历（BFS）自顶向下逐层处理每个节点。
// 访问节点 node 时，先将其左右孩子入队，再检查孩子是否在 del 中，若待删则直接切断 node.left 或 node.right 指针。
// 随后若 node 自身在 del 中，则将其尚未被切断（即非空且不被删）的左右孩子作为新树根加入结果；遍历结束后若原根节点未被删，也加入结果。
// 【图示推演】
// 层序遍历队列变化（root=[1,2,3,4,5,6,7], del={3,5}）：
// 层 0: [1]       -> 孩子 2,3 入队；3 在 del 中故 1.right=null；1 不删
// 层 1: [2, 3]    -> 2 切断右孩子 5；3 待删，收集未切断的孩子 6, 7
// 层 2: [4,5,6,7] -> 均无孩子；结束，原根 1 不在 del 中加入结果 -> [6, 7, 1]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数。
// 空间复杂度：O(n)，用于 BFS 队列与哈希集合。
// ============================================================================

/**
 * Definition for a binary tree node.
 * function TreeNode(val, left, right) {
 *     this.val = (val===undefined ? 0 : val)
 *     this.left = (left===undefined ? null : left)
 *     this.right = (right===undefined ? null : right)
 * }
 */
/**
 * @param {TreeNode} root
 * @param {number[]} to_delete
 * @return {TreeNode[]}
 */
var delNodes = function (root, to_delete) {
    if (!root) return [];

    // 将待删节点存入 Set 以便 O(1) 查找
    const del = new Set(to_delete);
    const res = [];
    let q = [root];

    while (q.length) {
        const qNext = [];

        for (const node of q) {
            if (node.left) {
                qNext.push(node.left);

                if (del.has(node.left.val)) {
                    // 左孩子待删时，提前切断父子连接
                    node.left = null;
                }
            }

            if (node.right) {
                qNext.push(node.right);

                if (del.has(node.right.val)) {
                    // 右孩子待删时，提前切断父子连接
                    node.right = null;
                }
            }

            // 当前节点待删，将其存活的孩子作为新根加入结果
            if (del.has(node.val)) {
                if (node.left) res.push(node.left);
                if (node.right) res.push(node.right);
            }
        }

        q = qNext;
    }

    // 若原根节点未被删，最后加入结果
    if (!del.has(root.val)) res.push(root);

    return res;
};
