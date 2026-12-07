// ============================================================================
// 508. 出现次数最多的子树元素和 - 方法二：哈希表 + 显式栈后序遍历
//
// 【题目描述】
// 给你一个二叉树的根结点 root ，请返回出现次数最多的子树元素和。如果有多个元素出现的次数相同，返回所有出现次数最多的子树元素和（不限顺序）。
//
// 一个结点的 「子树元素和」 定义为以该结点为根的二叉树上所有结点的元素之和（包括结点本身）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: root = [5,2,-3]
// 输出: [2,-3,4]
//
// 示例 2：
//
// [图示见题面]
//
// 输入: root = [5,2,-5]
// 输出: [2]
//
// 提示:
//
// - 节点数在 [1, 10^4] 范围内
//
// - -10^5 <= Node.val <= 10^5
//
// 【算法思路】
// 为避免极端退化链树（节点数达 10^4）导致递归调用栈溢出，使用显式栈模拟后序遍历：每个栈帧记录 (node, state)，state=0 表示首次展开，先压回 (node, 1) 再压入右、左子节点。
// 当以 state=1 弹出时，左右子树和已计算并保存在映射 sub 中，由此算得当前子树和 s 并更新频次表 cnt 与 sub[node]，最后筛选出现次数等于最大频次 mx 的全部子树和。
//
// 【图示推演】
// 显式栈后序流转：
// 弹出 (node, 0) -> 入栈 (node, 1), (right, 0), (left, 0)
// 待左右子树均以 state=1 算完并写入 sub 后，弹出 (node, 1)：
// s = node.val + sub[left] + sub[right] -> 更新 cnt[s] 与 sub[node]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)。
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

function findFrequentTreeSum(root: TreeNode | null): number[] {
    const cnt = new Map<number, number>();
    const sub = new Map<TreeNode, number>();
    let mx = 0;
    const stk: [TreeNode | null, number][] = [[root, 0]];
    while (stk.length) {
        const [node, state] = stk.pop()!;
        if (!node) {
            continue;
        }
        // state === 0 时压回状态 1 与右、左孩子，模拟后序遍历栈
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
        // 从 sub 映射取出左右子树和并求和
        const l = node.left ? sub.get(node.left)! : 0;
        const r = node.right ? sub.get(node.right)! : 0;
        const s = node.val + l + r;
        // 更新子树和频次、全局最大频次以及当前节点的 sub 记录
        cnt.set(s, (cnt.get(s) ?? 0) + 1);
        mx = Math.max(mx, cnt.get(s)!);
        sub.set(node, s);
    }
    return Array.from(cnt.entries())
        .filter(([_, c]) => c === mx)
        .map(([s, _]) => s);
}
