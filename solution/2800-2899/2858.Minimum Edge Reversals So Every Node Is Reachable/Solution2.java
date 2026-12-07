// clang-format off
// ============================================================================
// 2858. 可以到达每一个节点的最少边反转次数 - 方法二：换根 DP + 显式栈
//
// 【算法思路】
// 与方法一数学模型完全一致：将有向边 x -> y 建为 (x -> y, +1) 与 (y -> x, -1)。
// 为避免树退化为链（n <= 10^5）时递归 DFS 栈溢出，两次遍历均改用显式栈 stk 迭代实现：
// 第一次迭代计算以 0 为根的逆边总数 ans[0]；第二次迭代按换根公式 ans[j] = ans[i] + k 推出所有节点的答案。
//
// 【图示推演】
// 以 n = 4, edges = [[2,0], [2,1], [1,3]] 为例：
//   栈1 (求 ans[0]): (0,-1) -> (2,0)[k=-1, ans[0]=1] -> (1,2)[k=+1] -> (3,1)[k=+1]
//   栈2 (换根): ans[0]=1 -> ans[2]=0 -> ans[1]=1 -> ans[3]=2
//   最终返回 [1, 1, 0, 2]
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次显式栈遍历均为线性时间。
// 空间复杂度：O(n)，用于存储邻接表与显式栈。
// ============================================================================
// clang-format on

class Solution {
    public int[] minEdgeReversals(int n, int[][] edges) {
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var e : edges) {
            int x = e[0], y = e[1];
            // 建双向带权边：正向 +1，反向 -1
            g[x].add(new int[] {y, 1});
            g[y].add(new int[] {x, -1});
        }
        int[] ans = new int[n];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], fa = cur[1];
            for (var ne : g[i]) {
                int j = ne[0], k = ne[1];
                if (j != fa) {
                    // 第一次显式栈遍历统计根 0 的逆边总数 ans[0]
                    ans[0] += k < 0 ? 1 : 0;
                    stk.push(new int[] {j, i});
                }
            }
        }
        stk.push(new int[] {0, -1});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], fa = cur[1];
            for (var ne : g[i]) {
                int j = ne[0], k = ne[1];
                if (j != fa) {
                    // 第二次显式栈换根遍历，按 ans[j] = ans[i] + k 递推
                    ans[j] = ans[i] + k;
                    stk.push(new int[] {j, i});
                }
            }
        }
        return ans;
    }
}
