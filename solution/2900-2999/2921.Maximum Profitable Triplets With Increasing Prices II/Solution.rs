// ============================================================================
// 2921. 价格递增的最大利润三元组 II - 方法一：树状数组
//
// 【题目描述】
// 给定长度为 n 的数组 prices 和 profits （下标从 0 开始）。一个商店有 n 个商品，第 i 个商品的价格为 prices[i]，利润为 profits[i]。
//
// 需要选择三个商品，满足以下条件：
//
// - prices[i] < prices[j] < prices[k]，其中 i < j < k。
//
// 如果选择的商品 i, j 和 k 满足以下条件，那么利润将等于 profits[i] + profits[j] + profits[k]。
//
// 返回能够获得的 最大利润，如果不可能满足给定条件，返回 -1。
//
// 示例 1：
//
// 输入：prices = [10,2,3,4], profits = [100,2,7,10]
// 输出：19
// 解释：不能选择下标 i=0 的商品，因为没有下标 j 和 k 的商品满足条件。
// 只能选择下标为 1、2、3 的三个商品，这是有效的选择，因为 prices[1] < prices[2] < prices[3]。
// 答案是它们的利润之和，即 2 + 7 + 10 = 19。
//
// 示例 2：
//
// 输入：prices = [1,2,3,4,5], profits = [1,5,3,4,6]
// 输出：15
// 解释：可以选择任意三个商品，因为对于每组满足下标为 i < j < k 的三个商品，条件都成立。
// 因此，能得到的最大利润就是利润和最大的三个商品，即下标为 1，3 和 4 的商品。
// 答案就是它们的利润之和，即 5 + 4 + 6 = 15。
//
// 示例 3：
//
// 输入：prices = [4,3,2,1], profits = [33,20,19,87]
// 输出：-1
// 解释：找不到任何可以满足条件的三个商品，所以返回 -1.
//
// 提示：
//
// - 3 <= prices.length == profits.length <= 50000
//
// - 1 <= prices[i] <= 5000
//
// - 1 <= profits[i] <= 10^6
//
// 【算法思路】
// 枚举中间商品 j，需要快速查询左侧价格严格小于 prices[j] 的最大利润 left[j] 以及右侧价格严格大于 prices[j] 的最大利润 right[j]。
// 以价格为下标建立两棵维护前缀最大值的树状数组：正序遍历时用 tree1 查询 [1, prices[i] - 1] 的最大值；倒序遍历时将价格对称映射为 m + 1 - prices[i]，用 tree2 查询对称前缀最大值，最后枚举中间下标合并答案。
//
// 【图示推演】
// 以 prices = [10, 2, 3, 4], profits = [100, 2, 7, 10], m = 10 为例：
//   正序扫 tree1：i=2 (price=3) 查询 query(2) = 2 -> left[2] = 2
//   倒序扫 tree2（对称值 11 - price）：i=2 (对称值 8) 查询 query(7) = 10 -> right[2] = 10
//   枚举合并：i=2 满足 left[2]>0 且 right[2]>0，总利润 = 2 + 7 + 10 = 19
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M <= 5000 为最大价格。
// 空间复杂度：O(n + M)，用于存储 left、right 数组及两棵树状数组。
// ============================================================================

struct BinaryIndexedTree {
    n: usize,
    c: Vec<i32>,
}

impl BinaryIndexedTree {
    fn new(n: usize) -> BinaryIndexedTree {
        BinaryIndexedTree {
            n,
            c: vec![0; n + 1],
        }
    }

    fn update(&mut self, x: usize, v: i32) {
        let mut x = x;
        while x <= self.n {
            // 单点更新树状数组维护的前缀最大利润
            self.c[x] = self.c[x].max(v);
            x += x & x.wrapping_neg();
        }
    }

    fn query(&self, x: usize) -> i32 {
        let mut x = x;
        let mut mx = 0;
        while x > 0 {
            mx = mx.max(self.c[x]);
            x -= x & x.wrapping_neg();
        }
        mx
    }
}

impl Solution {
    pub fn max_profit(prices: Vec<i32>, profits: Vec<i32>) -> i32 {
        let n = prices.len();
        let mut left = vec![0; n];
        let mut right = vec![0; n];
        let m = prices.iter().cloned().max().unwrap_or(0);

        let mut tree1 = BinaryIndexedTree::new((m as usize) + 1);
        let mut tree2 = BinaryIndexedTree::new((m as usize) + 1);

        for i in 0..n {
            let x = prices[i] as usize;
            // 查询左侧价格严格小于 prices[i] 的最大利润
            left[i] = tree1.query(x - 1);
            tree1.update(x, profits[i]);
        }

        for i in (0..n).rev() {
            // 将价格对称映射，把右侧严格大于转为前缀严格小于查询
            let x = (m + 1 - prices[i]) as usize;
            right[i] = tree2.query(x - 1);
            tree2.update(x, profits[i]);
        }

        let mut ans = -1;
        for i in 0..n {
            // 左右两侧均存在合法商品时，更新最大利润和
            if left[i] > 0 && right[i] > 0 {
                ans = ans.max(left[i] + profits[i] + right[i]);
            }
        }

        ans
    }
}
