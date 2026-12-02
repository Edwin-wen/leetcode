// clang-format off
// ============================================================================
// 297. 二叉树的序列化与反序列化 - 方法一：层序遍历（BFS）
//
// 【算法思路】
// 为了唯一还原二叉树结构，序列化时不仅要输出非空节点的值，还必须将空子节点用占位符「#」记录下来。
// 序列化（serialize）：从根节点出发进行 BFS 层序遍历。每当节点出队时，若非空则记录其 val 并将左右孩子（无论是否为空）依次入队；若为空则记录占位符「#」。最后用分隔符拼接成字符串。
// 反序列化（deserialize）：按分隔符切分字符串数组 vals，先以 vals[0] 创建根节点入队并设指针 i = 1。每当父节点出队，依次读取 vals[i] 与 vals[i + 1] 还原其左、右非空子节点并入队。
//
// 【图示推演】
// 示例：root = [1, 2, 3, null, null, 4, 5]
//        1
//       ╱ ╲
//      2   3
//         ╱ ╲
//        4   5
// 序列化出队顺序：1 -> 2 -> 3 -> # -> # -> 4 -> 5 -> # -> # -> # -> #
// 序列串：「1,2,3,#,#,4,5,#,#,#,#」
// 反序列化：队头 1 挂接 2,3 -> 队头 2 遇 #,# 均为空 -> 队头 3 挂接 4,5 -> 依次完成重建
//
// 【复杂度分析】
// - 时间复杂度：序列化与反序列化均为 O(n)，每个节点及至多两个空孩子指针仅入队、出队各一次。
// - 空间复杂度：O(n)，队列与序列化字符串数组占用线性空间。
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
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if (root == null) {
            return null;
        }
        List<String> ans = new ArrayList<>();
        Deque<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            // BFS 记录节点值或空占位符「#」，并用逗号连接
            if (node != null) {
                ans.add(node.val + "");
                q.offer(node.left);
                q.offer(node.right);
            } else {
                ans.add("#");
            }
        }
        return String.join(",", ans);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data == null) {
            return null;
        }
        String[] vals = data.split(",");
        int i = 0;
        TreeNode root = new TreeNode(Integer.valueOf(vals[i++]));
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            // 依次取两个串分别恢复当前出队节点的左子节点与右子节点
            if (!"#".equals(vals[i])) {
                node.left = new TreeNode(Integer.valueOf(vals[i]));
                q.offer(node.left);
            }
            ++i;
            // 若右子节点串不为「#」，构建节点并加入队列
            if (!"#".equals(vals[i])) {
                node.right = new TreeNode(Integer.valueOf(vals[i]));
                q.offer(node.right);
            }
            ++i;
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.deserialize(codec.serialize(root));