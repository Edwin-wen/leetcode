// clang-format off
// ============================================================================
// 449. 序列化和反序列化二叉搜索树 - 方法一：先序遍历 + 值域边界重建
//
// 【题目描述】
// 序列化是将数据结构或对象转换为一系列位的过程，以便它可以存储在文件或内存缓冲区中，或通过网络连接链路传输，以便稍后在同一个或另一个计算机环境中重建。
//
// 设计一个算法来序列化和反序列化 二叉搜索树 。 对序列化/反序列化算法的工作方式没有限制。 您只需确保二叉搜索树可以序列化为字符串，并且可以将该字符串反序列化为最初的二叉搜索树。
//
// 编码的字符串应尽可能紧凑。
//
// 示例 1：
//
// 输入：root = [2,1,3]
// 输出：[2,1,3]
//
// 示例 2：
//
// 输入：root = []
// 输出：[]
//
// 提示：
//
// - 树中节点数范围是 [0, 10^4]
//
// - 0 <= Node.val <= 10^4
//
// - 题目数据 保证 输入的树是一棵二叉搜索树。
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历天然有序，因此仅需保存先序遍历序列即可唯一确定整棵树，无需像普通二叉树那样存储空节点标记。
// 序列化时按「根 -> 左 -> 右」先序遍历树，将节点值用空格拼接为紧凑字符串。
// 反序列化时按先序顺序维护游标 i 与当前允许的值域区间 [mi, mx]：若下一个数值落在区间内则创建根节点，并分别用 (mi, x) 与 (x, mx) 递归构造左右子树；越界则说明该子树为空，直接返回空指针且游标不前进。
//
// 【图示推演】
// 以 BST: 2(左1, 右3) 为例：
// 1) 序列化先序遍历: 「2 1 3」
// 2) 反序列化 dfs(-inf, +inf): 读 2 在区间内 -> 建根(2)
//    ├─ 左子树 dfs(-inf, 2): 读 1 在区间内 -> 建根(1)，其左右均越界返回 null
//    └─ 右子树 dfs(2, +inf): 读 3 在区间内 -> 建根(3)，遍历结束返回
//
// 【复杂度分析】
// 时间复杂度：O(n)，序列化和反序列化各访问每个节点一次。
// 空间复杂度：O(n)，用于存储序列化列表及递归调用栈（最坏 O(n)）。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode(int x) : val(x), left(NULL), right(NULL) {}
 * };
 */
class Codec {
public:
    // Encodes a tree to a single string.
    string serialize(TreeNode* root) {
        if (!root) {
            return "";
        }
        string data = "";
        function<void(TreeNode*)> dfs = [&](TreeNode* root) {
            if (!root) {
                return;
            }
            // 按根-左-右先序记录节点值，无需写入空节点占位符
            data += to_string(root->val) + " ";
            dfs(root->left);
            dfs(root->right);
        };
        dfs(root);
        data.pop_back();
        return data;
    }

    // Decodes your encoded data to tree.
    TreeNode* deserialize(string data) {
        if (data.empty()) {
            return nullptr;
        }
        vector<int> nums = split(data, ' ');
        int i = 0;
        function<TreeNode*(int, int)> dfs = [&](int mi, int mx) -> TreeNode* {
            // 当前元素超出允许值域 [mi, mx]，说明属于其他子树，当前分支为空
            if (i == nums.size() || nums[i] < mi || nums[i] > mx) {
                return nullptr;
            }
            int x = nums[i++];
            TreeNode* root = new TreeNode(x);
            // 左子树值域上限收缩为 x，右子树值域下限收缩为 x
            root->left = dfs(mi, x);
            root->right = dfs(x, mx);
            return root;
        };
        return dfs(INT_MIN, INT_MAX);
    }

    vector<int> split(const string& s, char delim) {
        vector<int> tokens;
        stringstream ss(s);
        string token;
        while (getline(ss, token, delim)) {
            tokens.push_back(stoi(token));
        }
        return tokens;
    }
};

// Your Codec object will be instantiated and called as such:
// Codec* ser = new Codec();
// Codec* deser = new Codec();
// string tree = ser->serialize(root);
// TreeNode* ans = deser->deserialize(tree);
// return ans;