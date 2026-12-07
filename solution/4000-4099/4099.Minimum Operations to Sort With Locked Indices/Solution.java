// clang-format off
// ============================================================================
// 4099. 将锁定数组排序的最少操作次数 - 方法一：树状数组 + 贪心
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums，其中 nums 是范围 [1, n] 内整数的一个 排列。
//
// 同时给你一个长度为 n 的 二进制 数组 locked 和一个整数 k。
//
// - locked[i] = 1 表示下标 i 已锁定。
//
// - locked[i] = 0 表示下标 i 已解锁。
//
// 你可以按 任意顺序 执行以下操作：
//
// - 交换：选择一个下标 i，需满足下标 i 和 i + 1 当前都处于解锁状态，然后交换 nums[i] 和 nums[i + 1]。
//
// - 解锁：选择一个下标 i，满足 locked[i] = 1，并通过将 locked[i] = 0 来 永久 解锁它。
//
// 你可以执行任意次数的交换操作，但 最多 只能执行 k 次解锁操作。
//
// 返回将 nums 排序为 严格递增 顺序所需的 最小总操作次数 。如果不可能，则返回 -1。
//
// 示例 1：
//
// 输入： nums = [2,1,3,4], locked = [0,1,0,1], k = 1
//
// 输出： 2
//
// 解释：
//
// - 解锁下标 1。数组 locked 变为 [0,0,0,1]。
//
// - 交换 nums[0] 和 nums[1]。数组 nums 变为 [1,2,3,4]。
//
// 总操作次数为 1 + 1 = 2。
//
// 示例 2：
//
// 输入： nums = [3,1,2], locked = [1,0,1], k = 2
//
// 输出： 4
//
// 解释：
//
// - 解锁下标 0 和 2。此时所有下标都已解锁。
//
// - 交换下标 0 和 1。数组 nums 变为 [1,3,2]。
//
// - 交换下标 1 和 2。数组 nums 变为 [1,2,3]。
//
// 总操作次数为 2 + 2 = 4。
//
// 示例 3：
//
// 输入： nums = [2,3,1], locked = [1,0,0], k = 0
//
// 输出： -1
//
// 解释：
//
// 下标 0 被锁定，因此它的值无法被移动。由于 k = 0，无法解锁任何下标。因此，无法对数组进行排序。
//
// 提示：
//
// - 1 <= n == nums.length == locked.length <= 2000
//
// - 1 <= nums[i] <= n
//
// - 0 <= locked[i] <= 1
//
// - nums 是范围 [1, n] 内整数的一个排列。
//
// - 0 <= k <= n
//
// 【算法思路】
// 总操作次数分为最少相邻交换次数和最少解锁次数：最少相邻交换次数恒等于排列的逆序对数 inv，可倒序遍历配合树状数组在 O(n log n) 内求出。
// 正序遍历维护前缀最大值 mx：每当 mx == i + 1 时切出一个极小独立区间 [j..i]。若区间长度 > 1（即 i > j），其内部所有下标都必须参与跨界交换，因此必须全部解锁；累加所需解锁次数 cnt，若 cnt > k 返回 -1，否则返回 cnt + inv。
// 【图示推演】
// 以 nums = [2, 1, 3, 4], locked = [0, 1, 0, 1], k = 1 为例：
// 逆序对统计：仅 (2, 1) -> inv = 1
// 极小独立区间划分：[0..1] (mx=2, 长度>1 需解锁 locked[0]+locked[1]=1), [2..2] (长度1 不需解锁), [3..3] (长度1 不需解锁)
// cnt = 1 <= k -> 总操作次数 = cnt + inv = 1 + 1 = 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，树状数组统计逆序对耗时 O(n log n)，划分独立区间耗时 O(n)。
// 空间复杂度：O(n)，用于树状数组存储。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private final int n;
    private final int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new int[n + 1];
    }

    public void update(int x, int delta) {
        while (x <= n) {
            c[x] += delta;
            x += x & -x;
        }
    }

    public int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            x -= x & -x;
        }
        return s;
    }
}

class Solution {
    public int minOperations(int[] nums, int[] locked, int k) {
        int n = nums.length;
        BinaryIndexedTree bit = new BinaryIndexedTree(n);
        int inv = 0;
        for (int i = n - 1; i >= 0; --i) {
            // 倒序遍历并用树状数组统计逆序对数 inv
            inv += bit.query(nums[i] - 1);
            bit.update(nums[i], 1);
        }

        int cnt = 0, mx = 0, j = 0;
        for (int i = 0; i < n; ++i) {
            mx = Math.max(mx, nums[i]);
            // 前缀最大值恰好为 i + 1，切分极小独立区间 [j..i]
            if (mx == i + 1) {
                if (i > j) {
                    // 区间长度大于 1 时累加区间内所有锁定下标的解锁次数
                    for (int p = j; p <= i; ++p) {
                        cnt += locked[p];
                    }
                }
                j = i + 1;
            }
        }

        return cnt > k ? -1 : cnt + inv;
    }
}
