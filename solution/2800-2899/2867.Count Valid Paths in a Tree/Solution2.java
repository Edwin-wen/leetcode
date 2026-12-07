// clang-format off
// ============================================================================
// 2867. 统计树中的合法路径数目 - 方法二：深度优先搜索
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