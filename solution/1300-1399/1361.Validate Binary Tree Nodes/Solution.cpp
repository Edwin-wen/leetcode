// clang-format off
// ============================================================================
// 1361. 验证二叉树 - 方法一：并查集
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
public:
    bool validateBinaryTreeNodes(int n, vector<int>& leftChild, vector<int>& rightChild) {
        int p[n];
        iota(p, p + n, 0);
        bool vis[n];
        memset(vis, 0, sizeof(vis));
        function<int(int)> find = [&](int x) {
            // 带路径压缩的并查集查找函数
            return p[x] == x ? x : p[x] = find(p[x]);
        };
        for (int i = 0, m = n; i < m; ++i) {
            for (int j : {leftChild[i], rightChild[i]}) {
                if (j != -1) {
                    // 孩子已有父节点或与父节点已连通（成环）则非法
                    if (vis[j] || find(i) == find(j)) {
                        return false;
                    }
                    // 合并父子节点所在集合，并将连通分量数减 1
                    p[find(i)] = find(j);
                    vis[j] = true;
                    --n;
                }
            }
        }
        return n == 1;
    }
};