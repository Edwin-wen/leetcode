// clang-format off
// ============================================================================
// 1713. 得到子序列的最少操作次数 - 方法一：最长递增子序列 + 树状数组
// 【题目描述】
// 给你一个数组 target ，包含若干 互不相同 的整数，以及另一个整数数组 arr ，arr 可能 包含重复元素。
//
// 每一次操作中，你可以在 arr 的任意位置插入任一整数。比方说，如果 arr = [1,4,1,2] ，那么你可以在中间添加 3 得到 [1,4,3,1,2] 。你可以在数组最开始或最后面添加整数。
//
// 请你返回 最少 操作次数，使得 target 成为 arr 的一个子序列。
//
// 一个数组的 子序列 指的是删除原数组的某些元素（可能一个元素都不删除），同时不改变其余元素的相对顺序得到的数组。比方说，[2,7,4] 是 [4,2,3,7,2,1,4] 的子序列（加粗元素），但 [2,4,2] 不是子序列。
//
// 示例 1：
//
// 输入：target = [5,1,3], arr = [9,4,2,3,4]
// 输出：2
// 解释：你可以添加 5 和 1 ，使得 arr 变为 [5,9,4,1,2,3,4] ，target 为 arr 的子序列。
//
// 示例 2：
//
// 输入：target = [6,4,8,1,3,2], arr = [4,7,6,2,3,8,6,1]
// 输出：3
//
// 提示：
//
// - 1 <= target.length, arr.length <= 10^5
//
// - 1 <= target[i], arr[i] <= 10^9
//
// - target 不包含任何重复元素。
//
// 【算法思路】
// 最少插入次数等于 target 的长度 m 减去 target 与 arr 的最长公共子序列（LCS）长度。由于 target 中元素互不相同，可将 target 中每个值映射为 1-based 下标。
// 过滤 arr 中不在 target 里的元素并替换为对应下标得到序列 nums，原 LCS 问题等价于求 nums 的最长严格递增子序列（LIS）；用维护前缀最大值的树状数组在 O(n log m) 内求出 LIS 长度。
// 【图示推演】
// 以 target = [5, 1, 3], arr = [9, 4, 2, 3, 4] 为例：
// 1. 映射表 d = {5: 1, 1: 2, 3: 3}
// 2. 过滤转换 arr -> nums = [3]
// 3. 树状数组求 LIS：query(2) + 1 = 1 -> ans = 1
// 4. 最少操作次数 = m - ans = 3 - 1 = 2
// 【复杂度分析】
// 时间复杂度：O(m + n log m)；空间复杂度：O(m + n)，m、n 分别为 target 和 arr 的长度。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new int[n + 1];
    }

    public void update(int x, int v) {
        // 树状数组维护前缀最大值
        for (; x <= n; x += x & -x) {
            c[x] = Math.max(c[x], v);
        }
    }

    public int query(int x) {
        int ans = 0;
        for (; x > 0; x -= x & -x) {
            ans = Math.max(ans, c[x]);
        }
        return ans;
    }
}

class Solution {
    public int minOperations(int[] target, int[] arr) {
        int m = target.length;
        Map<Integer, Integer> d = new HashMap<>(m);
        for (int i = 0; i < m; i++) {
            // 记录 target 中每个元素的 1-based 下标
            d.put(target[i], i + 1);
        }
        List<Integer> nums = new ArrayList<>();
        for (int x : arr) {
            if (d.containsKey(x)) {
                nums.add(d.get(x));
            }
        }
        BinaryIndexedTree tree = new BinaryIndexedTree(m);
        int ans = 0;
        for (int x : nums) {
            // 查询小于 x 的最长递增子序列长度并加 1
            int v = tree.query(x - 1) + 1;
            ans = Math.max(ans, v);
            tree.update(x, v);
        }
        return m - ans;
    }
}