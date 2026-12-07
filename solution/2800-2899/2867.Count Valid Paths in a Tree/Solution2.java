// clang-format off
// ============================================================================
// 2867. 统计树中的合法路径数目 - 方法二：深度优先搜索
//
// 【题目描述】
// 给你一棵 n 个节点的无向树，节点编号为 1 到 n 。给你一个整数 n 和一个长度为 n - 1 的二维整数数组 edges ，其中 edges[i] = [u_i, v_i] 表示节点 u_i 和 v_i 在树中有一条边。
//
// 请你返回树中的 合法路径数目 。
//
// 如果在节点 a 到节点 b 之间 恰好有一个 节点的编号是质数，那么我们称路径 (a, b) 是 合法的 。
//
// 注意：
//
// - 路径 (a, b) 指的是一条从节点 a 开始到节点 b 结束的一个节点序列，序列中的节点 互不相同 ，且相邻节点之间在树上有一条边。
//
// - 路径 (a, b) 和路径 (b, a) 视为 同一条 路径，且只计入答案 一次 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 5, edges = [[1,2],[1,3],[2,4],[2,5]]
// 输出：4
// 解释：恰好有一个质数编号的节点路径有：
// - (1, 2) 因为路径 1 到 2 只包含一个质数 2 。
// - (1, 3) 因为路径 1 到 3 只包含一个质数 3 。
// - (1, 4) 因为路径 1 到 4 只包含一个质数 2 。
// - (2, 4) 因为路径 2 到 4 只包含一个质数 2 。
// 只有 4 条合法路径。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 6, edges = [[1,2],[1,3],[2,4],[3,5],[3,6]]
// 输出：6
// 解释：恰好有一个质数编号的节点路径有：
// - (1, 2) 因为路径 1 到 2 只包含一个质数 2 。
// - (1, 3) 因为路径 1 到 3 只包含一个质数 3 。
// - (1, 4) 因为路径 1 到 4 只包含一个质数 2 。
// - (1, 6) 因为路径 1 到 6 只包含一个质数 3 。
// - (2, 4) 因为路径 2 到 4 只包含一个质数 2 。
// - (3, 6) 因为路径 3 到 6 只包含一个质数 3 。
// 只有 6 条合法路径。
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - edges.length == n - 1
//
// - edges[i].length == 2
//
// - 1 <= u_i, v_i <= n
//
// - 输入保证 edges 形成一棵合法的树。
//
// 【算法思路】
// 使用欧拉筛（线性筛）预处理 [1, n] 内的质数表。
// 从根节点 1 做树形 DFS，每个节点返回二元组 (不含质数的向下路径数, 恰含一个质数的向下路径数)。
// 合并子树 y 到当前节点 x 时，将子树 y 与已遍历子树的「0质数 * 1质数」配对计入答案，再按 x 是否为质数更新当前节点的二元组。
//
// 【图示推演】
// 示例：n = 5, 边 (1,2),(1,3),(2,4),(2,5)，质数：2, 3, 5
// DFS(4): 非质数 => 返回 (1, 0)
// DFS(5): 质数   => 返回 (0, 1)
// DFS(2): 质数，初值 (0,1)；合并 4(1,0) 得 r+=1，v=(0,2)；合并 5(0,1) 得 r+=0，v=(0,2)
// DFS(3): 质数 => 返回 (0, 1)
// DFS(1): 非质数，初值 (1,0)；合并 2(0,2) 得 r+=2，v=(1,2)；合并 3(0,1) 得 r+=1，总计 r=4
//
// 【复杂度分析】
// - 时间复杂度 O(n)，线性筛与树形 DFS 均为线性时间。
// - 空间复杂度 O(n)，用于存储质数表、邻接表及递归栈。
// ============================================================================
// clang-format on

class Solution {
    public long countPaths(int n, int[][] edges) {
        List<Boolean> prime = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; ++i) {
            prime.add(true);
        }
        prime.set(1, false);

        List<Integer> all = new ArrayList<>();
        for (int i = 2; i <= n; ++i) {
            if (prime.get(i)) {
                all.add(i);
            }
            for (int x : all) {
                int temp = i * x;
                if (temp > n) {
                    break;
                }
                prime.set(temp, false);
                // 欧拉筛：保证每个合数仅被其最小质因子筛去
                if (i % x == 0) {
                    break;
                }
            }
        }

        List<List<Integer>> con = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; ++i) {
            con.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            con.get(e[0]).add(e[1]);
            con.get(e[1]).add(e[0]);
        }

        long[] r = {0};
        dfs(1, 0, con, prime, r);
        return r[0];
    }

    private long mul(long x, long y) {
        return x * y;
    }

    private class Pair {
        int first;
        int second;

        Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }
    }

    private Pair dfs(int x, int f, List<List<Integer>> con, List<Boolean> prime, long[] r) {
        // v.first 记录不含质数路径数，v.second 记录恰含一个质数路径数
        Pair v = new Pair(!prime.get(x) ? 1 : 0, prime.get(x) ? 1 : 0);
        for (int y : con.get(x)) {
            if (y == f) continue;
            Pair p = dfs(y, x, con, prime, r);
            // 子树 p 与已合并部分 v 交叉配对计入合法路径
            r[0] += mul(p.first, v.second) + mul(p.second, v.first);
            if (prime.get(x)) {
                // x 为质数时，仅能衔接子树中不含质数的路径
                v.second += p.first;
            } else {
                v.first += p.first;
                v.second += p.second;
            }
        }
        return v;
    }
}