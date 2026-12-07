// clang-format off
// ============================================================================
// 1575. 统计所有可行路径 - 方法一：记忆化搜索
//
// 【题目描述】
// 给你一个 互不相同 的整数数组，其中 locations[i] 表示第 i 个城市的位置。同时给你 start，finish 和 fuel 分别表示出发城市、目的地城市和你初始拥有的汽油总量
//
// 每一步中，如果你在城市 i ，你可以选择任意一个城市 j ，满足 j != i 且 0 <= j < locations.length ，并移动到城市 j 。从城市 i 移动到 j 消耗的汽油量为 |locations[i] - locations[j]|，|x| 表示 x 的绝对值。
//
// 请注意， fuel 任何时刻都 不能 为负，且你 可以 经过任意城市超过一次（包括 start 和 finish ）。
//
// 请你返回从 start 到 finish 所有可能路径的数目。
//
// 由于答案可能很大， 请将它对 10^9 + 7 取余后返回。
//
// 示例 1：
//
// 输入：locations = [2,3,6,8,4], start = 1, finish = 3, fuel = 5
// 输出：4
// 解释：以下为所有可能路径，每一条都用了 5 单位的汽油：
// 1 -> 3
// 1 -> 2 -> 3
// 1 -> 4 -> 3
// 1 -> 4 -> 2 -> 3
//
// 示例 2：
//
// 输入：locations = [4,3,1], start = 1, finish = 0, fuel = 6
// 输出：5
// 解释：以下为所有可能的路径：
// 1 -> 0，使用汽油量为 fuel = 1
// 1 -> 2 -> 0，使用汽油量为 fuel = 5
// 1 -> 2 -> 1 -> 0，使用汽油量为 fuel = 5
// 1 -> 0 -> 1 -> 0，使用汽油量为 fuel = 3
// 1 -> 0 -> 1 -> 0 -> 1 -> 0，使用汽油量为 fuel = 5
//
// 示例 3：
//
// 输入：locations = [5,2,1], start = 0, finish = 2, fuel = 3
// 输出：0
// 解释：没有办法只用 3 单位的汽油从 0 到达 2 。因为最短路径需要 4 单位的汽油。
//
// 提示：
//
// - 2 <= locations.length <= 100
//
// - 1 <= locations[i] <= 10^9
//
// - 所有 locations 中的整数 互不相同 。
//
// - 0 <= start, finish < locations.length
//
// - 1 <= fuel <= 200
//
// 【算法思路】
// 1. 定义 dfs(i, k) 表示当前位于城市 i、剩余油量为 k 时到达目的地 finish 的路径总数。
// 2. 剪枝：若 k < |locations[i] - locations[finish]|，剩余油量不足以直达终点，直接返回 0；若当前已在 finish，则先计入 1 条「原地结束」的路径。
// 3. 枚举所有其他城市 j != i，累加 dfs(j, k - |locations[i] - locations[j]|) 并对 10^9 + 7 取模，借助记忆化数组 f[i][k] 避免重复计算。
//
// 【图示推演】
// locations = [2, 3, 6, 8, 4], start = 1(3), finish = 3(8), fuel = 5
// dfs(1, 5): -> j=3(耗5): dfs(3,0)=1
//            -> j=2(耗3): dfs(2,2) -> j=3(耗2): dfs(3,0)=1
//            -> j=4(耗1): dfs(4,4) -> j=3(耗4): 1; j=2(耗2)->j=3(耗2): 1
// 汇总: 1 + 1 + 2 = 4 条路径
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 * fuel)，状态数 O(n * fuel)，每个状态枚举 O(n) 个下一城市。
// - 空间复杂度：O(n * fuel)，用于记忆化缓存表与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int[] locations;
    private int finish;
    private int n;
    private Integer[][] f;
    private final int mod = (int) 1e9 + 7;

    public int countRoutes(int[] locations, int start, int finish, int fuel) {
        n = locations.length;
        this.locations = locations;
        this.finish = finish;
        f = new Integer[n][fuel + 1];
        return dfs(start, fuel);
    }

    private int dfs(int i, int k) {
        // 剪枝：剩余油量不足以从当前城市直达终点
        if (k < Math.abs(locations[i] - locations[finish])) {
            return 0;
        }
        if (f[i][k] != null) {
            return f[i][k];
        }
        // 若已在终点，先计入 1 条立即结束的路径
        int ans = i == finish ? 1 : 0;
        for (int j = 0; j < n; ++j) {
            if (j != i) {
                // 枚举下一城市 j 并累加剩余油量对应的路径数
                ans = (ans + dfs(j, k - Math.abs(locations[i] - locations[j]))) % mod;
            }
        }
        return f[i][k] = ans;
    }
}