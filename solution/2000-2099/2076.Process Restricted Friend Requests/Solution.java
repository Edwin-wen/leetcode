// clang-format off
// ============================================================================
// 2076. 处理含限制条件的好友请求 - 方法一：并查集
// 【算法思路】
// 使用带路径压缩的并查集维护当前的好友连通分量。按顺序处理每个好友请求 [u, v]：
// 先找到两人的根节点 pu = find(u) 与 pv = find(v)。若 pu == pv，两人已在同一朋友圈，请求直接成功。
// 否则遍历所有限制条件 [x, y]，若其根节点 (px, py) 恰好分别等于 (pu, pv) 或 (pv, pu)，说明合并 u、v 会导致 x、y 间接成为朋友，必须拒绝；
// 若所有限制均未冲突，则接受请求并将 pu 与 pv 合并。
// 【图示推演】
// 示例: n = 3, restrictions = [[0, 1]], requests = [[0, 2], [2, 1]]
// 初始并查集: {0}, {1}, {2}
// 请求 [0, 2]: find(0)=0, find(2)=2，限制 [0,1] 根为 (0,1) 不冲突 -> 合并 {0,2}，ans=[true]
// 请求 [2, 1]: find(2)=2(与0同组), find(1)=1，限制 [0,1] 根为 (2,1) 冲突 -> 拒绝，ans=[true, false]
// 【复杂度分析】
// 时间复杂度：O(q * m * α(n))，其中 q 为请求数，m 为限制数，α 为反阿克曼函数。
// 空间复杂度：O(n)，用于存储并查集父节点数组。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        p = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
        }
        int m = requests.length;
        boolean[] ans = new boolean[m];
        for (int i = 0; i < m; ++i) {
            int u = requests[i][0], v = requests[i][1];
            int pu = find(u), pv = find(v);
            // 若 u 与 v 已处于同一连通分量，请求直接成功
            if (pu == pv) {
                ans[i] = true;
            } else {
                boolean ok = true;
                for (var r : restrictions) {
                    int px = find(r[0]), py = find(r[1]);
                    // 枚举所有限制条件，判断合并 pu、pv 是否会导致受限两人连通
                    if ((pu == px && pv == py) || (pu == py && pv == px)) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    ans[i] = true;
                    // 无冲突则接受请求并合并集合
                    p[pu] = pv;
                }
            }
        }
        return ans;
    }

    // 带路径压缩的并查集查找
    private int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }
}