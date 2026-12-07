// clang-format off
// ============================================================================
// 1506. 找到 N 叉树的根节点 - 方法一：位运算
// 【题目描述】
// 给定一棵 N 叉树 的所有节点在一个数组 Node[] tree 中，树中每个节点都有 唯一的值 。
//
// 找到并返回 N 叉树的 根节点 。
//
// 自定义测试：
//
// N 叉树的输入序列为其层序遍历序列，每组子节点用 null 分隔（见示例）。
//
// [图示见题面]
//
// 上图中的 N 叉树的序列化描述为 [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14] 。
//
// 测试将以下列方式进行：
//
// - 输入数据的形式为树的序列化描述。
//
// - 驱动程序代码将根据序列化的输入数据构造树，并以任意顺序将每个 Node 对象放入一个数组中。
//
// - 驱动程序代码将把数组传递给 findRoot ，你所编写的函数应该在数组中查找并返回根 Node 对象。
//
// - 驱动程序代码将接受返回的 Node 对象并对其进行序列化。如果序列化的结果和输入数据 相同 ，则测试 通过 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：tree = [1,null,3,2,4,null,5,6]
// 输出：[1,null,3,2,4,null,5,6]
// 解释：来自输入数据的树如上所示。
// 驱动程序代码创建树，并以任意顺序向 findRoot 提供 Node 对象。
// 例如，传递的数组可以是 [Node(5),Node(4),Node(3),Node(6),Node(2),Node(1)] 或 [Node(2),Node(6),Node(1),Node(3),Node(5),Node(4)] 。
// findRoot 函数应该返回根 Node(1) ，驱动程序代码将序列化它并与输入数据进行比较。
// 输入数据和序列化的 Node(1) 相同，因此测试通过。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：tree = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
// 输出：[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
//
// 提示：
//
// - 节点的总个数在 [1, 5*10^4] 之间。
//
// - 每个节点都有唯一的值。
//
// 进阶：
//
// - 你可以使用 O(1) 额外内存空间且 O(n) 时间复杂度的算法来找到该树的根节点吗？
//
// 【算法思路】
// 在 tree 数组中，除根节点外，每个节点都会出现两次：一次作为数组元素，一次作为其父节点的子节点；唯独根节点只出现一次。
// 利用异或运算 a ^ a = 0 的性质，将所有节点的值及其所有子节点的值全部异或到 x 中，成对出现的非根节点值相互抵消，最终 x 即为根节点的值，再遍历一次找到对应节点即可。
// 【图示推演】
// 树: 1 -> [2, 3], 3 -> [4]
// 遍历节点及其孩子异或: (1 ^ 2 ^ 3) ^ (2) ^ (3 ^ 4) ^ (4) = 1
// 再次遍历 tree 找到 node.val == 1 -> 返回根节点 1
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为节点总数。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;


    public Node() {
        children = new ArrayList<Node>();
    }

    public Node(int _val) {
        val = _val;
        children = new ArrayList<Node>();
    }

    public Node(int _val,ArrayList<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public Node findRoot(List<Node> tree) {
        int x = 0;
        for (Node node : tree) {
            // 将所有节点值纳入异或和
            x ^= node.val;
            for (Node child : node.children) {
                // 将所有子节点值纳入异或和，最终仅剩根节点值
                x ^= child.val;
            }
        }
        for (int i = 0;; ++i) {
            // 遍历找回值等于 x 的根节点对象
            if (tree.get(i).val == x) {
                return tree.get(i);
            }
        }
    }
}