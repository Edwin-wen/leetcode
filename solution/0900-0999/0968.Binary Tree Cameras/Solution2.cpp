// clang-format off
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
    int minCameraCover(TreeNode* root) {
        if (!root) {
            return 0;
        }
        const int inf = 1 << 29;
        unordered_map<TreeNode*, array<int, 3>> sub;
        vector<pair<TreeNode*, int>> stk{{root, 0}};
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            // state==0 为首次访问：先重新压入自身状态 1，再按右、左顺序压入子节点以实现后序
            if (state == 0) {
                stk.emplace_back(node, 1);
                if (node->right) {
                    stk.emplace_back(node->right, 0);
                }
                if (node->left) {
                    stk.emplace_back(node->left, 0);
                }
                continue;
            }
            // 子节点状态已计算完毕，空子节点取默认边界三元组 {inf, 0, 0}
            array<int, 3> l = node->left ? sub[node->left] : array<int, 3>{inf, 0, 0};
            array<int, 3> r = node->right ? sub[node->right] : array<int, 3>{inf, 0, 0};
            // 计算当前节点状态 a（装摄像头）与 b（被子覆盖）及 c（待父覆盖）
            int a = 1 + min({l[0], l[1], l[2]}) + min({r[0], r[1], r[2]});
            int b = min({l[0] + r[0], l[0] + r[1], l[1] + r[0]});
            int c = l[1] + r[1];
            // 将当前节点的三元组状态写入哈希表，供父节点汇总使用
            sub[node] = {a, b, c};
        }
        auto ans = sub[root];
        return min(ans[0], ans[1]);
    }
};
