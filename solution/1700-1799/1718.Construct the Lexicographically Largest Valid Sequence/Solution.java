// clang-format off
// ============================================================================
// 1718. 构建字典序最大的可行序列 - 方法一：贪心 + 回溯搜索
//
// 【算法思路】
// 目标序列长度为 2n - 1（代码使用 1-based 下标 1..2n-1），其中 1 出现 1 次，2..n 各出现 2 次且间距恰为自身。
// 为使字典序最大，从左到右逐位填充空位 u；每个空位优先从大到小尝试放置 i = n..2（同时占用 u 与 u+i），最后再尝试放置 1。
// 由于按字典序从大到小搜索，首次到达 u == 2n 时得到的完整序列即为字典序最大的合法解，直接返回即可。
//
// 【图示推演】
// 例：n = 3，序列长度 2*3-1 = 5（下标 1..5）
//   u=1：优先试 3 -> path[1]=path[4]=3 -> [3, _, _, 3, _]
//   u=2：试 2，但 u+2=4 已被占；改试 1 -> path[2]=1 -> [3, 1, _, 3, _]
//   u=3：试 2 -> path[3]=path[5]=2 -> [3, 1, 2, 3, 2]
//   u=4,5 均已填充，到达 u=6 首次成功，返回 [3, 1, 2, 3, 2]
//
// 【复杂度分析】
// - 时间复杂度：最坏情况为指数级 O(n!)，但贪心优先试大数与间距约束剪枝极强，n <= 20 时可快速找到首解。
// - 空间复杂度：O(n)，用于 path、cnt 数组及最大深度为 2n 的递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int[] path;
    private int[] cnt;
    private int n;

    public int[] constructDistancedSequence(int n) {
        this.n = n;
        path = new int[n * 2];
        cnt = new int[n * 2];
        Arrays.fill(cnt, 2);
        cnt[1] = 1;
        dfs(1);
        int[] ans = new int[n * 2 - 1];
        for (int i = 0; i < ans.length; ++i) {
            ans[i] = path[i + 1];
        }
        return ans;
    }

    private boolean dfs(int u) {
        // 所有位置均已填满，找到字典序最大解
        if (u == n * 2) {
            return true;
        }
        // 当前位置已填充，直接递归处理下一位
        if (path[u] > 0) {
            return dfs(u + 1);
        }
        for (int i = n; i > 1; --i) {
            // 从大到小枚举 2..n，检查 u+i 合法且为空位
            if (cnt[i] > 0 && u + i < n * 2 && path[u + i] == 0) {
                cnt[i] = 0;
                path[u] = i;
                path[u + i] = i;
                if (dfs(u + 1)) {
                    return true;
                }
                cnt[i] = 2;
                // 回溯恢复现场
                path[u] = 0;
                path[u + i] = 0;
            }
        }
        if (cnt[1] > 0) {
            path[u] = 1;
            cnt[1] = 0;
            if (dfs(u + 1)) {
                return true;
            }
            cnt[1] = 1;
            path[u] = 0;
        }
        return false;
    }
}