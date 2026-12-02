// ============================================================================
// 1612. 检查两棵二叉表达式树是否等价 - 方法一：递归计数
// 【算法思路】
// 表达式树仅包含加法运算符 '+' 与小写字母叶节点，由于加法满足交换律与结合律，两棵树等价当且仅当每个字母在两棵树中出现的次数完全相同。
// 使用长度为 26 的计数器 cnt，对 root1 执行 DFS 时遇到字母加 1，对 root2 执行 DFS 时遇到字母减 1；最终检查 cnt 中所有元素是否均为 0。
// 【图示推演】
// 以 root1 = a + (b + c), root2 = (b + c) + a 为例：
// 遍历 root1（+1）：cnt[a]=1, cnt[b]=1, cnt[c]=1
// 遍历 root2（-1）：cnt[b]=0, cnt[c]=0, cnt[a]=0
// 所有计数均归零 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，两棵树每个节点各遍历一次。
// 空间复杂度：O(n)，递归栈深度最坏为树的高度 O(n)，计数数组为 O(26) = O(1)。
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
    const cnt = new Array(26).fill(0);
    const dfs = (root, v) => {
        if (!root) {
            return;
        }
        if (root.val !== '+') {
            // 字母叶节点按权重 v 增减对应频次
            cnt[root.val.charCodeAt(0) - 'a'.charCodeAt(0)] += v;
        }
        dfs(root.left, v);
        dfs(root.right, v);
    };
    // root1 累加、root2 抵消
    dfs(root1, 1);
    dfs(root2, -1);
    for (const x of cnt) {
        // 存在未归零的字母计数则返回 false
        if (x) {
            return false;
        }
    }
    return true;
};
