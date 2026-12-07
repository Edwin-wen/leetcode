// clang-format off
// ============================================================================
// 2736. 最大和查询 - 方法一：离线排序 + 树状数组
//
// 【题目描述】
// 给你两个长度为 n 、下标从 0 开始的整数数组 nums1 和 nums2 ，另给你一个下标从 1 开始的二维数组 queries ，其中 queries[i] = [x_i, y_i] 。
//
// 对于第 i 个查询，在所有满足 nums1[j] >= x_i 且 nums2[j] >= y_i 的下标 j (0 <= j < n) 中，找出 nums1[j] + nums2[j] 的 最大值 ，如果不存在满足条件的 j 则返回 -1 。
//
// 返回数组 answer ，其中 answer[i] 是第 i 个查询的答案。
//
// 示例 1：
//
// 输入：nums1 = [4,3,1,2], nums2 = [2,4,9,5], queries = [[4,1],[1,3],[2,5]]
// 输出：[6,10,7]
// 解释：
// 对于第 1 个查询：x_i = 4 且 y_i = 1 ，可以选择下标 j = 0 ，此时 nums1[j] >= 4 且 nums2[j] >= 1 。nums1[j] + nums2[j] 等于 6 ，可以证明 6 是可以获得的最大值。
// 对于第 2 个查询：x_i = 1 且 y_i = 3 ，可以选择下标 j = 2 ，此时 nums1[j] >= 1 且 nums2[j] >= 3 。nums1[j] + nums2[j] 等于 10 ，可以证明 10 是可以获得的最大值。
// 对于第 3 个查询：x_i = 2 且 y_i = 5 ，可以选择下标 j = 3 ，此时 nums1[j] >= 2 且 nums2[j] >= 5 。nums1[j] + nums2[j] 等于 7 ，可以证明 7 是可以获得的最大值。
// 因此，我们返回 [6,10,7] 。
//
// 示例 2：
//
// 输入：nums1 = [3,2,5], nums2 = [2,3,4], queries = [[4,4],[3,2],[1,1]]
// 输出：[9,9,9]
// 解释：对于这个示例，我们可以选择下标 j = 2 ，该下标可以满足每个查询的限制。
//
// 示例 3：
//
// 输入：nums1 = [2,1], nums2 = [2,3], queries = [[3,3]]
// 输出：[-1]
// 解释：示例中的查询 x_i = 3 且 y_i = 3 。对于每个下标 j ，都只满足 nums1[j] < x_i 或者 nums2[j] < y_i 。因此，不存在答案。
//
// 提示：
//
// - nums1.length == nums2.length
//
// - n == nums1.length
//
// - 1 <= n <= 10^5
//
// - 1 <= nums1[i], nums2[i] <= 10^9
//
// - 1 <= queries.length <= 10^5
//
// - queries[i].length == 2
//
// - x_i == queries[i][1]
//
// - y_i == queries[i][2]
//
// - 1 <= x_i, y_i <= 10^9
//
// 【算法思路】
// 本题为二维偏序最值查询：要求 nums1[j] >= x 且 nums2[j] >= y 时 nums1[j] + nums2[j] 的最大值。
// 将点对按 nums1 降序排序，查询按 x 降序离线处理；扫描到查询 (x, y) 时，将所有 nums1 >= x 的点插入树状数组（对 nums2 离散化并反转坐标，使后缀最大值转为前缀最大值），最后在树状数组中查询 >= y 对应的前缀最大值。
//
// 【图示推演】
// 以 nums1=[4,3,1,2], nums2=[2,4,9,5], queries=[[4,1],[1,3],[2,5]] 为例：
//   点按 nums1 降序: (4,2,和6), (3,4,和7), (2,5,和7), (1,9,和10)
//   查询按 x 降序:
//     [4,1]: 插入(4,2)->和6; 查 y>=1 -> 6
//     [2,5]: 插入(3,4),(2,5)->和7; 查 y>=5 -> 7
//     [1,3]: 插入(1,9)->和10; 查 y>=3 -> 10
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log n + m log m)，排序与树状数组更新/查询开销。
// 空间复杂度：O(n + m)，存储排序数组、索引与树状数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new int[n + 1];
        Arrays.fill(c, -1);
    }

    public void update(int x, int v) {
        while (x <= n) {
            // 树状数组维护反转离散化坐标上的前缀最大值
            c[x] = Math.max(c[x], v);
            x += x & -x;
        }
    }

    public int query(int x) {
        int mx = -1;
        while (x > 0) {
            mx = Math.max(mx, c[x]);
            x -= x & -x;
        }
        return mx;
    }
}

class Solution {
    public int[] maximumSumQueries(int[] nums1, int[] nums2, int[][] queries) {
        int n = nums1.length;
        int[][] nums = new int[n][0];
        for (int i = 0; i < n; ++i) {
            nums[i] = new int[] {nums1[i], nums2[i]};
        }
        Arrays.sort(nums, (a, b) -> b[0] - a[0]);
        Arrays.sort(nums2);
        int m = queries.length;
        Integer[] idx = new Integer[m];
        for (int i = 0; i < m; ++i) {
            idx[i] = i;
        }
        Arrays.sort(idx, (i, j) -> queries[j][0] - queries[i][0]);
        int[] ans = new int[m];
        int j = 0;
        BinaryIndexedTree tree = new BinaryIndexedTree(n);
        for (int i : idx) {
            int x = queries[i][0], y = queries[i][1];
            // 将所有满足 nums1 >= x 的点加入树状数组
            for (; j < n && nums[j][0] >= x; ++j) {
                int k = n - Arrays.binarySearch(nums2, nums[j][1]);
                tree.update(k, nums[j][0] + nums[j][1]);
            }
            int p = Arrays.binarySearch(nums2, y);
            int k = p >= 0 ? n - p : n + p + 1;
            // 查询满足 nums2 >= y 的最大和
            ans[i] = tree.query(k);
        }
        return ans;
    }
}