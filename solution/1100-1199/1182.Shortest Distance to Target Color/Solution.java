// clang-format off
// ============================================================================
// 1182. 与目标颜色间的最短距离 - 方法一：预处理左右最近位置
// 【题目描述】
// 给你一个数组 colors，里面有 1、2、 3 三种颜色。
//
// 我们需要在 colors 上进行一些查询操作 queries，其中每个待查项都由两个整数 i 和 c 组成。
//
// 现在请你帮忙设计一个算法，查找从索引 i 到具有目标颜色 c 的元素之间的最短距离。
//
// 如果不存在解决方案，请返回 -1。
//
// 示例 1：
//
// 输入：colors = [1,1,2,1,3,2,2,3,3], queries = [[1,3],[2,2],[6,1]]
// 输出：[3,0,3]
// 解释：
// 距离索引 1 最近的颜色 3 位于索引 4（距离为 3）。
// 距离索引 2 最近的颜色 2 就是它自己（距离为 0）。
// 距离索引 6 最近的颜色 1 位于索引 3（距离为 3）。
//
// 示例 2：
//
// 输入：colors = [1,2], queries = [[0,3]]
// 输出：[-1]
// 解释：colors 中没有颜色 3。
//
// 提示：
//
// - 1 <= colors.length <= 5*10^4
//
// - 1 <= colors[i] <= 3
//
// - 1 <= queries.length <= 5*10^4
//
// - queries[i].length == 2
//
// - 0 <= queries[i][0] < colors.length
//
// - 1 <= queries[i][1] <= 3
//
// 【算法思路】
// 颜色只有 1、2、3 三种。从右向左扫描预处理 right[i][c]，表示下标 i 及右侧最近的颜色 c 的下标（无则为 +∞）；从左向右扫描预处理 left[i+1][c]，表示下标 i 及左侧最近的颜色 c 的下标（无则为 -∞）。
// 对每次查询 (i, c)，O(1) 计算两侧距离较小值 d = min(i - left[i+1][c-1], right[i][c-1] - i)，若 d > n 说明该颜色不存在，返回 -1。
// 【图示推演】
// 以 colors = [1, 1, 2, 1, 3, 2, 2, 3, 3], query = [1, 3] 为例：
//   下标 1 左侧无颜色 3 -> left[2][2] = -∞
//   下标 1 右侧最近颜色 3 在下标 4 -> right[1][2] = 4
//   最短距离 d = min(1 - (-∞), 4 - 1) = 3 ≤ n -> 返回 3。
// 【复杂度分析】
// 时间复杂度：O(n + q)，n 为颜色数组长度，q 为查询数；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> shortestDistanceColor(int[] colors, int[][] queries) {
        int n = colors.length;
        final int inf = 1 << 30;
        int[][] right = new int[n + 1][3];
        Arrays.fill(right[n], inf);
        for (int i = n - 1; i >= 0; --i) {
            for (int j = 0; j < 3; ++j) {
                right[i][j] = right[i + 1][j];
            }
            // 逆序预处理每个位置右侧最近的 3 种颜色下标
            right[i][colors[i] - 1] = i;
        }
        int[][] left = new int[n + 1][3];
        Arrays.fill(left[0], -inf);
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < 3; ++j) {
                left[i][j] = left[i - 1][j];
            }
            // 正序预处理每个位置左侧最近的 3 种颜色下标
            left[i][colors[i - 1] - 1] = i - 1;
        }
        List<Integer> ans = new ArrayList<>();
        for (int[] q : queries) {
            int i = q[0], c = q[1] - 1;
            // O(1) 比较左右最近距离，超过 n 返回 -1
            int d = Math.min(i - left[i + 1][c], right[i][c] - i);
            ans.add(d > n ? -1 : d);
        }
        return ans;
    }
}