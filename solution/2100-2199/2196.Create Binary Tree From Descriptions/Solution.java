// clang-format off
// ============================================================================
// 2196. 根据描述创建二叉树 - 方法一：哈希表
// 【题目描述】
// 给你一个二维整数数组 descriptions ，其中 descriptions[i] = [parent_i, child_i, isLeft_i] 表示 parent_i 是 child_i 在 二叉树 中的 父节点，二叉树中各节点的值 互不相同 。此外：
//
// - 如果 isLeft_i == 1 ，那么 child_i 就是 parent_i 的左子节点。
//
// - 如果 isLeft_i == 0 ，那么 child_i 就是 parent_i 的右子节点。
//
// 请你根据 descriptions 的描述来构造二叉树并返回其 根节点 。
//
// 测试用例会保证可以构造出 有效 的二叉树。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：descriptions = [[20,15,1],[20,17,0],[50,20,1],[50,80,0],[80,19,1]]
// 输出：[50,20,80,15,17,19]
// 解释：根节点是值为 50 的节点，因为它没有父节点。
// 结果二叉树如上图所示。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：descriptions = [[1,2,1],[2,3,0],[3,4,1]]
// 输出：[1,2,null,null,3,4]
// 解释：根节点是值为 1 的节点，因为它没有父节点。
// 结果二叉树如上图所示。
//
// 提示：
//
// - 1 <= descriptions.length <= 10^4
//
// - descriptions[i].length == 3
//
// - 1 <= parent_i, child_i <= 10^5
//
// - 0 <= isLeft_i <= 1
//
// - descriptions 所描述的二叉树是一棵有效二叉树
//
// 【算法思路】
// 二叉树中各节点值互不相同。用哈希表 nodes 建立「节点值 -> TreeNode」的映射，用集合 children 记录所有作为子节点出现过的节点值。
// 遍历 descriptions，按需创建父节点和子节点，根据 isLeft 将子节点挂载到父节点的左或右指针上，并将子节点值加入 children。最后遍历 nodes，唯一不在 children 集合中的节点即为根节点。
// 【图示推演】
// 以 descriptions = [[20,15,1],[20,17,0],[50,20,1],[50,80,0]] 为例：
// 建边后：50(左:20, 右:80)，20(左:15, 右:17)
// nodes 键集：{20, 15, 17, 50, 80}
// children 集合：{15, 17, 20, 80}
// 差集 nodes - children = {50} -> 返回节点 50
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 descriptions 长度，建树与找根各遍历一次。
// 空间复杂度：O(n)，用于哈希表 nodes 和集合 children。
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
    public TreeNode createBinaryTree(int[][] descriptions) {
        Map<Integer, TreeNode> nodes = new HashMap<>();
        Set<Integer> children = new HashSet<>();
        for (var d : descriptions) {
            int parent = d[0], child = d[1], isLeft = d[2];
            // 若父节点或子节点不存在于哈希表中，则按需创建
            if (!nodes.containsKey(parent)) {
                nodes.put(parent, new TreeNode(parent));
            }
            if (!nodes.containsKey(child)) {
                nodes.put(child, new TreeNode(child));
            }
            // 依据 isLeft 挂载到父节点的左或右指针
            if (isLeft == 1) {
                nodes.get(parent).left = nodes.get(child);
            } else {
                nodes.get(parent).right = nodes.get(child);
            }
            children.add(child);
        }
        for (var e : nodes.entrySet()) {
            // 不在 children 集合中的节点即为根节点
            if (!children.contains(e.getKey())) {
                return e.getValue();
            }
        }
        return null;
    }
}