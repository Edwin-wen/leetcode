// clang-format off
// ============================================================================
// 2440. 创建价值相同的连通块 - 方法二：枚举 + 显式栈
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
// 与方法一相同，从大到小枚举总权和 s 的因子 k（目标单块权和 t = s / k）。为避免树退化为链时递归过深导致栈溢出，改用显式栈模拟后序遍历。
// 栈中存储三元组 (i, fa, state)：state == 0 表示首次进入，先将 (i, fa, 1) 压回栈底再压入所有子节点；state == 1 表示子节点均已算完，累加点权与子节点剩余和 sz[j]。若 x > t 直接返回 false，若 x == t 则置 sz[i] = 0 表示切开。
//
// 【图示推演】
// 显式栈后序状态流转 (节点 i, 父节点 fa):
//   弹出 (i, fa, 0) -> 压入 (i, fa, 1), 再压入所有子节点 (j, i, 0)
//   弹出 (i, fa, 1) -> x = nums[i] + sum(sz[j])
//     ├─ x > t  -> 失败返回 false
//     ├─ x == t -> sz[i] = 0 (切断与父节点的边)
//     └─ x < t  -> sz[i] = x (留给父节点合并)
//
// 【复杂度分析】
// - 时间复杂度：O(n * d(s))，其中 d(s) 为 s 的因子个数（O(sqrt(s))）。
// - 空间复杂度：O(n)，显式栈、邻接表与 sz 数组均占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int componentValue(int[] nums, int[][] edges) {
        int n = nums.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        int s = sum(nums), mx = max(nums);
        // 从大到小枚举总权和 s 的因子 k
        for (int k = Math.min(n, s / mx); k > 1; --k) {
            if (s % k == 0 && check(nums, g, s / k)) {
                return k - 1;
            }
        }
        return 0;
    }

    private boolean check(int[] nums, List<Integer>[] g, int t) {
        int n = nums.length;
        int[] sz = new int[n];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], fa = cur[1], state = cur[2];
            if (state == 0) {
                // 显式栈后序展开：先压入离开状态 1，再压入所有子节点
                stk.push(new int[] {i, fa, 1});
                for (int j : g[i]) {
                    if (j != fa) {
                        stk.push(new int[] {j, i, 0});
                    }
                }
            } else {
                int x = nums[i];
                for (int j : g[i]) {
                    if (j != fa) {
                        x += sz[j];
                    }
                }
                if (x > t) {
                    return false;
                }
                // 子树和恰好等于 t 时记为 0（切开），否则留给父节点合并
                sz[i] = x == t ? 0 : x;
            }
        }
        return sz[0] == 0;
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
