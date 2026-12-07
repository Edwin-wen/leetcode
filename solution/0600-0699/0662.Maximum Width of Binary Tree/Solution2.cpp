// clang-format off
// ============================================================================
// 662. 二叉树最大宽度 - 方法二：DFS 深度优先遍历
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，返回树的 最大宽度 。
//
// 树的 最大宽度 是所有层中最大的 宽度 。
//
// 每一层的 宽度 被定义为该层最左和最右的非空节点（即，两个端点）之间的长度。将这个二叉树视作与满二叉树结构相同，两端点间会出现一些延伸到这一层的 null 节点，这些 null 节点也计入长度。
//
// 题目数据保证答案将会在 32 位 带符号整数范围内。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,3,2,5,3,null,9]
// 输出：4
// 解释：最大宽度出现在树的第 3 层，宽度为 4 (5,3,null,9) 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,3,2,5,null,null,9,6,null,7]
// 输出：7
// 解释：最大宽度出现在树的第 4 层，宽度为 7 (6,null,null,null,null,null,7) 。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [1,3,2,5]
// 输出：2
// 解释：最大宽度出现在树的第 2 层，宽度为 2 (3,2) 。
//
// 提示：
//
// - 树中节点的数目范围是 [1, 3000]
//
// - -100 <= Node.val <= 100
//
// 【算法思路】
// 利用数组 t 记录每一层 depth 首次访问到的节点编号（t[depth]）。在先序（先左后右）DFS 过程中，每一层最先被访问到的非空节点必然是该层最左侧的节点，因此 t[depth] 就是该层的最小编号。
// 当之后再次访问到同一层 depth 的节点（当前编号为 i）时，它与该层最左端节点的距离宽度即为 i - t[depth] + 1，用来更新全局最大宽度 ans。向下递归时左孩子编号为 i << 1，右孩子编号为 i << 1 | 1。
//
// 【图示推演】
// 示例：root = [1, 3, 2, 5, null, null, 9, 6, null, 7]
// 先序首次到各层：t[0]=1 (根1), t[1]=2 (左3), t[2]=4 (左5), t[3]=8 (左6)
// 回溯向右分支：第1层节点2(id=3) -> 宽 3-2+1=2；第2层节点9(id=7) -> 宽 7-4+1=4；第3层节点7(id=14) -> 宽 14-8+1=7
// 最终返回最大宽度 7
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅遍历一次。
// - 空间复杂度：O(h)，其中 h 为树高（最坏 O(n)），用于存储每层最左节点编号及递归栈。
//
// 【语言实现说明】
// DFS 参数 i 采用 unsigned long long 类型，利用无符号自然溢出特性正确计算同层编号差值。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:
    vector<int> t;
    int ans = 1;
    using ull = unsigned long long;

    int widthOfBinaryTree(TreeNode* root) {
        dfs(root, 0, 1);
        return ans;
    }

    void dfs(TreeNode* root, int depth, ull i) {
        if (!root) return;
        // 先序遍历首次抵达深度 depth 时，记录该层最左节点编号
        if (t.size() == depth) {
            t.push_back(i);
        } else {
            // 同层后续节点用当前编号减去该层最左编号加 1 更新宽度
            ans = max(ans, (int) (i - t[depth] + 1));
        }
        // 按左 2i、右 2i+1 的堆编号向下递归
        dfs(root->left, depth + 1, i << 1);
        dfs(root->right, depth + 1, i << 1 | 1);
    }
};