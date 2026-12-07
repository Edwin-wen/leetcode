// clang-format off
// ============================================================================
// 968. 监控二叉树 - 方法一：动态规划（树形 DP）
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
// 每个节点上的摄像头可监控自身、父节点和直接子节点，求覆盖整棵树所需的最少摄像头数。
// 自底向上递归返回当前子树在三种状态下的最少摄像头数：(a) 当前节点安装摄像头；(b) 当前节点无摄像头但被子节点监控；(c) 当前节点无摄像头且未被子节点监控（留待父节点覆盖）。
// 根节点没有父节点，因此最终不能处于状态 c，答案取根节点的 min(a, b)。
//
// 【图示推演】
// 以示例 1 [0,0,null,0,0] 为例（记叶节点为 L，其父为 P，根为 R）：
//   叶节点 L：左右空子树返回 (inf,0,0) -> a=1, b=inf, c=0 => (1, inf, 0)
//   节点 P（两叶为子）：
//     a = 1 + min(L) + min(R) = 1 + 0 + 0 = 1
//     b = min(1+inf, inf+1, 1+1) = 2
//     c = inf + inf = inf => (1, 2, inf)
//   根节点 R（左子 P=(1,2,inf), 右空=(inf,0,0)）：
//     a = 1 + 1 + 0 = 2, b = 1 + 0 = 1, c = 2 + 0 = 2
//   最终取 min(a, b) = min(2, 1) = 1。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数（递归栈深最坏 O(n)）。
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
struct Status {
    int a, b, c;
};

class Solution {
public:
    int minCameraCover(TreeNode* root) {
        // 根节点不能处于未被覆盖的状态 c，取前两种状态的较小值
        auto [a, b, _] = dfs(root);
        return min(a, b);
    }

    Status dfs(TreeNode* root) {
        // 空节点无需覆盖，但无法安装摄像头，故 a 设为极大值防溢出
        if (!root) {
            return {1 << 29, 0, 0};
        }
        auto [la, lb, lc] = dfs(root->left);
        auto [ra, rb, rc] = dfs(root->right);
        // 当前节点装摄像头，左右子节点可取任意状态并加上自身这 1 个
        int a = 1 + min({la, lb, lc}) + min({ra, rb, rc});
        // 当前节点不装但被子节点覆盖，至少一个子节点装摄像头且另一子节点已被覆盖
        int b = min({la + ra, la + rb, lb + ra});
        // 当前节点未被覆盖（交由父节点监控），要求左右子节点均已被覆盖
        int c = lb + rb;
        return {a, b, c};
    };
};