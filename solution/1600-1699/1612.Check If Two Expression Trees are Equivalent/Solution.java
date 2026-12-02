// clang-format off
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
    private int[] cnt = new int[26];

    public boolean checkEquivalence(Node root1, Node root2) {
        // 对两棵树分别以 +1 和 -1 的权重统计字母频次
        dfs(root1, 1);
        dfs(root2, -1);
        for (int x : cnt) {
            // 任意字母频次未抵消为 0 则不等价
            if (x != 0) {
                return false;
            }
        }
        return true;
    }

    private void dfs(Node root, int v) {
        if (root == null) {
            return;
        }
        if (root.val != '+') {
            // 忽略 '+' 节点，仅在字母叶节点更新计数
            cnt[root.val - 'a'] += v;
        }
        dfs(root.left, v);
        dfs(root.right, v);
    }
}