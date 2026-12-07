// clang-format off
// ============================================================================
// 1183. 矩阵中 1 的最大数量 - 方法一：统计等效位置 + 贪心
// 【题目描述】
// 现在有一个尺寸为 width * height 的矩阵 M，矩阵中的每个单元格的值不是 0 就是 1。
//
// 而且矩阵 M 中每个大小为 sideLength * sideLength 的 正方形 子阵中，1 的数量不得超过 maxOnes。
//
// 请你设计一个算法，计算矩阵中最多可以有多少个 1。
//
// 示例 1：
//
// 输入：width = 3, height = 3, sideLength = 2, maxOnes = 1
// 输出：4
// 解释：
// 题目要求：在一个 3*3 的矩阵中，每一个 2*2 的子阵中的 1 的数目不超过 1 个。
// 最好的解决方案中，矩阵 M 里最多可以有 4 个 1，如下所示：
// [1,0,1]
// [0,0,0]
// [1,0,1]
//
// 示例 2：
//
// 输入：width = 3, height = 3, sideLength = 2, maxOnes = 2
// 输出：6
// 解释：
// [1,0,1]
// [1,0,1]
// [1,0,1]
//
// 提示：
//
// - 1 <= width, height <= 100
//
// - 1 <= sideLength <= width, height
//
// - 0 <= maxOnes <= sideLength * sideLength
//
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
    public int maximumNumberOfOnes(int width, int height, int sideLength, int maxOnes) {
        int x = sideLength;
        int[] cnt = new int[x * x];
        for (int i = 0; i < width; ++i) {
            for (int j = 0; j < height; ++j) {
                // 映射坐标到 x * x 周期块中的等效位置并计数
                int k = (i % x) * x + (j % x);
                ++cnt[k];
            }
        }
        // 排序后逆序选取前 maxOnes 个最大频次
        Arrays.sort(cnt);
        int ans = 0;
        for (int i = 0; i < maxOnes; ++i) {
            // 累加最多可放置的 1 的数量
            ans += cnt[cnt.length - i - 1];
        }
        return ans;
    }
}