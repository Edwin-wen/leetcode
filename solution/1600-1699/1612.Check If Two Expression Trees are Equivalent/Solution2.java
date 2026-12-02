// clang-format off
// ============================================================================
// 1612. 检查两棵二叉表达式树是否等价 - 方法二：递归（系数向量）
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
// clang-format on

/**
 * Definition for a binary tree node.
 * class Node {
 *     char val;
 *     Node left;
 *     Node right;
 *     Node() {this.val = ' ';}
 *     Node(char val) { this.val = val; }
 *     Node(char val, Node left, Node right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean checkEquivalence(Node root1, Node root2) {
        int[] cnt1 = dfs(root1);
        int[] cnt2 = dfs(root2);
        for (int i = 0; i < 26; ++i) {
            // 逐位比较两棵树的字母系数向量
            if (cnt1[i] != cnt2[i]) {
                return false;
            }
        }
        return true;
    }

    private int[] dfs(Node root) {
        int[] cnt = new int[26];
        if (root == null) {
            return cnt;
        }
        if (root.val == '+' || root.val == '-') {
            int[] l = dfs(root.left);
            int[] r = dfs(root.right);
            // 加号取 +1，减号取 -1 以翻转右子树系数
            int k = root.val == '+' ? 1 : -1;
            for (int i = 0; i < 26; ++i) {
                // 按运算符线性合并左右子树系数向量
                cnt[i] += l[i] + r[i] * k;
            }
        } else {
            cnt[root.val - 'a']++;
        }
        return cnt;
    }
}