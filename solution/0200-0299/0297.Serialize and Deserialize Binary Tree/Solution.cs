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

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     public int val;
 *     public TreeNode left;
 *     public TreeNode right;
 *     public TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public string serialize(TreeNode root) {
        if (root == null) {
            return null;
        }
        List<string> ans = new List<string>();
        Queue<TreeNode> q = new Queue<TreeNode>();
        q.Enqueue(root);
        while (q.Count > 0) {
            TreeNode node = q.Dequeue();
            // 层序遍历：非空节点记录值并将其左右子指针入队，空节点记为「#」
            if (node != null) {
                ans.Add(node.val.ToString());
                q.Enqueue(node.left);
                q.Enqueue(node.right);
            } else {
                ans.Add("#");
            }
        }
        return string.Join(",", ans);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(string data) {
        if (data == null) {
            return null;
        }
        string[] vals = data.Split(',');
        int i = 0;
        TreeNode root = new TreeNode(int.Parse(vals[i++]));
        Queue<TreeNode> q = new Queue<TreeNode>();
        q.Enqueue(root);
        while (q.Count > 0) {
            TreeNode node = q.Dequeue();
            // 出队父节点，按顺序读取下一个 token 还原左孩子
            if (vals[i] != "#") {
                node.left = new TreeNode(int.Parse(vals[i]));
                q.Enqueue(node.left);
            }
            i++;
            // 读取再下一个 token 还原右孩子
            if (vals[i] != "#") {
                node.right = new TreeNode(int.Parse(vals[i]));
                q.Enqueue(node.right);
            }
            i++;
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.deserialize(codec.serialize(root));
