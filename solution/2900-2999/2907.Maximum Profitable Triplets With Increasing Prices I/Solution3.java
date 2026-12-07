// clang-format off
// ============================================================================
// 2907. 价格递增的最大利润三元组 I - 方法三：离散化 + 树状数组
//
// 【题目描述】
// 给定两个长度为 n 的 下标从 0 开始 的数组 prices 和 profits。商店里有 n 件商品，其中第 i 件商品的价格为 prices[i]，利润为 profits[i]。
//
// 我们必须按照以下条件选择三件商品：
//
// - prices[i] < prices[j] < prices[k]，其中 i < j < k。
//
// 如果我们选择满足上述条件的索引 i，j 和 k 的商品，那么利润就是 profits[i] + profits[j] + profits[k]。
//
// 返回我们能得到的最大利润，如果无法选择三件满足条件的商品，则返回 -1。
//
// 示例 1：
//
// 输入： prices = [10,2,3,4], profits = [100,2,7,10]
// 输出： 19
// 解释： 我们不能选择索引为 i=0 的商品，因为不存在索引 j 和 k 满足条件。
// 所以我们能选择的唯一三元组是索引为 1，2 和 3 的商品，这是一个有效的选择，因为 prices[1] < prices[2] < prices[3]。
// 答案就是它们的利润之和，即 2 + 7 + 10 = 19。
//
// 示例 2:
//
// 输入： prices = [1,2,3,4,5], profits = [1,5,3,4,6]
// 输出： 15
// 解释： 我们可以选择任意三件商品，因为对于每个索引三元组 i，j 和 k 满足 i < j < k，条件都成立。
// 因此我们能得到的最大利润就是三件最赚钱的商品，它们的索引分别是 1，3 和 4。
// 答案就是它们的利润之和，即 5 + 4 + 6 = 15。
//
// 示例 3:
//
// 输入： prices = [4,3,2,1], profits = [33,20,19,87]
// 输出： -1
// 解释： 我们不能选择任何满足条件的索引三元组，所以我们返回 -1。
//
// 提示：
//
// - 3 <= prices.length == profits.length <= 2000
//
// - 1 <= prices[i] <= 10^6
//
// - 1 <= profits[i] <= 10^6
//
// 【算法思路】
// 方法二直接以价格原值作为树状数组下标，当价格值域 M 较大时空间开销偏高；本题可将所有价格排序去重后离散化为 1..m 的名次（m <= n）。
// 利用二分查找将每个 prices[i] 映射为名次 x，随后与方法二相同，分别正序和倒序借助两棵树状数组维护前缀最大利润，最终枚举中间下标求最大三元组利润和。
//
// 【图示推演】
// 以 prices = [10, 2, 3, 4], profits = [100, 2, 7, 10] 为例：
//   排序去重得 s = [2, 3, 4, 10]，名次映射为 2->1, 3->2, 4->3, 10->4 (m=4)：
//   正序扫 tree1：i=2 (名次2) 查 query(1)=2 得 left[2]=2
//   倒序扫 tree2（对称名次 5 - rank）：i=2 (对称名次3) 查 query(2)=10 得 right[2]=10
//   合并 i=2: 2 + 7 + 10 = 19，树状数组大小从 M 缩减至 m + 1
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序离散化、二分查找及树状数组操作均在 O(n log n) 内完成。
// 空间复杂度：O(n)，离散化数组、left/right 数组及树状数组大小均不超过 n + 1。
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
            c[x] = Math.max(c[x], v);
            x += x & -x;
        }
    }

    public int query(int x) {
        int mx = 0;
        while (x > 0) {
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
        int[] s = prices.clone();
        Arrays.sort(s);
        int m = 0;
        for (int i = 0; i < n; ++i) {
            if (i == 0 || s[i] != s[i - 1]) {
                // 对排序后的价格数组原地去重，完成离散化
                s[m++] = s[i];
            }
        }
        BinaryIndexedTree tree1 = new BinaryIndexedTree(m + 1);
        BinaryIndexedTree tree2 = new BinaryIndexedTree(m + 1);
        for (int i = 0; i < n; ++i) {
            // 二分查找当前价格对应的离散化名次（1-based）
            int x = search(s, prices[i], m);
            left[i] = tree1.query(x - 1);
            tree1.update(x, profits[i]);
        }
        for (int i = n - 1; i >= 0; --i) {
            // 将离散化名次对称映射，用于查询右侧更大价格的最大利润
            int x = m + 1 - search(s, prices[i], m);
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
        return l + 1;
    }
}