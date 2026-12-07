// clang-format off
// ============================================================================
// 2736. 最大和查询 - 方法一：离线排序 + 树状数组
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