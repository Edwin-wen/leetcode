// ============================================================================
// 501. 二叉搜索树中的众数 - 方法一：递归中序遍历
//
// 【题目描述】
// 给你一个含重复值的二叉搜索树（BST）的根节点 root ，找出并返回 BST 中的所有 众数（即，出现频率最高的元素）。
//
// 如果树中有不止一个众数，可以按 任意顺序 返回。
//
// 假定 BST 满足如下定义：
//
// - 结点左子树中所含节点的值 小于等于 当前节点的值
//
// - 结点右子树中所含节点的值 大于等于 当前节点的值
//
// - 左子树和右子树都是二叉搜索树
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,2,2]
// 输出：[2]
//
// 示例 2：
//
// 输入：root = [0]
// 输出：[0]
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^4] 内
//
// - -10^5 <= Node.val <= 10^5
//
// 进阶：你可以不使用额外的空间吗？（假设由递归产生的隐式调用栈的开销不被计算在内）
//
// 【算法思路】
// 利用 BST 中序遍历结果为非降序序列的性质，所有相等的节点值在中序访问时必定连续出现。
// 递归中序过程中维护前驱值 prev、当前值连续出现次数 cnt 与历史最大频次 mx：若 cnt > mx 则清空并重建答案列表；若 cnt == mx 则将当前值追加进答案。
//
// 【图示推演】
// 以 BST [1, null, 2, 2] 为例，中序访问序列：1 -> 2 -> 2
// 访问 1：cnt=1 > mx(0) -> mx=1, ans=[1], prev=1
// 访问 2：2!=1 -> cnt=1 == mx(1) -> ans=[1,2], prev=2
// 访问 2：2==2 -> cnt=2 > mx(1) -> mx=2, ans=[2] -> 最终返回 [2]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（递归调用栈深度，最坏退化为链时 O(n)）。
// ============================================================================

public class Solution {
    private int mx;
    private int cnt;
    private TreeNode prev;
    private List<int> res;

    public int[] FindMode(TreeNode root) {
        res = new List<int>();
        Dfs(root);
        int[] ans = new int[res.Count];
        for (int i = 0; i < res.Count; ++i) {
            ans[i] = res[i];
        }
        return ans;
    }

    private void Dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        Dfs(root.left);
        // 利用 BST 中序非降序统计当前连续相同值的出现次数
        cnt = prev != null && prev.val == root.val ? cnt + 1 : 1;
        // 刷新更高出现次数时重建结果集
        if (cnt > mx) {
            res = new List<int>(new int[] { root.val });
            mx = cnt;
        // 次数持平历史最高时追加当前节点值
        } else if (cnt == mx) {
            res.Add(root.val);
        }
        prev = root;
        Dfs(root.right);
    }
}
