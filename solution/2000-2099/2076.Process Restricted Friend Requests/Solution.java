// clang-format off
// ============================================================================
// 2076. 处理含限制条件的好友请求 - 方法一：并查集
// 【题目描述】
// 给你一个整数 n ，表示网络上的用户数目。每个用户按从 0 到 n - 1 进行编号。
//
// 给你一个下标从 0 开始的二维整数数组 restrictions ，其中 restrictions[i] = [x_i, y_i] 意味着用户 x_i 和用户 y_i 不能 成为 朋友 ，不管是 直接 还是通过其他用户 间接 。
//
// 最初，用户里没有人是其他用户的朋友。给你一个下标从 0 开始的二维整数数组 requests 表示好友请求的列表，其中 requests[j] = [u_j, v_j] 是用户 u_j 和用户 v_j 之间的一条好友请求。
//
// 如果 u_j 和 v_j 可以成为 朋友 ，那么好友请求将会 成功 。每个好友请求都会按列表中给出的顺序进行处理（即，requests[j] 会在 requests[j + 1] 前）。一旦请求成功，那么对所有未来的好友请求而言， u_j 和 v_j 将会 成为直接朋友 。
//
// 返回一个 布尔数组 result ，其中元素遵循此规则：如果第 j 个好友请求 成功 ，那么 result[j] 就是 true ；否则，为 false 。
//
// 注意：如果 u_j 和 v_j 已经是直接朋友，那么他们之间的请求将仍然 成功 。
//
// 示例 1：
//
// 输入：n = 3, restrictions = [[0,1]], requests = [[0,2],[2,1]]
// 输出：[true,false]
// 解释：
// 请求 0 ：用户 0 和 用户 2 可以成为朋友，所以他们成为直接朋友。
// 请求 1 ：用户 2 和 用户 1 不能成为朋友，因为这会使 用户 0 和 用户 1 成为间接朋友 (1--2--0) 。
//
// 示例 2：
//
// 输入：n = 3, restrictions = [[0,1]], requests = [[1,2],[0,2]]
// 输出：[true,false]
// 解释：
// 请求 0 ：用户 1 和 用户 2 可以成为朋友，所以他们成为直接朋友。
// 请求 1 ：用户 0 和 用户 2 不能成为朋友，因为这会使 用户 0 和 用户 1 成为间接朋友 (0--2--1) 。
//
// 示例 3：
//
// 输入：n = 5, restrictions = [[0,1],[1,2],[2,3]], requests = [[0,4],[1,2],[3,1],[3,4]]
// 输出：[true,false,true,false]
// 解释：
// 请求 0 ：用户 0 和 用户 4 可以成为朋友，所以他们成为直接朋友。
// 请求 1 ：用户 1 和 用户 2 不能成为朋友，因为他们之间存在限制。
// 请求 2 ：用户 3 和 用户 1 可以成为朋友，所以他们成为直接朋友。
// 请求 3 ：用户 3 和 用户 4 不能成为朋友，因为这会使 用户 0 和 用户 1 成为间接朋友 (0--4--3--1) 。
//
// 提示：
//
// - 2 <= n <= 1000
//
// - 0 <= restrictions.length <= 1000
//
// - restrictions[i].length == 2
//
// - 0 <= x_i, y_i <= n - 1
//
// - x_i != y_i
//
// - 1 <= requests.length <= 1000
//
// - requests[j].length == 2
//
// - 0 <= u_j, v_j <= n - 1
//
// - u_j != v_j
//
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