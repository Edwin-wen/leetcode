// clang-format off
// ============================================================================
// 2440. 创建价值相同的连通块 - 方法一：枚举连通块的个数
//
// 【题目描述】
// 有一棵 n 个节点的无向树，节点编号为 0 到 n - 1 。
//
// 给你一个长度为 n 下标从 0 开始的整数数组 nums ，其中 nums[i] 表示第 i 个节点的值。同时给你一个长度为 n - 1 的二维整数数组 edges ，其中 edges[i] = [a_i, b_i] 表示节点 a_i 与 b_i 之间有一条边。
//
// 你可以 删除 一些边，将这棵树分成几个连通块。一个连通块的 价值 定义为这个连通块中 所有 节点 i 对应的 nums[i] 之和。
//
// 你需要删除一些边，删除后得到的各个连通块的价值都相等。请返回你可以删除的边数 最多 为多少。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：nums = [6,2,2,2,6], edges = [[0,1],[1,2],[1,3],[3,4]]
// 输出：2
// 解释：上图展示了我们可以删除边 [0,1] 和 [3,4] 。得到的连通块为 [0] ，[1,2,3] 和 [4] 。每个连通块的价值都为 6 。可以证明没有别的更好的删除方案存在了，所以答案为 2 。
//
// 示例 2：
//
// 输入：nums = [2], edges = []
// 输出：0
// 解释：没有任何边可以删除。
//
// 提示：
//
// - 1 <= n <= 2 * 10^4
//
// - nums.length == n
//
// - 1 <= nums[i] <= 50
//
// - edges.length == n - 1
//
// - edges[i].length == 2
//
// - 0 <= edges[i][0], edges[i][1] <= n - 1
//
// - edges 表示一棵合法的树。
//
// 【算法思路】
// 若将树划分为 k 个价值相等的连通块（需删除 k-1 条边），则 k 必整除总权和 s，且单块目标权和 t = s / k 不小于最大点权 mx，故 k 的最大可能值为 min(n, s / mx)。
// 从大到小枚举满足 s % k == 0 的 k，通过树上后序 DFS 校验能否划分：累计当前子树剩余权和 x；若 x == t，说明恰好构成一个连通块，与父节点断开并返回 0；若 x > t 则划分失败返回 -1；否则返回 x 继续向上合并。
// 首次满足 dfs(0, -1) == 0 时，返回 k - 1 即为最多可删除边数。
//
// 【图示推演】
// 示例：nums = [6, 2, 2, 2, 6], s = 18, mx = 6 -> k 从 3 向下枚举
// k = 3, 目标 t = 6:
//   节点4(6)==6 -> 切开返0; 节点2(2)->返2; 节点3(2+0)->返2
//   节点1(2+2+2=6)==6 -> 切开返0; 节点0(6+0=6)==6 -> 返0
// 根返回 0 划分成功 -> 最多可删 k-1 = 2 条边
//
// 【复杂度分析】
// - 时间复杂度：O(n * d(s))，其中 d(s) 为总和 s 的因子个数（上界 O(sqrt(s))），每次校验 DFS 耗时 O(n)。
// - 空间复杂度：O(n)，用于邻接表建图及递归调用栈。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private int[] nums;
    private int t;

    public int componentValue(int[] nums, int[][] edges) {
        int n = nums.length;
        g = new List[n];
        this.nums = nums;
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        int s = sum(nums), mx = max(nums);
        // 从大到小枚举总和 s 的因子 k 作为连通块数量
        for (int k = Math.min(n, s / mx); k > 1; --k) {
            if (s % k == 0) {
                t = s / k;
                if (dfs(0, -1) == 0) {
                    return k - 1;
                }
            }
        }
        return 0;
    }

    private int dfs(int i, int fa) {
        int x = nums[i];
        for (int j : g[i]) {
            if (j != fa) {
                int y = dfs(j, i);
                // 若子树返回 -1 说明无法划分，直接向上返回失败
                if (y == -1) {
                    return -1;
                }
                x += y;
            }
        }
        if (x > t) {
            return -1;
        }
        // 权和达到 t 时断开该子树（返回 0），否则继续向上累加
        return x < t ? x : 0;
    }

    private int sum(int[] arr) {
        int x = 0;
        for (int v : arr) {
            x += v;
        }
        return x;
    }

    private int max(int[] arr) {
        int x = arr[0];
        for (int v : arr) {
            x = Math.max(x, v);
        }
        return x;
    }
}
