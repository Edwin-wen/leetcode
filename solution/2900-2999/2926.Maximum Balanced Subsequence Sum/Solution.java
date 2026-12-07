// clang-format off
// ============================================================================
// 2926. 平衡子序列的最大和 - 方法一：动态规划 + 离散化树状数组
//
// 【题目描述】
// 给你一个下标从 0 开始的整数数组 nums 。
//
// nums 一个长度为 k 的 子序列 指的是选出 k 个 下标 i_0 < i_1 < ... < i_k-1 ，如果这个子序列满足以下条件，我们说它是 平衡的 ：
//
// - 对于范围 [1, k - 1] 内的所有 j ，nums[i_j] - nums[i_j-1] >= i_j - i_j-1 都成立。
//
// nums 长度为 1 的 子序列 是平衡的。
//
// 请你返回一个整数，表示 nums 平衡 子序列里面的 最大元素和 。
//
// 一个数组的 子序列 指的是从原数组中删除一些元素（也可能一个元素也不删除）后，剩余元素保持相对顺序得到的 非空 新数组。
//
// 示例 1：
//
// 输入：nums = [3,3,5,6]
// 输出：14
// 解释：这个例子中，选择子序列 [3,5,6] ，下标为 0 ，2 和 3 的元素被选中。
// nums[2] - nums[0] >= 2 - 0 。
// nums[3] - nums[2] >= 3 - 2 。
// 所以，这是一个平衡子序列，且它的和是所有平衡子序列里最大的。
// 包含下标 1 ，2 和 3 的子序列也是一个平衡的子序列。
// 最大平衡子序列和为 14 。
//
// 示例 2：
//
// 输入：nums = [5,-1,-3,8]
// 输出：13
// 解释：这个例子中，选择子序列 [5,8] ，下标为 0 和 3 的元素被选中。
// nums[3] - nums[0] >= 3 - 0 。
// 所以，这是一个平衡子序列，且它的和是所有平衡子序列里最大的。
// 最大平衡子序列和为 13 。
//
// 示例 3：
//
// 输入：nums = [-2,-1]
// 输出：-1
// 解释：这个例子中，选择子序列 [-1] 。
// 这是一个平衡子序列，而且它的和是 nums 所有平衡子序列里最大的。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - -10^9 <= nums[i] <= 10^9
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