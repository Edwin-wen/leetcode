// clang-format off
// ============================================================================
// 536. 从字符串生成二叉树 - 方法一：括号计数切分 + 递归建树
//
// 【题目描述】
// 你需要用一个包括括号和整数的字符串构建一棵二叉树。
//
// 输入的字符串代表一棵二叉树。它包括整数和随后的 0 、1 或 2 对括号。整数代表根的值，一对括号内表示同样结构的子树。
//
// 若存在子结点，则从左子结点开始构建。
//
// 示例 1:
//
// [图示见题面]
//
// 输入： s = "4(2(3)(1))(6(5))"
// 输出： [4,2,6,3,1,5]
//
// 示例 2:
//
// 输入： s = "4(2(3)(1))(6(5)(7))"
// 输出： [4,2,6,3,1,5,7]
//
// 示例 3:
//
// 输入： s = "-4(2(3)(1))(6(5)(7))"
// 输出： [-4,2,6,3,1,5,7]
//
// 提示：
//
// - 0 <= s.length <= 3 * 10^4
//
// - 输入字符串中只包含 '(', ')', '-' 和 '0' ~ '9'
//
// - 树中所有数字的值 最多 不超过 2^30。
//
// 【算法思路】
// 字符串遵循 「根节点值 + (左子树) + (右子树)」 的嵌套结构，且左右子树括号均可选。
// 递归函数 dfs(s) 处理当前子串：若 s 为空则返回空节点；若找不到 「(」，说明整段都是整数且无子树，直接构造叶子节点返回。
// 否则先解析首个 「(」 之前的整数作为 root->val，再从位置 p 起维护括号平衡度 cnt（遇 「(」 加 1，遇 「)」 减 1）：首次归零对应左子树边界并更新 start = i + 1，第二次归零对应右子树边界，分别剥离外层括号后递归建树。
//
// 【图示推演】
// 示例：s = 「4(2(3)(1))(6(5))」
// p=1: 根值 4，从下标 1 扫描括号平衡：
//   下标 1..9 「(2(3)(1))」 cnt 首次归零 -> root.left  = dfs(「2(3)(1)」), start = 10
//   下标 10..15 「(6(5))」  cnt 再次归零 -> root.right = dfs(「6(5)」)
// 左子树递归得 2(左3, 右1)，右子树递归得 6(左5, 右null) -> 建成目标二叉树
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，每层递归通过括号计数线性扫描并切片子串，在链状退化树下总时间为 O(n^2)，其中 n 为字符串长度。
// - 空间复杂度：O(n^2)，递归栈深度为树高 O(n)，每层切片拷贝子串，最坏占 O(n^2)（若传下标区间则可降至 O(n)）。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode str2tree(String s) {
        return dfs(s);
    }

    private TreeNode dfs(String s) {
        if ("".equals(s)) {
            return null;
        }
        // 查找首个左括号，若不存在则说明无子树，直接构建叶子节点
        int p = s.indexOf("(");
        if (p == -1) {
            return new TreeNode(Integer.parseInt(s));
        }
        TreeNode root = new TreeNode(Integer.parseInt(s.substring(0, p)));
        int start = p;
        int cnt = 0;
        // 通过括号深度 cnt 定位与当前左括号配对的右括号下标
        for (int i = p; i < s.length(); ++i) {
            if (s.charAt(i) == '(') {
                ++cnt;
            } else if (s.charAt(i) == ')') {
                --cnt;
            }
            if (cnt == 0) {
                // 首次配平切出左子树子串递归，随后移动 start；再次配平则构建右子树
                if (start == p) {
                    root.left = dfs(s.substring(start + 1, i));
                    start = i + 1;
                } else {
                    root.right = dfs(s.substring(start + 1, i));
                }
            }
        }
        return root;
    }
}