// ============================================================================
// 968. 监控二叉树 - 方法二：显式栈上的树形 DP
//
// 【题目描述】
// 给定一个二叉树，我们在树的节点上安装摄像头。
//
// 节点上的每个摄影头都可以监视其父对象、自身及其直接子对象。
//
// 计算监控树的所有节点所需的最小摄像头数量。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：[0,0,null,0,0]
// 输出：1
// 解释：如图所示，一台摄像头足以监控所有节点。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：[0,0,null,0,null,0,null,null,0]
// 输出：2
// 解释：需要至少两个摄像头来监视树的所有节点。 上图显示了摄像头放置的有效位置之一。
//
// 提示：
//
// - 给定树的节点数的范围是 [1, 1000]。
//
// - 每个节点的值都是 0。
//
// 【算法思路】
// 树节点最多 1000 个，若二叉树退化为单链，递归后序遍历可能引发调用栈溢出，因此改用显式栈模拟后序遍历。
// 为每个栈帧附带状态标记（0 表示首次访问展开子树，1 表示子树已处理完毕进行状态汇总），按「根(1) -> 右(0) -> 左(0)」顺序压栈。
// 当以状态 1 弹出节点时，其左右子树的 (a, b, c) 三元组已存入哈希映射中，按树形 DP 转移式合并并记录结果即可。
//
// 【图示推演】
// 显式栈模拟后序遍历过程（示例 root -> left -> right）：
//   1. 弹出 (root, 0)：压入 (root, 1), (right, 0), (left, 0)
//   2. 处理 left（展开并汇总）-> sub[left] = (la, lb, lc)
//   3. 处理 right（展开并汇总）-> sub[right] = (ra, rb, rc)
//   4. 弹出 (root, 1)：读取 sub[left] 与 sub[right] 计算 (a, b, c) 存入 sub[root]
//   最终返回 min(sub[root][0], sub[root][1])。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，显式栈与哈希表各占用 O(n) 空间。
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

function minCameraCover(root: TreeNode | null): number {
    if (!root) {
        return 0;
    }
    const inf = 1 << 29;
    const sub = new Map<TreeNode, number[]>();
    const stk: [TreeNode, number][] = [[root, 0]];
    while (stk.length) {
        const [node, state] = stk.pop()!;
        // 首次访问节点时压回 state=1 帧并展开右、左孩子，确保子先于父结算
        if (state === 0) {
            stk.push([node, 1]);
            if (node.right) {
                stk.push([node.right, 0]);
            }
            if (node.left) {
                stk.push([node.left, 0]);
            }
            continue;
        }
        // 子节点先于当前节点完成结算，空节点取默认状态 [inf, 0, 0]
        const l = node.left ? sub.get(node.left)! : [inf, 0, 0];
        const r = node.right ? sub.get(node.right)! : [inf, 0, 0];
        // 根据左右子树状态转移计算当前节点的三种状态代价
        const a = 1 + Math.min(l[0], l[1], l[2]) + Math.min(r[0], r[1], r[2]);
        const b = Math.min(l[0] + r[0], l[0] + r[1], l[1] + r[0]);
        const c = l[1] + r[1];
        // 将当前节点的 [a, b, c] 结果缓存到 Map 中
        sub.set(node, [a, b, c]);
    }
    const ans = sub.get(root)!;
    return Math.min(ans[0], ans[1]);
}
