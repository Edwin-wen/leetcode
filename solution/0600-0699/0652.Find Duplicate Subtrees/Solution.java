// clang-format off
// ============================================================================
// 652. 寻找重复的子树 - 方法一：后序遍历序列化 + 哈希表计数
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，返回所有 重复的子树 。
//
// 对于同一类的重复子树，你只需要返回其中任意 一棵 的根结点即可。
//
// 如果两棵树具有 相同的结构 和 相同的结点值 ，则认为二者是 重复 的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,null,2,4,null,null,4]
// 输出：[[2,4],[4]]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [2,1,1]
// 输出：[[1]]
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [2,2,2,3,null,3,null]
// 输出：[[2,3],[3]]
//
// 提示：
//
// - 树中的结点数在 [1, 5000] 范围内。
//
// - -200 <= Node.val <= 200
//
// 【算法思路】
// 两棵子树结构与节点值完全相同，当且仅当它们包含空节点占位符的序列化字符串完全相同。
// 对二叉树进行后序遍历：若当前节点为空则返回占位符「#」；否则将当前节点值与左右子树的序列化结果用分隔符「,」拼接，构成以当前节点为根的子树唯一标识串 v = 「val,left,right」。
// 使用哈希表 counter 统计每个序列化字符串出现的次数：当 counter[v] 恰好增加到 2 时，说明该结构的子树首次被判定为重复，将当前根节点加入答案列表 ans，后续再次出现（次数 >= 3）时不再重复添加。
//
// 【图示推演】
// 示例：root = [2, 1, 1]
// 左叶 1: v = 「1,#,#」 -> counter[「1,#,#」] = 1
// 右叶 1: v = 「1,#,#」 -> counter[「1,#,#」] = 2 -> 将该节点 1 加入 ans
// 根 2  : v = 「2,1,#,#,1,#,#」 -> counter[...] = 1
// 最终返回 [[1]]
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，其中 n 为树节点数，共有 n 个节点，每个节点的序列化字符串长度最坏可达 O(n)。
// - 空间复杂度：O(n^2)，哈希表存储所有子树的序列化字符串占用最坏 O(n^2) 空间。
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
    private Map<String, Integer> counter;
    private List<TreeNode> ans;

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        counter = new HashMap<>();
        ans = new ArrayList<>();
        dfs(root);
        return ans;
    }

    private String dfs(TreeNode root) {
        // 空节点返回「#」以区分左右分支形态
        if (root == null) {
            return "#";
        }
        // 递归构造以逗号分隔的子树序列化字符串
        String v = root.val + "," + dfs(root.left) + "," + dfs(root.right);
        counter.put(v, counter.getOrDefault(v, 0) + 1);
        // 仅在计数首次达到 2 时把当前子树根加入答案列表
        if (counter.get(v) == 2) {
            ans.add(root);
        }
        return v;
    }
}