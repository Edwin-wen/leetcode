// clang-format off
// ============================================================================
// 2440. 创建价值相同的连通块 - 方法一：枚举连通块的个数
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
