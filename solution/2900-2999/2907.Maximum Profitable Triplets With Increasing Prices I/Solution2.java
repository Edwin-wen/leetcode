// clang-format off
// ============================================================================
// 2907. 价格递增的最大利润三元组 I - 方法二：树状数组
//
// 【算法思路】
// 以价格为下标构建两棵维护前缀最大值的树状数组 tree1 和 tree2，将左右两侧的线性扫描优化为对数级查询。
// 从左到右遍历时，用 tree1 查询价格严格小于 prices[i] 的最大利润作为 left[i]，再将 profits[i] 更新到位置 prices[i]；从右到左遍历时，将价格对称映射为 m + 1 - prices[i]，用 tree2 查询严格大于 prices[i] 的最大利润作为 right[i]，最后枚举中间下标合并答案。
//
// 【图示推演】
// 以 prices = [10, 2, 3, 4], profits = [100, 2, 7, 10], m = 10 为例：
//   正序扫 tree1（查 < x）：
//     i=0(10): left[0]=0, 更新 10->100 | i=1(2): left[1]=0, 更新 2->2
//     i=2(3):  left[2]=query(2)=2, 更新 3->7 | i=3(4): left[3]=query(3)=7, 更新 4->10
//   倒序扫 tree2（映射 y = 11 - x，查 < y 即原价 > x）：
//     i=3(4->7): right[3]=0, 更新 7->10 | i=2(3->8): right[2]=query(7)=10, 更新 8->7
//   合并 i=2: left[2] + profits[2] + right[2] = 2 + 7 + 10 = 19
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M 为 prices 中的最大值，每次查询与更新耗时 O(log M)。
// 空间复杂度：O(n + M)，用于存储 left、right 数组及两棵值域为 M 的树状数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new int[n + 1];
    }

    public void update(int x, int v) {
        while (x <= n) {
            // 单点更新树状数组维护的前缀最大值
            c[x] = Math.max(c[x], v);
            x += x & -x;
        }
    }

    public int query(int x) {
        int mx = 0;
        while (x > 0) {
            // 查询区间 [1, x] 内的最大利润
            mx = Math.max(mx, c[x]);
            x -= x & -x;
        }
        return mx;
    }
}

class Solution {
    public int maxProfit(int[] prices, int[] profits) {
        int n = prices.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int m = 0;
        for (int x : prices) {
            m = Math.max(m, x);
        }
        BinaryIndexedTree tree1 = new BinaryIndexedTree(m + 1);
        BinaryIndexedTree tree2 = new BinaryIndexedTree(m + 1);
        for (int i = 0; i < n; ++i) {
            int x = prices[i];
            // 查询左侧价格严格小于 prices[i] 的最大利润
            left[i] = tree1.query(x - 1);
            tree1.update(x, profits[i]);
        }
        for (int i = n - 1; i >= 0; --i) {
            // 将价格对称映射，使原价严格大于转为前缀严格小于
            int x = m + 1 - prices[i];
            right[i] = tree2.query(x - 1);
            tree2.update(x, profits[i]);
        }
        int ans = -1;
        for (int i = 0; i < n; ++i) {
            // 左右两侧均存在合法商品时更新最大利润和
            if (left[i] > 0 && right[i] > 0) {
                ans = Math.max(ans, left[i] + profits[i] + right[i]);
            }
        }
        return ans;
    }
}