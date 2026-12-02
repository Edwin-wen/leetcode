// clang-format off
// ============================================================================
// 428. 序列化和反序列化 N 叉树 - 方法一：层序遍历 + 孩子结束哨兵
//
// 【算法思路】
// N 叉树每个节点的孩子数量不固定，直接输出层序值无法区分每个孩子归属于哪一个父节点。
// 序列化时先记录根节点值并入队；每当出队一个节点，将其所有孩子的值依次加入结果并入队，随后追加特殊分隔符「#」标记该节点的孩子列表到此结束，最终以逗号拼接。
// 反序列化时按逗号切分字符串，创建根节点入队；每当出队一个节点，连续读取后续元素构建子节点并入队，直到遇见「#」才切换到队列中的下一个父节点。
//
// 【图示推演】
// 以树 1 -> [3->[5, 6], 2, 4] 为例：
//   序列化: 写入根 「1」, 1入队
//     弹出 1: 写入孩子「3,2,4」并入队, 补结束符「#」
//     弹出 3: 写入孩子「5,6」并入队, 补结束符「#」
//     弹出 2, 4, 5, 6: 各无孩子 -> 分别写入「#」
//     结果串: 「1,3,2,4,#,5,6,#,#,#,#,#」
//
// 【复杂度分析】
// 时间复杂度：O(n)，序列化与反序列化各自访问每个节点及分隔符一次。
// 空间复杂度：O(n)，队列与序列化缓冲均需 O(n) 空间。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Codec {
    public String serialize(Node root) {
        if (root == null) {
            return "";
        }
        List<String> ans = new ArrayList<>();
        Deque<Node> q = new ArrayDeque<>();
        ans.add(String.valueOf(root.val));
        q.offer(root);
        while (!q.isEmpty()) {
            Node node = q.poll();
            if (node.children != null) {
                // 写出当前节点的全部子节点并入队
                for (Node child : node.children) {
                    ans.add(String.valueOf(child.val));
                    q.offer(child);
                }
            }
            // 使用「#」界定每个节点孩子序列的末尾
            ans.add("#");
        }
        return String.join(",", ans);
    }

    public Node deserialize(String data) {
        if ("".equals(data)) {
            return null;
        }
        String[] vals = data.split(",");
        Node root = new Node(Integer.parseInt(vals[0]), new ArrayList<>());
        Deque<Node> q = new ArrayDeque<>();
        q.offer(root);
        int i = 1;
        while (!q.isEmpty()) {
            Node node = q.poll();
            // 持续消费到「#」为止，将恢复出的子节点挂载并入队
            while (!"#".equals(vals[i])) {
                Node child = new Node(Integer.parseInt(vals[i++]), new ArrayList<>());
                node.children.add(child);
                q.offer(child);
            }
            // 游标越过「#」，切换至下一父节点
            ++i;
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.deserialize(codec.serialize(root));
