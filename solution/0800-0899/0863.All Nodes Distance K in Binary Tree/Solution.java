// clang-format off
// ============================================================================
// 863. 二叉树中所有距离为 K 的结点 - 方法一：两次 DFS + 父指针映射
// 【算法思路】
// 二叉树只有指向左右孩子的指针，无法直接向上回溯祖先。先用第一次 DFS 遍历整棵树，用哈希表 g 记录每个节点的父节点。
// 随后从 target 节点出发做第二次 DFS，向「左孩子、右孩子、父节点」三个方向各进一步，同时传入来源节点 fa 防止走回头路。
// 当剩余距离 k 递减为 0 时，将当前节点值加入答案数组并停止继续深入。
//
// 【图示推演】
// root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
// 1) 建父表 g: g[5]=3, g[1]=3, g[6]=5, g[2]=5, g[7]=2, g[4]=2
// 2) 从 5(k=2) 三向扩展 (避开来路):
//    ├─ 向下 ─> 6(k=1) ─> 空
//    ├─ 向下 ─> 2(k=1) ─> 7(k=0) 收录 7, 4(k=0) 收录 4
//    └─ 向上 ─> 3(k=1) ─> 1(k=0) 收录 1  │ 结果: [7, 4, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次 DFS 遍历均只访问每个节点一次。
// 空间复杂度：O(n)，哈希表存储 n 个节点的父指针及递归调用栈。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    private Map<TreeNode, TreeNode> g = new HashMap<>();
    private List<Integer> ans = new ArrayList<>();

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        dfs(root, null);
        dfs2(target, null, k);
        return ans;
    }

    private void dfs(TreeNode root, TreeNode fa) {
        if (root == null) {
            return;
        }
        // 在哈希表 g 中登记每个节点的父节点引用
        g.put(root, fa);
        dfs(root.left, root);
        dfs(root.right, root);
    }

    private void dfs2(TreeNode root, TreeNode fa, int k) {
        if (root == null) {
            return;
        }
        // 步数消耗完毕时将当前节点值加入答案列表
        if (k == 0) {
            ans.add(root.val);
            return;
        }
        // 向三邻接方向（左、右、父）扩散并过滤掉来路节点 fa
        for (TreeNode nxt : new TreeNode[] {root.left, root.right, g.get(root)}) {
            if (nxt != fa) {
                dfs2(nxt, root, k - 1);
            }
        }
    }
}
