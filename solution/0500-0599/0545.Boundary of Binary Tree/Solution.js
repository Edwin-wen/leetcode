// ============================================================================
// 545. 二叉树的边界 - 方法一：三次 DFS 分段收集
//
// 【算法思路】
// 二叉树边界按「根节点 + 左边界（不含叶） + 从左到右叶节点 + 逆序右边界（不含叶）」四部分组成，若分三次遍历并用节点特征严格去重即可清晰处理边界细节。
// 先处理单节点树特判（root->left == root->right 即左右皆空，直接返回 [root->val]）；否则先将 root->val 加入 ans，再分别执行三次 DFS（参数 i = 0/1/2 区分角色）：
// - i == 0（左边界，从 root.left 开始）：仅收集非叶节点，有左走左，无左才走右；- i == 1（叶节点，从 root 开始）：从左至右收集所有叶子；- i == 2（右边界，从 root.right 开始）：仅收集非叶节点，有右走右，无右才走左，最后反转拼接。
//
// 【图示推演】
// 示例：root = [1, null, 2, 3, 4]（1 右子为 2，2 左右子为 3, 4）
// ans 初始化为 [1]
// dfs(left, null, 0) -> []；dfs(leaves, 1, 1) -> [3, 4]；dfs(right, 2, 2) -> [2]（3、4 为叶被排除）
// 拼接 ans + left + leaves + reverse(right) -> [1, 3, 4, 2]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，左边界和右边界各走一条链 O(h)，叶节点遍历整棵树 O(n)。
// - 空间复杂度：O(n)，存储边界结果及递归调用栈占用 O(n) 空间。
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
 * @return {number[]}
 */
var boundaryOfBinaryTree = function (root) {
    const ans = [root.val];
    if (root.left === root.right) {
        return ans;
    }

    const left = [];
    const leaves = [];
    const right = [];

    const dfs = function (nums, root, i) {
        if (!root) {
            return;
        }
        if (i === 0) {
            // 左边界仅收非叶节点（left !== right），有左走左、否则走右
            if (root.left !== root.right) {
                nums.push(root.val);
                if (root.left) {
                    dfs(nums, root.left, i);
                } else {
                    dfs(nums, root.right, i);
                }
            }
        } else if (i === 1) {
            // 叶节点收集分支：仅当左右子节点均为 null 时加入 leaves
            if (root.left === root.right) {
                nums.push(root.val);
            } else {
                dfs(nums, root.left, i);
                dfs(nums, root.right, i);
            }
        } else {
            // 右边界仅收非叶节点，优先向右延伸
            if (root.left !== root.right) {
                nums.push(root.val);
                if (root.right) {
                    dfs(nums, root.right, i);
                } else {
                    dfs(nums, root.left, i);
                }
            }
        }
    };

    dfs(left, root.left, 0);
    dfs(leaves, root, 1);
    dfs(right, root.right, 2);
    // 按「根 + 左边界 + 叶子 + 逆序右边界」合并返回
    return ans.concat(left).concat(leaves).concat(right.reverse());
};
