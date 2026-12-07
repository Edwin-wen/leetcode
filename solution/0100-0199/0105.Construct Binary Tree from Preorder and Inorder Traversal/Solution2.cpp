// clang-format off
// ============================================================================
// 105. 从前序与中序遍历序列构造二叉树 - 方法二：允许节点值重复（枚举合法根位置）
//
// 【题目描述】
// 给定两个整数数组 preorder 和 inorder ，其中 preorder 是二叉树的先序遍历， inorder 是同一棵树的中序遍历，请构造二叉树并返回其根节点。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
// 输出: [3,9,20,null,null,15,7]
//
// 示例 2:
//
// 输入: preorder = [-1], inorder = [-1]
// 输出: [-1]
//
// 提示:
//
// - 1 <= preorder.length <= 3000
//
// - inorder.length == preorder.length
//
// - -3000 <= preorder[i], inorder[i] <= 3000
//
// - preorder 和 inorder 均 无重复 元素
//
// - inorder 均出现在 preorder
//
// - preorder 保证 为二叉树的前序遍历序列
//
// - inorder 保证 为二叉树的中序遍历序列
//
// 【算法思路】
// 当树中允许出现重复节点值时，单个值在中序序列中可能对应多个下标，无法仅凭值唯一确定切分点：
// 1. 使用哈希表 d 将每个值映射到其在中序遍历中出现的所有下标列表；
// 2. 在递归 dfs(i, j, n) 中，取出当前根节点值 v = preOrder[i]，遍历 d[v] 中的所有下标 k；
// 3. 仅当 k 落在当前中序区间 [j, j + n) 内时，才是一个合法的切分位置，据此分别递归收集所有可能的左、右子树列表；
// 4. 对左子树列表与右子树列表做笛卡尔积组合，构建出所有满足条件的不同二叉树。
//
// 【图示推演】
// 若 preOrder = [1, 1, 2], inOrder = [1, 1, 2]：
// 根值 v = 1 在 inOrder 中对应下标集合 d[1] = [0, 1]：
//   - 取 k = 0（左长 0，右长 2）：左为空，右子区间 [1, 2] 构造得 1 -> right(2)
//   - 取 k = 1（左长 1，右长 1）：左子区间 [1] 构造得 1，右子区间 [2] 构造得 2
// 枚举区间内全部合法 k 并笛卡尔组合，得到所有可行二叉树。
//
// 【复杂度分析】
// 时间与空间复杂度均取决于合法二叉树的总数（卡特兰数级别，最坏指数级），递归栈深度为 O(n)。
// ============================================================================
// clang-format on

/**
 * struct TreeNode {
 *	int val;
 *	struct TreeNode *left;
 *	struct TreeNode *right;
 *	TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 * };
 */
class Solution {
public:
    vector<TreeNode*> getBinaryTrees(vector<int>& preOrder, vector<int>& inOrder) {
        int n = inOrder.size();
        unordered_map<int, vector<int>> d;
        // 因节点值可重复，需记录每个值在中序中出现的所有下标
        for (int i = 0; i < n; ++i) {
            d[inOrder[i]].push_back(i);
        }
        function<vector<TreeNode*>(int, int, int)> dfs = [&](int i, int j, int n) -> vector<TreeNode*> {
            vector<TreeNode*> ans;
            // 空区间对应唯一一种空子树方案，放入 nullptr 便于上层笛卡尔组合
            if (n <= 0) {
                ans.push_back(nullptr);
                return ans;
            }
            int v = preOrder[i];
            for (int k : d[v]) {
                // 仅枚举落在当前中序区间 [j, j + n) 内的合法根位置 k
                if (k >= j && k < j + n) {
                    auto lefts = dfs(i + 1, j, k - j);
                    auto rights = dfs(i + 1 + k - j, k + 1, n - 1 - (k - j));
                    // 对满足切分的左右子树集合做笛卡尔积，生成全部可行树
                    for (TreeNode* l : lefts) {
                        for (TreeNode* r : rights) {
                            TreeNode* node = new TreeNode(v);
                            node->left = l;
                            node->right = r;
                            ans.push_back(node);
                        }
                    }
                }
            }
            return ans;
        };
        return dfs(0, 0, n);
    }
};