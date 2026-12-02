// clang-format off
// ============================================================================
// 1183. 矩阵中 1 的最大数量 - 方法一：统计等效位置 + 贪心
// 【算法思路】
// 令 x = sideLength，最优方案一定是以左上角 x × x 子阵为基本图案周期平铺整个矩阵：若选定模位置 (r, c)，则所有满足 (i % x, j % x) == (r, c) 的格子都可同时置 1。
// 每个 x × x 子阵最多包含 maxOnes 个 1，因此统计 x^2 个模位置在 width × height 矩阵中的出现次数 cnt[k]，降序排序后贪心取前 maxOnes 个之和即可。
// 【图示推演】
// 以 width = 3, height = 3, sideLength = 2, maxOnes = 1 为例：
//   各模位置 (i%2, j%2) 出现次数：
//     (0,0): 4 次  (0,1): 2 次
//     (1,0): 2 次  (1,1): 1 次
//   降序取前 maxOnes = 1 个 -> 4。
// 【复杂度分析】
// 时间复杂度：O(width * height + x^2 log x)，x = sideLength；空间复杂度：O(x^2)。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumNumberOfOnes(int width, int height, int sideLength, int maxOnes) {
        int x = sideLength;
        vector<int> cnt(x * x);
        for (int i = 0; i < width; ++i) {
            for (int j = 0; j < height; ++j) {
                // 将坐标 (i, j) 映射到 x * x 周期图案中的等效位置编号
                int k = (i % x) * x + (j % x);
                ++cnt[k];
            }
        }
        // 按等效位置在全图中的出现次数降序排序
        sort(cnt.rbegin(), cnt.rend());
        int ans = 0;
        for (int i = 0; i < maxOnes; ++i) {
            // 贪心累加出现次数最多的前 maxOnes 个等效位置
            ans += cnt[i];
        }
        return ans;
    }
};