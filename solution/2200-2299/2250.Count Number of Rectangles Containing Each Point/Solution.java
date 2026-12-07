// clang-format off
// ============================================================================
// 2250. 统计包含每个点的矩形数目 - 方法一：按高度分组 + 排序二分
// 【题目描述】
// 给你一个二维整数数组 rectangles ，其中 rectangles[i] = [l_i, h_i] 表示第 i 个矩形长为 l_i 高为 h_i 。给你一个二维整数数组 points ，其中 points[j] = [x_j, y_j] 是坐标为 (x_j, y_j) 的一个点。
//
// 第 i 个矩形的 左下角 在 (0, 0) 处，右上角 在 (l_i, h_i) 。
//
// 请你返回一个整数数组 count ，长度为 points.length，其中 count[j]是 包含 第 j 个点的矩形数目。
//
// 如果 0 <= x_j <= l_i 且 0 <= y_j <= h_i ，那么我们说第 i 个矩形包含第 j 个点。如果一个点刚好在矩形的 边上 ，这个点也被视为被矩形包含。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：rectangles = [[1,2],[2,3],[2,5]], points = [[2,1],[1,4]]
// 输出：[2,1]
// 解释：
// 第一个矩形不包含任何点。
// 第二个矩形只包含一个点 (2, 1) 。
// 第三个矩形包含点 (2, 1) 和 (1, 4) 。
// 包含点 (2, 1) 的矩形数目为 2 。
// 包含点 (1, 4) 的矩形数目为 1 。
// 所以，我们返回 [2, 1] 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：rectangles = [[1,1],[2,2],[3,3]], points = [[1,3],[1,1]]
// 输出：[1,3]
// 解释：
// 第一个矩形只包含点 (1, 1) 。
// 第二个矩形只包含点 (1, 1) 。
// 第三个矩形包含点 (1, 3) 和 (1, 1) 。
// 包含点 (1, 3) 的矩形数目为 1 。
// 包含点 (1, 1) 的矩形数目为 3 。
// 所以，我们返回 [1, 3] 。
//
// 提示：
//
// - 1 <= rectangles.length, points.length <= 5 * 10^4
//
// - rectangles[i].length == points[j].length == 2
//
// - 1 <= l_i, x_j <= 10^9
//
// - 1 <= h_i, y_j <= 100
//
// - 所有 rectangles 互不相同 。
//
// - 所有 points 互不相同 。
//
// 【算法思路】
// 矩形高度 h 的范围很小（1 <= h <= 100），而宽度 l 可达 10^9，因此按高度 h 将所有矩形的宽度 l 分组存入 d[h]，并对每组宽度升序排序。
// 点 (x, y) 被矩形 (l, h) 包含当且仅当 l >= x 且 h >= y。
// 对每个查询点 (x, y)，枚举高度 h in [y, 100]，在有序数组 d[h] 中二分查找首个 >= x 的位置，累加该高度下宽度 >= x 的矩形数量。
// 【图示推演】
// 以 rectangles = [[1,2],[2,3],[2,5]], points = [[2,1],[1,4]] 为例：
// 按高度分组排序：d[2]=[1], d[3]=[2], d[5]=[2]
// 查询 (2, 1): h=2 得 0, h=3 得 1, h=5 得 1 -> 共 2 个
// 查询 (1, 4): h=5 得 1 -> 共 1 个
// 返回 [2, 1]。
// 【复杂度分析】
// 时间复杂度：O(n log n + q * H log n)，其中 n 为矩形数，q 为查询点数，H = 100 为最大高度。
// 空间复杂度：O(n + H)，用于按高度分组存储所有矩形的宽度。
// ============================================================================
// clang-format on

class Solution {
    public int[] countRectangles(int[][] rectangles, int[][] points) {
        int n = 101;
        List<Integer>[] d = new List[n];
        Arrays.setAll(d, k -> new ArrayList<>());
        for (int[] r : rectangles) {
            // 按矩形高度分组存储宽度，随后对每组升序排序
            d[r[1]].add(r[0]);
        }
        for (List<Integer> v : d) {
            Collections.sort(v);
        }
        int m = points.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            int x = points[i][0], y = points[i][1];
            int cnt = 0;
            // 枚举所有高度 h >= y 的分组
            for (int h = y; h < n; ++h) {
                List<Integer> xs = d[h];
                int left = 0, right = xs.size();
                while (left < right) {
                    int mid = (left + right) >> 1;
                    if (xs.get(mid) >= x) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                // 二分找到首个 >= x 的下标 left，累加满足条件的矩形数
                cnt += xs.size() - left;
            }
            ans[i] = cnt;
        }
        return ans;
    }
}