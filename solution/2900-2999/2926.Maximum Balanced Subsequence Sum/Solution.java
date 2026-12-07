// clang-format off
// ============================================================================
// 2926. 平衡子序列的最大和 - 方法一：动态规划 + 离散化树状数组
//
// 【算法思路】
// 平衡条件 nums[i] - nums[j] >= i - j 可移项转化为 nums[i] - i >= nums[j] - j。令 arr[i] = nums[i] - i，问题等价于在 arr 上选出非递减子序列，使其对应的 nums 元素和最大。
// 设 f[i] 为以 i 结尾的平衡子序列最大和，则 f[i] = max(max_{j < i, arr[j] <= arr[i]} f[j], 0) + nums[i]。对 arr 排序去重离散化后，用维护前缀最大值的树状数组在 O(log n) 内完成查询与更新，最终查询整个值域最大值即可。
//
// 【图示推演】
// 以 nums = [3, 3, 5, 6] 为例，arr[i] = nums[i] - i = [3, 2, 3, 3]：
//   离散化 s = [2, 3]（名次 2->1, 3->2）：
//   i=0 (x=3, rank=2): query(2)=-inf -> v=0+3=3,  update(2, 3)
//   i=1 (x=3, rank=1): query(1)=-inf -> v=0+3=3,  update(1, 3)
//   i=2 (x=5, rank=2): query(2)=3    -> v=3+5=8,  update(2, 8)
//   i=3 (x=6, rank=2): query(2)=8    -> v=8+6=14, update(2, 14)
//   最终 query(2) = 14
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度，排序离散化与 n 次树状数组操作均耗时 O(n log n)。
// 空间复杂度：O(n)，用于存储离散化数组和树状数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private long[] c;
    private final long inf = 1L << 60;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new long[n + 1];
        Arrays.fill(c, -inf);
    }

    public void update(int x, long v) {
        while (x <= n) {
            c[x] = Math.max(c[x], v);
            x += x & -x;
        }
    }

    public long query(int x) {
        long mx = -inf;
        while (x > 0) {
            mx = Math.max(mx, c[x]);
            x -= x & -x;
        }
        return mx;
    }
}

class Solution {
    public long maxBalancedSubsequenceSum(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        for (int i = 0; i < n; ++i) {
            // 移项构造 arr[i] = nums[i] - i，将平衡条件转化为非递减
            arr[i] = nums[i] - i;
        }
        Arrays.sort(arr);
        int m = 0;
        for (int i = 0; i < n; ++i) {
            if (i == 0 || arr[i] != arr[i - 1]) {
                arr[m++] = arr[i];
            }
        }
        BinaryIndexedTree tree = new BinaryIndexedTree(m);
        for (int i = 0; i < n; ++i) {
            // 二分查找当前 arr[i] 对应的离散化名次（1-based）
            int j = search(arr, nums[i] - i, m) + 1;
            // 查询 arr <= arr[i] 的最大前缀和（负值则舍弃另起炉灶），加上 nums[i]
            long v = Math.max(tree.query(j), 0) + nums[i];
            tree.update(j, v);
        }
        // 全局最大平衡子序列和即为整个值域的前缀最大值
        return tree.query(m);
    }

    private int search(int[] nums, int x, int r) {
        int l = 0;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}