// clang-format off
// ============================================================================
// 2209. 用地毯覆盖后的最少白色砖块 - 方法一：记忆化搜索
// 【题目描述】
// 给你一个下标从 0 开始的 二进制 字符串 floor ，它表示地板上砖块的颜色。
//
// - floor[i] = '0' 表示地板上第 i 块砖块的颜色是 黑色 。
//
// - floor[i] = '1' 表示地板上第 i 块砖块的颜色是 白色 。
//
// 同时给你 numCarpets 和 carpetLen 。你有 numCarpets 条 黑色 的地毯，每一条 黑色 的地毯长度都为 carpetLen 块砖块。请你使用这些地毯去覆盖砖块，使得未被覆盖的剩余 白色 砖块的数目 最小 。地毯相互之间可以覆盖。
//
// 请你返回没被覆盖的白色砖块的 最少 数目。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：floor = "10110101", numCarpets = 2, carpetLen = 2
// 输出：2
// 解释：
// 上图展示了剩余 2 块白色砖块的方案。
// 没有其他方案可以使未被覆盖的白色砖块少于 2 块。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：floor = "11111", numCarpets = 2, carpetLen = 3
// 输出：0
// 解释：
// 上图展示了所有白色砖块都被覆盖的一种方案。
// 注意，地毯相互之间可以覆盖。
//
// 提示：
//
// - 1 <= carpetLen <= floor.length <= 1000
//
// - floor[i] 要么是 '0' ，要么是 '1' 。
//
// - 1 <= numCarpets <= 1000
//
// 【算法思路】
// 预处理白砖前缀和数组 s，其中 s[i] 表示前 i 块砖中白色砖块的个数。定义 dfs(i, j) 表示从下标 i 开始、剩余 j 条地毯时，最少未被覆盖的白砖数量。
// 转移分类：若 i >= n 返回 0；若 j == 0 直接利用前缀和返回剩余白砖 s[n] - s[i]；若 floor[i] == '0'（黑砖）无需覆盖直接转移到 dfs(i + 1, j)；若为白砖则在不盖 1 + dfs(i + 1, j) 与铺一条地毯 dfs(i + carpetLen, j - 1) 中取最小值，并记忆化缓存。
// 【图示推演】
// 以 floor = 「10110101」, numCarpets = 2, carpetLen = 2 为例：
// dfs(0, 2): 位置 0 为白砖，可选不盖(1 + dfs(1,2)) 或 盖 [0,1](dfs(2,1))
// 若盖 [0,1] -> dfs(2,1): 位置 2 为白砖，盖 [2,3] -> dfs(4,0) = s[8]-s[4] = 2
// 最优解剩余 2 块白砖未覆盖
// 【复杂度分析】
// 时间复杂度：O(n * m)，其中 n 为 floor 长度，m 为 numCarpets。
// 空间复杂度：O(n * m)，用于记忆化数组与递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumWhiteTiles(string floor, int numCarpets, int carpetLen) {
        int n = floor.size();
        vector<vector<int>> f(n, vector<int>(numCarpets + 1, -1));
        vector<int> s(n + 1);
        for (int i = 0; i < n; ++i) {
            // 预处理白砖前缀和数组 s，便于 O(1) 求剩余白砖数
            s[i + 1] = s[i] + (floor[i] == '1');
        }
        auto dfs = [&](this auto&& dfs, int i, int j) -> int {
            if (i >= n) {
                return 0;
            }
            if (j == 0) {
                // 地毯用完时，直接返回区间 [i, n) 内剩余的白砖总数
                return s[n] - s[i];
            }
            if (f[i][j] != -1) {
                return f[i][j];
            }
            // 当前为黑砖无需铺地毯，直接跳过到下一格
            if (s[i + 1] == s[i]) {
                return dfs(i + 1, j);
            }
            // 白砖可选择不铺地毯或铺一条地毯跳过 carpetLen 格，取较小值
            int ans = min(1 + dfs(i + 1, j), dfs(i + carpetLen, j - 1));
            f[i][j] = ans;
            return ans;
        };
        return dfs(0, numCarpets);
    }
};
