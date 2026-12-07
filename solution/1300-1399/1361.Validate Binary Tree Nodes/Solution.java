// clang-format off
// ============================================================================
// 1361. 验证二叉树 - 方法一：并查集
// 【题目描述】
// 二叉树上有 n 个节点，按从 0 到 n - 1 编号，其中节点 i 的两个子节点分别是 leftChild[i] 和 rightChild[i]。
//
// 只有 所有 节点能够形成且 只 形成 一颗 有效的二叉树时，返回 true；否则返回 false。
//
// 如果节点 i 没有左子节点，那么 leftChild[i] 就等于 -1。右子节点也符合该规则。
//
// 注意：节点没有值，本问题中仅仅使用节点编号。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 4, leftChild = [1,-1,3,-1], rightChild = [2,-1,-1,-1]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 4, leftChild = [1,-1,3,-1], rightChild = [2,3,-1,-1]
// 输出：false
//
// 示例 3：
//
// [图示见题面]
//
// 输入：n = 2, leftChild = [1,0], rightChild = [-1,-1]
// 输出：false
//
// 提示：
//
// - n == leftChild.length == rightChild.length
//
// - 1 <= n <= 10^4
//
// - -1 <= leftChild[i], rightChild[i] <= n - 1
//
// 【算法思路】
// 一棵有效的二叉树必须满足：每个节点至多一个父节点、图中无环、且所有节点恰好构成一个连通分量。
// 遍历每个节点 i 及其非空左右孩子 j：若 vis[j] 为真说明多父，若 find(i) == find(j) 说明成环，均返回 false；否则合并连通分量并令分量数减 1，最终检查分量数是否为 1。
// 【图示推演】
// n=4, left=[1,-1,3,-1], right=[2,-1,-1,-1]
// 0->1: 合并(0,1), vis[1]=T, n=3; 0->2: 合并(0,2), vis[2]=T, n=2
// 2->3: 合并(2,3), vis[3]=T, n=1 -> 最终 n==1，返回 true
// 【复杂度分析】
// 时间复杂度：O(n * alpha(n))，空间复杂度：O(n)，其中 n 为节点数，alpha 为反阿克曼函数。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        p = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
        }
        boolean[] vis = new boolean[n];
        for (int i = 0, m = n; i < m; ++i) {
            for (int j : new int[] {leftChild[i], rightChild[i]}) {
                if (j != -1) {
                    // 检测多父节点或成环情况
                    if (vis[j] || find(i) == find(j)) {
                        return false;
                    }
                    // 合并父子节点所在连通分量并减少分量计数
                    p[find(i)] = find(j);
                    vis[j] = true;
                    --n;
                }
            }
        }
        return n == 1;
    }

    private int find(int x) {
        if (p[x] != x) {
            // 路径压缩查找并查集根节点
            p[x] = find(p[x]);
        }
        return p[x];
    }
}