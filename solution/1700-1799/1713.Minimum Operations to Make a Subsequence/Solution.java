// clang-format off
// ============================================================================
// 1713. 得到子序列的最少操作次数 - 方法一：最长递增子序列 + 树状数组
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