// clang-format off
// ============================================================================
// 1744. 你能在你最喜欢的那天吃到你最喜欢的糖果吗？ - 方法一：前缀和 + 区间交集判断
//
// 【题目描述】
// 给你一个下标从 0 开始的正整数数组 candiesCount ，其中 candiesCount[i] 表示你拥有的第 i 类糖果的数目。同时给你一个二维数组 queries ，其中 queries[i] = [favoriteType_i, favoriteDay_i, dailyCap_i] 。
//
// 你按照如下规则进行一场游戏：
//
// - 你从第 0 天开始吃糖果。
//
// - 你在吃完 所有 第 i - 1 类糖果之前，不能 吃任何一颗第 i 类糖果。
//
// - 在吃完所有糖果之前，你必须每天 至少 吃 一颗 糖果。
//
// 请你构建一个布尔型数组 answer ，用以给出 queries 中每一项的对应答案。此数组满足：
//
// - answer.length == queries.length 。answer[i] 是 queries[i] 的答案。
//
// - answer[i] 为 true 的条件是：在每天吃 不超过 dailyCap_i_ 颗糖果的前提下，你可以在第 favoriteDay_i 天吃到第 favoriteType_i 类糖果；否则 answer[i] 为 false 。
//
// 注意，只要满足上面 3 条规则中的第二条规则，你就可以在同一天吃不同类型的糖果。
//
// 请你返回得到的数组 answer 。
//
// 示例 1：
//
// 输入：candiesCount = [7,4,5,3,8], queries = [[0,2,2],[4,2,4],[2,13,1000000000]]
// 输出：[true,false,true]
// 提示：
// 1- 在第 0 天吃 2 颗糖果(类型 0），第 1 天吃 2 颗糖果（类型 0），第 2 天你可以吃到类型 0 的糖果。
// 2- 每天你最多吃 4 颗糖果。即使第 0 天吃 4 颗糖果（类型 0），第 1 天吃 4 颗糖果（类型 0 和类型 1），你也没办法在第 2 天吃到类型 4 的糖果。换言之，你没法在每天吃 4 颗糖果的限制下在第 2 天吃到第 4 类糖果。
// 3- 如果你每天吃 1 颗糖果，你可以在第 13 天吃到类型 2 的糖果。
//
// 示例 2：
//
// 输入：candiesCount = [5,2,6,4,1], queries = [[3,1,2],[4,10,3],[3,10,100],[4,100,30],[1,3,1]]
// 输出：[false,true,true,false,false]
//
// 提示：
//
// - 1
//
// - 1
//
// - 1
//
// - queries[i].length == 3
//
// - 0
//
// - 0
//
// - 1
//
// 【算法思路】
// 预处理前缀和数组 s，其中 s[t] 表示第 0..(t-1) 类糖果的总数，因此第 t 类糖果的编号区间（1-based）为 [s[t] + 1, s[t + 1]]。
// 从第 0 天到第 day 天共经过 day + 1 天：每天至少吃 1 颗、至多吃 mx 颗，因此第 day 天能吃到的糖果编号范围为 [day + 1, (day + 1) * mx]。
// 两个闭区间有交集的充要条件为：day + 1 <= s[t + 1]（即 day < s[t + 1]）且 (day + 1) * mx >= s[t] + 1（即 (day + 1) * mx > s[t]）。注意使用 64 位整数防止乘法溢出。
//
// 【图示推演】
// 例：candiesCount = [7, 4, 5, 3, 8] -> 前缀和 s = [0, 7, 11, 16, 19, 27]
//   查询 [t=0, day=2, mx=2]：least=2 < s[1]=7 且 most=(2+1)*2=6 > s[0]=0 -> true
//   查询 [t=4, day=2, mx=4]：most=(2+1)*4=12 <= s[4]=19 -> 吃不到第 4 类 -> false
//
// 【复杂度分析】
// - 时间复杂度：O(n + q)，其中 n 为糖果种类数，q 为查询次数，每次查询 O(1) 判定。
// - 空间复杂度：O(n)，用于存储长度为 n + 1 的前缀和数组 s。
// ============================================================================
// clang-format on

class Solution {
    public boolean[] canEat(int[] candiesCount, int[][] queries) {
        int n = candiesCount.length;
        long[] s = new long[n + 1];
        for (int i = 0; i < n; ++i) {
            // 预处理糖果数量的前缀和数组 s
            s[i + 1] = s[i] + candiesCount[i];
        }
        int m = queries.length;
        boolean[] ans = new boolean[m];
        for (int i = 0; i < m; ++i) {
            int t = queries[i][0], day = queries[i][1], mx = queries[i][2];
            // 计算第 day 天的最少与最多吃糖边界（强转 long 防溢出）
            long least = day, most = (long) (day + 1) * mx;
            // 判断两区间是否存在交集
            ans[i] = least < s[t + 1] && most > s[t];
        }
        return ans;
    }
}