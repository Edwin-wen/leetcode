// clang-format off
// ============================================================================
// 3915. 距离至少为 K 的交替子序列的最大和 - 方法一：动态规划 + 树状数组
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums 和一个整数 k。
//
// 选择一个下标满足 0 <= i_1 < i_2 < ... < i_m < n 的 子序列，并满足：
//
// - 对于每个 1 <= t < m，都有 i_t+1 - i_t >= k。
//
// - 所选的值构成一个 严格交替 序列。换句话说，满足以下两种形式之一：
//
// - nums[i_1] < nums[i_2] > nums[i_3] < ...，或
//
// - nums[i_1] > nums[i_2] < nums[i_3] > ...
//
// 长度为 1 的 子序列 也被认为符合 严格交替 。一个 有效 子序列的得分为其所选元素值的 总和。
//
// 返回一个整数，表示有效子序列可能取得的 最大得分。
//
// 子序列 是指通过删除原数组中的某些元素或不删除任何元素，并且不改变剩余元素相对顺序后得到的数组。
//
// 示例 1：
//
// 输入： nums = [5,4,2], k = 2
//
// 输出： 7
//
// 解释：
//
// 一种最优选择是下标 [0, 2]，对应的值为 [5, 2]。
//
// - 距离条件成立，因为 2 - 0 = 2 >= k。
//
// - 这些值严格交替，因为 5 > 2。
//
// 得分为 5 + 2 = 7。
//
// 示例 2：
//
// 输入： nums = [3,5,4,2,4], k = 1
//
// 输出： 14
//
// 解释：
//
// 一种最优选择是下标 [0, 1, 3, 4]，对应的值为 [3, 5, 2, 4]。
//
// - 距离条件成立，因为任意两个相邻选中下标之差都至少为 k = 1。
//
// - 这些值严格交替，因为 3 < 5 > 2 < 4。
//
// 得分为 3 + 5 + 2 + 4 = 14。
//
// 示例 3：
//
// 输入： nums = [5], k = 1
//
// 输出： 5
//
// 解释：
//
// 唯一的有效子序列是 [5]。长度为 1 的子序列始终是严格交替的，因此得分为 5。
//
// 提示：
//
// - 1 <= n == nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^5
//
// - 1 <= k <= n
//
// 【算法思路】
// 设 f[i][0] 表示以 i 结尾且末位为谷（需接在更大峰后）的最大和，f[i][1] 表示以 i 结尾且末位为峰（需接在更小谷后）的最大和。
// 将 nums 离散化到 [1, m]，用两棵树状数组分别维护值域前缀最大（bit0 维护 f[j][0]）与值域后缀最大（bit1 反转下标 m+1-r 维护 f[j][1]）。处理下标 i 时先将 i-k 的状态插入树状数组，保证参与转移的前驱天然满足距离 >= k。
// 【图示推演】
// 以 nums = [5, 4, 2], k = 2 为例（离散化: 2->1, 4->2, 5->3）：
// i=0(5, r=3): 无前驱 -> f[0][0]=5, f[0][1]=5
// i=1(4, r=2): i<k 无前驱 -> f[1][0]=4, f[1][1]=4
// i=2(2, r=1): 先插入 i-k=0(r=3): bit0[3]=5, bit1[1]=5
//   f[2][0] = 2 + bit1.query(3-1) = 2 + 5 = 7；f[2][1] = 2 + bit0.query(0) = 2 -> ans = 7
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序离散化及每步树状数组查询更新均为 O(log n)。
// 空间复杂度：O(n)，用于存储离散化数组、DP 数组与两棵树状数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private final int n;
    private final long[] c;

    BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new long[n + 1];
    }

    void update(int x, long val) {
        while (x <= n) {
            c[x] = Math.max(c[x], val);
            x += x & -x;
        }
    }

    long query(int x) {
        long ans = 0;
        while (x > 0) {
            ans = Math.max(ans, c[x]);
            x -= x & -x;
        }
        return ans;
    }
}

class Solution {
    public long maxAlternatingSum(int[] nums, int k) {
        int[] sorted = nums.clone();
        // 排序并原地去重完成值域离散化
        Arrays.sort(sorted);
        int m = 0;
        for (int i = 0; i < sorted.length; ++i) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[m++] = sorted[i];
            }
        }
        BinaryIndexedTree bit0 = new BinaryIndexedTree(m);
        BinaryIndexedTree bit1 = new BinaryIndexedTree(m);
        int n = nums.length;
        long[][] f = new long[n][2];
        long ans = 0;
        for (int i = 0; i < n; ++i) {
            // 延迟至下标 i 时才将 i-k 的状态入树，保证前驱距离至少为 k
            if (i >= k) {
                int r = rank(sorted, m, nums[i - k]);
                bit0.update(r, f[i - k][0]);
                bit1.update(m + 1 - r, f[i - k][1]);
            }
            int r = rank(sorted, m, nums[i]);
            // 谷接在更大峰后（查 bit1 后缀最大），峰接在更小谷后（查 bit0 前缀最大）
            f[i][0] = nums[i] + bit1.query(m - r);
            f[i][1] = nums[i] + bit0.query(r - 1);
            ans = Math.max(ans, Math.max(f[i][0], f[i][1]));
        }
        return ans;
    }

    private int rank(int[] sorted, int m, int x) {
        int l = 0, r = m;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (sorted[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l + 1;
    }
}
