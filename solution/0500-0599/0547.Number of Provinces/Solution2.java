// clang-format off
// ============================================================================
// 547. 省份数量 - 方法二：并查集
//
// 【算法思路】
// 初始时将 n 个城市各自视为一个独立连通分量，省份数量 ans 初始化为 n；维护带路径压缩的并查集父指针数组 p（初始 p[i] = i）。
// 遍历邻接矩阵中的相连城市对 (i, j)：通过 find(i) 和 find(j) 找到各自所属连通分量的代表元。
// 若二者不在同一集合（pa != pb），则将两个连通分量合并（p[pa] = pb）并将省份总数 ans 减 1；遍历完成后返回剩余分量数 ans。
//
// 【图示推演】
// 示例：isConnected = [[1,1,0], [1,1,0], [0,0,1]]，初始 p = [0, 1, 2], ans = 3
// 检查边 (0, 1): isConnected[0][1]==1，find(0)=0 != find(1)=1 -> 合并 p[0]=1，ans = 2
// 检查边 (0, 2)、(1, 2): 均为 0 不合并
// 最终 p = [1, 1, 2]，剩余两个连通分量，返回 ans = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 * α(n))，需扫描邻接矩阵元素并执行带路径压缩的合并查询，α(n) 为反阿克曼函数（可视为常数）。
// - 空间复杂度：O(n)，并查集父数组 p 与路径压缩递归栈占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        p = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
        }
        int ans = n;
        for (int i = 0; i < n; ++i) {
            // 仅枚举矩阵上三角区域检查城市间连通性
            for (int j = i + 1; j < n; ++j) {
                if (isConnected[i][j] == 1) {
                    int pa = find(i), pb = find(j);
                    // 两城市属于不同连通分量时执行合并并使省份数减 1
                    if (pa != pb) {
                        p[pa] = pb;
                        --ans;
                    }
                }
            }
        }
        return ans;
    }

    // 带路径压缩的并查集根节点查找
    private int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }
}