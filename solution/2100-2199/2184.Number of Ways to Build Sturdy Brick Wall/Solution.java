// clang-format off
// ============================================================================
// 2184. 建造坚实的砖墙的方法数 - 方法一：DFS + 动态规划
// 【题目描述】
// 给你两个整数 height 与width ，表示你要建造的砖墙的高和宽。再给你一个下标从 0 开始的数组 bricks ，其中第 i 块砖的高度是 1 ，宽度为 bricks[i] 。每种砖的数量都是 无限 的，并且砖 不可以 进行旋转。
//
// 墙的每一行必须正好 width 单位长。为了让墙体 坚实 ，除了在首尾的位置，相邻的行砖缝 不能 在同一个位置。
//
// 请你返回建造坚实的砖墙的方法数，由于答案可能很大，需要对 10^9 + 7 取余 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：height = 2, width = 3, bricks = [1,2]
// 输出：2
// 解释：前两图中的两种方法是建造一座坚实砖墙的唯二的方法。注意，第三幅图所展示的不是坚实的砖墙，因为相邻的行在中间的连接点位置相同。
//
// 示例 2：
//
// 输入：height = 1, width = 1, bricks = [5]
// 输出：0
// 解释：无法建造符合题目要求的砖墙，因为仅有的砖的长度比墙还要长。
//
// 提示：
//
// - 1 <= height <= 100
//
// - 1 <= width <= 10
//
// - 1 <= bricks.length <= 10
//
// - 1 <= bricks[i] <= 10
//
// - bricks 中所有数字 互不相同
//
// 【算法思路】
// 由于 width <= 10，单层砖块的合法排列总数较少。先通过 DFS 枚举所有总宽度恰好为 width 的砖块排列存入数组。
// 接着两两检查排列是否相容：用双指针比较两排砖块的前缀和（即内部砖缝位置），若除首尾外不存在相同砖缝，则在邻接表 g 中连边。最后使用动态规划，dp[i][j] 表示第 i 层使用第 j 种排列的方案数，从上一层所有相容状态转移累加并取模。
// 【图示推演】
// 以 height = 2, width = 3, bricks = [1, 2] 为例：
// DFS 得到单层合法排列：0:[1,1,1] (缝1,2), 1:[1,2] (缝1), 2:[2,1] (缝2)
// 相容关系 g：0 与谁都不相容(含缝1和2)；1 与 2 相容；2 与 1 相容
// 第 0 层：dp[0] = [1, 1, 1]
// 第 1 层：dp[1][0]=0, dp[1][1]=dp[0][2]=1, dp[1][2]=dp[0][1]=1
// 总方案数：0 + 1 + 1 = 2
// 【复杂度分析】
// 时间复杂度：O(height * n^2)，其中 n 为单层合法排列数（width <= 10 时 n <= 512）。
// 空间复杂度：O(n^2 + height * n)，用于存储相容图 g 和 DP 表。
// ============================================================================
// clang-format on

class Solution {
    private List<List<Integer>> res = new ArrayList<>();
    private List<Integer> t = new ArrayList<>();
    private static final int MOD = (int) 1e9 + 7;
    private int width;
    private int[] bricks;

    public int buildWall(int height, int width, int[] bricks) {
        this.width = width;
        this.bricks = bricks;
        // DFS 搜索所有宽度为 width 的单层砖块排列
        dfs(0);
        int n = res.size();
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        // 构建单层排列之间的相容图 g
        for (int i = 0; i < n; ++i) {
            if (check(res.get(i), res.get(i))) {
                g[i].add(i);
            }
            for (int j = i + 1; j < n; ++j) {
                if (check(res.get(i), res.get(j))) {
                    g[i].add(j);
                    g[j].add(i);
                }
            }
        }
        int[][] dp = new int[height][n];
        for (int j = 0; j < n; ++j) {
            // 初始化首层每种合法排列的方案数为 1
            dp[0][j] = 1;
        }
        for (int i = 1; i < height; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k : g[j]) {
                    // 从上一层所有相容排列 k 转移到当前层排列 j
                    dp[i][j] = (dp[i][j] + dp[i - 1][k]) % MOD;
                }
            }
        }
        int ans = 0;
        for (int j = 0; j < n; ++j) {
            ans = (ans + dp[height - 1][j]) % MOD;
        }
        return ans;
    }

    private boolean check(List<Integer> a, List<Integer> b) {
        int s1 = a.get(0);
        int s2 = b.get(0);
        int i = 1, j = 1;
        // 双指针推进两排前缀和，检查是否存在重合的内部砖缝
        while (i < a.size() && j < b.size()) {
            if (s1 == s2) {
                return false;
            }
            if (s1 < s2) {
                s1 += a.get(i++);
            } else {
                s2 += b.get(j++);
            }
        }
        return true;
    }

    private void dfs(int v) {
        if (v > width) {
            return;
        }
        // 宽度恰好等于 width，保存该单层排列方案
        if (v == width) {
            res.add(new ArrayList<>(t));
            return;
        }
        for (int x : bricks) {
            t.add(x);
            dfs(v + x);
            t.remove(t.size() - 1);
        }
    }
}