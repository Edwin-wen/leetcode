// clang-format off
// ============================================================================
// 1766. 互质树 - 方法二：预处理 + 枚举 + 显式栈
//
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能导致栈溢出，因此使用显式栈模拟先序遍历与回溯。
// 预处理 1..50 的互质表 f，显式栈帧保存 (当前节点 i, 父节点 fa, 深度 depth, 下一个邻接点下标 k)。
// 首次访问 (k == 0) 时查询各互质值栈顶的最大深度祖先记录 ans[i]；每次向孩子推进前将 (i, depth) 压入 stks[nums[i]]，返回时弹出。
//
// 【图示推演】
// 以链 0(val=2) - 1(val=3) - 2(val=3) 为例：
//   帧 (0,-1,0,0): k=0 算 ans[0]=-1 -> 压 stks[2]=(0,0)，推帧 (1,0,1,0)
//   帧 (1,0,1,0):  k=0 查 stks[2] 得 ans[1]=0 -> 压 stks[3]=(1,1)，推帧 (2,1,2,0)
//   帧 (2,1,2,0):  k=0 查 stks[2] 得 ans[2]=0 -> 无未访孩子，弹帧
//   回到帧 1: k>0 弹出 stks[3] 中 (1,1)，完成回溯
//
// 【复杂度分析】
// 时间复杂度：O(n * M + M^2)，其中 n 为节点数，M = 50 为值域上限。
// 空间复杂度：O(n + M^2)，显式栈深度最坏为 O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int[] getCoprimes(int[] nums, int[][] edges) {
        int n = nums.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
        }
        List<Integer>[] f = new List[51];
        Deque<int[]>[] stks = new Deque[51];
        Arrays.setAll(f, k -> new ArrayList<>());
        Arrays.setAll(stks, k -> new ArrayDeque<>());
        for (int i = 1; i < 51; ++i) {
            for (int j = 1; j < 51; ++j) {
                // 预处理 [1, 50] 内所有互质数对
                if (gcd(i, j) == 1) {
                    f[i].add(j);
                }
            }
        }
        int[] ans = new int[n];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.peek();
            int i = cur[0], fa = cur[1], depth = cur[2], k = cur[3];
            // 首次访问节点 i，枚举互质值栈顶寻找深度最大的祖先
            if (k == 0) {
                int t = -1, mx = -1;
                for (int v : f[nums[i]]) {
                    Deque<int[]> s = stks[v];
                    if (!s.isEmpty() && s.peek()[1] > mx) {
                        t = s.peek()[0];
                        mx = s.peek()[1];
                    }
                }
                ans[i] = t;
            } else {
                int jprev = g[i].get(k - 1);
                if (jprev != fa) {
                    // 从上一孩子返回，弹出当前节点完成回溯
                    stks[nums[i]].pop();
                }
            }
            while (k < g[i].size() && g[i].get(k) == fa) {
                ++k;
            }
            if (k == g[i].size()) {
                stk.pop();
                continue;
            }
            int j = g[i].get(k);
            cur[3] = k + 1;
            // 走向孩子 j 前将 (i, depth) 压入值栈并推入子帧
            stks[nums[i]].push(new int[] {i, depth});
            stk.push(new int[] {j, i, depth + 1, 0});
        }
        return ans;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
