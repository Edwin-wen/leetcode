// clang-format off
// ============================================================================
// 1766. 互质树 - 方法一：预处理 + 枚举 + 栈 + 回溯
//
// 【题目描述】
// 给你一个 n 个节点的树（也就是一个无环连通无向图），节点编号从 0 到 n - 1 ，且恰好有 n - 1 条边，每个节点有一个值。树的 根节点 为 0 号点。
//
// 给你一个整数数组 nums 和一个二维数组 edges 来表示这棵树。nums[i] 表示第 i 个点的值，edges[j] = [u_j, v_j] 表示节点 u_j 和节点 v_j 在树中有一条边。
//
// 当 gcd(x, y) == 1 ，我们称两个数 x 和 y 是 互质的 ，其中 gcd(x, y) 是 x 和 y 的 最大公约数 。
//
// 从节点 i 到 根 最短路径上的点都是节点 i 的祖先节点。一个节点 不是 它自己的祖先节点。
//
// 请你返回一个大小为 n 的数组 ans ，其中 ans[i]是离节点 i 最近的祖先节点且满足 nums[i] 和 nums[ans[i]] 是 互质的 ，如果不存在这样的祖先节点，ans[i] 为 -1 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：nums = [2,3,3,2], edges = [[0,1],[1,2],[1,3]]
// 输出：[-1,0,0,1]
// 解释：上图中，每个节点的值在括号中表示。
// - 节点 0 没有互质祖先。
// - 节点 1 只有一个祖先节点 0 。它们的值是互质的（gcd(2,3) == 1）。
// - 节点 2 有两个祖先节点，分别是节点 1 和节点 0 。节点 1 的值与它的值不是互质的（gcd(3,3) == 3）但节点 0 的值是互质的(gcd(2,3) == 1)，所以节点 0 是最近的符合要求的祖先节点。
// - 节点 3 有两个祖先节点，分别是节点 1 和节点 0 。它与节点 1 互质（gcd(3,2) == 1），所以节点 1 是离它最近的符合要求的祖先节点。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：nums = [5,6,10,2,3,6,15], edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]]
// 输出：[-1,0,-1,0,0,0,-1]
//
// 提示：
//
// - nums.length == n
//
// - 1
//
// - 1
//
// - edges.length == n - 1
//
// - edges[j].length == 2
//
// - 0
//
// - u_j != v_j
//
// 【算法思路】
// 节点值域 nums[i] 仅在 [1, 50] 范围内，因此可预先枚举 1..50 之间所有互质数对，存入表 f[x]。
// 从根节点 0 开始 DFS 遍历树，为每个数值 v ∈ [1, 50] 维护一个栈 stks[v]，记录当前根到节点路径上值为 v 的祖先 (节点编号, 深度)。
// 访问节点 i 时，遍历所有与 nums[i] 互质的值 v，取各非空栈顶中深度最大的祖先作为 ans[i]；进入子树前压栈，回溯时弹栈。
//
// 【图示推演】
// 以 nums = [2, 3, 3, 2], edges = [[0,1],[1,2],[1,3]] 为例：
//   访问 0(val=2, dep=0): 无祖先 -> ans[0]=-1；压栈 stks[2]=[(0,0)]
//   访问 1(val=3, dep=1): 互质值 2 栈顶 (0,0) -> ans[1]=0；压栈 stks[3]=[(1,1)]
//   访问 2(val=3, dep=2): 互质值 2 栈顶 (0,0) -> ans[2]=0
//   访问 3(val=2, dep=2): 互质值 3 栈顶 (1,1) -> ans[3]=1
//   最终 ans = [-1, 0, 0, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n * M + M^2)，其中 n 为节点数，M = 50 为值域上限。
// 空间复杂度：O(n + M^2)，用于存储邻接表、互质表及递归与路径栈。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private List<Integer>[] f;
    private Deque<int[]>[] stks;
    private int[] nums;
    private int[] ans;

    public int[] getCoprimes(int[] nums, int[][] edges) {
        int n = nums.length;
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
        }
        f = new List[51];
        stks = new Deque[51];
        Arrays.setAll(f, k -> new ArrayList<>());
        Arrays.setAll(stks, k -> new ArrayDeque<>());
        for (int i = 1; i < 51; ++i) {
            for (int j = 1; j < 51; ++j) {
                // 预处理 [1, 50] 内任意两数的互质关系
                if (gcd(i, j) == 1) {
                    f[i].add(j);
                }
            }
        }
        this.nums = nums;
        ans = new int[n];
        dfs(0, -1, 0);
        return ans;
    }

    private void dfs(int i, int fa, int depth) {
        int t = -1, k = -1;
        for (int v : f[nums[i]]) {
            var stk = stks[v];
            // 遍历与 nums[i] 互质的值栈，取栈顶深度最大者作为最近互质祖先
            if (!stk.isEmpty() && stk.peek()[1] > k) {
                t = stk.peek()[0];
                k = stk.peek()[1];
            }
        }
        ans[i] = t;
        for (int j : g[i]) {
            if (j != fa) {
                // 进入子节点前压栈，回溯后弹栈恢复祖先路径状态
                stks[nums[i]].push(new int[] {i, depth});
                dfs(j, i, depth + 1);
                stks[nums[i]].pop();
            }
        }
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
