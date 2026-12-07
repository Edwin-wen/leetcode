// ============================================================================
// 1612. 检查两棵二叉表达式树是否等价 - 方法二：递归（系数向量）
// 【题目描述】
// 二叉表达式树是一种表达算术表达式的二叉树。二叉表达式树中的每一个节点都有零个或两个子节点。 叶节点（有 0 个子节点的节点）表示操作数，非叶节点（有 2 个子节点的节点）表示运算符。在本题中，我们只考虑 '+' 运算符（即加法）。
//
// 给定两棵二叉表达式树的根节点 root1 和 root2 。如果两棵二叉表达式树等价，返回 true ，否则返回 false 。
//
// 当两棵二叉搜索树中的变量取任意值，分别求得的值都相等时，我们称这两棵二叉表达式树是等价的。
//
// 示例 1:
//
// 输入： root1 = [x], root2 = [x]
// 输出： true
//
// 示例 2:
//
// [图示见题面]
//
// 输入：root1 = [+,a,+,null,null,b,c], root2 = [+,+,a,b,c]
// 输出：true
// 解释：a + (b + c) == (b + c) + a
//
// 示例 3:
//
// [图示见题面]
//
// 输入： root1 = [+,a,+,null,null,b,c], root2 = [+,+,a,b,d]
// 输出： false
// 解释： a + (b + c) != (b + d) + a
//
// 提示：
//
// - 两棵树中的节点个数相等，且节点个数为范围 [1, 4999] 内的奇数。
//
// - Node.val 是 '+' 或小写英文字母。
//
// - 给定的树保证是有效的二叉表达式树。
//
// 进阶：当你的答案需同时支持 '-' 运算符（减法）时，你该如何修改你的答案
//
// 【算法思路】
// 为了同时支持进阶中的减法运算符 '-'，不能只统计无符号出现次数，而应递归计算每棵子树对应的 26 维字母系数向量。
// 叶节点返回对应字母系数为 1 的向量；遇到 '+' 时将左右子树系数向量相加，遇到 '-' 时将右子树系数向量取反后再相加，最后比较两棵树的根向量是否相等。
// 【图示推演】
// 以 root1 = a - (b - c) 为例：
// 子树 (b - c) -> 向量 {b: 1, c: -1}
// 根节点 a - (b - c) -> {a: 1} - {b: 1, c: -1} = {a: 1, b: -1, c: 1}
// 若 root2 得到的系数向量同为 {a: 1, b: -1, c: 1}，则两棵树等价
// 【复杂度分析】
// 时间复杂度：O(n * Σ)，其中 Σ = 26，每个节点合并长度为 26 的向量。
// 空间复杂度：O(n * Σ)，递归栈及每层创建的 26 维系数向量。
// ============================================================================

/**
 * Definition for a binary tree node.
 * function Node(val, left, right) {
 *     this.val = (val===undefined ? " " : val)
 *     this.left = (left===undefined ? null : left)
 *     this.right = (right===undefined ? null : right)
 * }
 */
/**
 * @param {Node} root1
 * @param {Node} root2
 * @return {boolean}
 */
var checkEquivalence = function (root1, root2) {
    const dfs = root => {
        const cnt = new Array(26).fill(0);
        if (!root) {
            return cnt;
        }
        if (root.val === '+' || root.val === '-') {
            const l = dfs(root.left);
            const r = dfs(root.right);
            // 由 '+' / '-' 确定右子树系数乘数 k
            const k = root.val === '+' ? 1 : -1;
            for (let i = 0; i < 26; ++i) {
                // 逐字母合并左右子树系数向量
                cnt[i] = l[i] + k * r[i];
            }
        } else {
            cnt[root.val.charCodeAt(0) - 'a'.charCodeAt(0)]++;
        }
        return cnt;
    };
    const cnt1 = dfs(root1);
    const cnt2 = dfs(root2);
    for (let i = 0; i < 26; ++i) {
        // 对比两棵树最终系数向量是否完全一致
        if (cnt1[i] !== cnt2[i]) {
            return false;
        }
    }
    return true;
};
