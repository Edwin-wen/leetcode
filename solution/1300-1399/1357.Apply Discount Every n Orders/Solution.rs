// ============================================================================
// 1357. 每隔 n 个顾客打折 - 方法一：哈希表 + 模拟
// 【题目描述】
// 超市里正在举行打折活动，每隔 n 个顾客会得到 discount 的折扣。
//
// 超市里有一些商品，第 i 种商品为 products[i] 且每件单品的价格为 prices[i] 。
//
// 结账系统会统计顾客的数目，每隔 n 个顾客结账时，该顾客的账单都会打折，折扣为 discount （也就是如果原本账单为 x ，那么实际金额会变成 x - (discount * x) / 100 ），然后系统会重新开始计数。
//
// 顾客会购买一些商品， product[i] 是顾客购买的第 i 种商品， amount[i] 是对应的购买该种商品的数目。
//
// 请你实现 Cashier 类：
//
// - Cashier(int n, int discount, int[] products, int[] prices) 初始化实例对象，参数分别为打折频率 n ，折扣大小 discount ，超市里的商品列表 products 和它们的价格 prices 。
//
// - double getBill(int[] product, int[] amount) 返回账单的实际金额（如果有打折，请返回打折后的结果）。返回结果与标准答案误差在 10^-5 以内都视为正确结果。
//
// 示例 1：
//
// 输入
// ["Cashier","getBill","getBill","getBill","getBill","getBill","getBill","getBill"]
// [[3,50,[1,2,3,4,5,6,7],[100,200,300,400,300,200,100]],[[1,2],[1,2]],[[3,7],[10,10]],[[1,2,3,4,5,6,7],[1,1,1,1,1,1,1]],[[4],[10]],[[7,3],[10,10]],[[7,5,3,1,6,4,2],[10,10,10,9,9,9,7]],[[2,3,5],[5,3,2]]]
// 输出
// [null,500.0,4000.0,800.0,4000.0,4000.0,7350.0,2500.0]
// 解释
// Cashier cashier = new Cashier(3,50,[1,2,3,4,5,6,7],[100,200,300,400,300,200,100]);
// cashier.getBill([1,2],[1,2]); // 返回 500.0, 账单金额为 = 1 * 100 + 2 * 200 = 500.
// cashier.getBill([3,7],[10,10]); // 返回 4000.0
// cashier.getBill([1,2,3,4,5,6,7],[1,1,1,1,1,1,1]); // 返回 800.0 ，账单原本为 1600.0 ，但由于该顾客是第三位顾客，他将得到 50% 的折扣，所以实际金额为 1600 - 1600 * (50 / 100) = 800 。
// cashier.getBill([4],[10]); // 返回 4000.0
// cashier.getBill([7,3],[10,10]); // 返回 4000.0
// cashier.getBill([7,5,3,1,6,4,2],[10,10,10,9,9,9,7]); // 返回 7350.0 ，账单原本为 14700.0 ，但由于系统计数再次达到三，该顾客将得到 50% 的折扣，实际金额为 7350.0 。
// cashier.getBill([2,3,5],[5,3,2]); // 返回 2500.0
//
// 提示：
//
// - 1 <= n <= 10^4
//
// - 0 <= discount <= 100
//
// - 1 <= products.length <= 200
//
// - 1 <= products[i] <= 200
//
// - products 列表中 不会 有重复的元素。
//
// - prices.length == products.length
//
// - 1 <= prices[i] <= 1000
//
// - 1 <= product.length <= products.length
//
// - product[i] 在 products 出现过。
//
// - amount.length == product.length
//
// - 1 <= amount[i] <= 1000
//
// - 最多有 1000 次对 getBill 函数的调用。
//
// - 返回结果与标准答案误差在 10^-5 以内都视为正确结果。
//
// 【算法思路】
// 初始化时用哈希表 d 建立商品编号到单价的映射，并维护顾客计数器 i（初始为 0）。
// 每次调用 getBill 时，将计数器更新为 (i + 1) % n，累加本次购买各商品总价 x；若 i == 0 说明恰为第 n 位顾客，按公式 x - discount * x / 100 打折返回。
// 【图示推演】
// n=3, discount=50, d={1:100, 2:200}
// 顾客1: i=1, 买 [1,2]x[1,2] -> x=500, i!=0 -> 返回 500.0
// 顾客2: i=2, i!=0 -> 原价返回
// 顾客3: i=(2+1)%3=0 -> 触发 50% 折扣，返回 x * 0.5
// 【复杂度分析】
// 时间复杂度：初始化 O(k)，每次 getBill O(m)；空间复杂度：O(k)，其中 k 为商品种类数，m 为单次购买商品种类数。
//
// 【语言实现说明】
// 使用 Cell<i32> 实现内部可变性，以便在 &self 方法中更新顾客计数器。
// ============================================================================

use std::cell::Cell;
use std::collections::HashMap;

struct Cashier {
    i: Cell<i32>,
    n: i32,
    discount: i32,
    d: HashMap<i32, i32>,
}

impl Cashier {
    fn new(n: i32, discount: i32, products: Vec<i32>, prices: Vec<i32>) -> Self {
        let mut d = HashMap::new();
        for i in 0..products.len() {
            // 构建商品编号到单价的哈希表
            d.insert(products[i], prices[i]);
        }
        Cashier {
            i: Cell::new(0),
            n,
            discount,
            d,
        }
    }

    fn get_bill(&self, product: Vec<i32>, amount: Vec<i32>) -> f64 {
        let mut x = 0i64;
        let mut i = self.i.get();
        // 通过 Cell 更新顾客计数并取模
        i = (i + 1) % self.n;
        self.i.set(i);

        for j in 0..product.len() {
            x += (self.d[&product[j]] as i64) * (amount[j] as i64);
        }

        if i == 0 {
            // 第 n 位顾客按折扣公式计算折后金额
            return x as f64 - (self.discount as f64) * (x as f64) / 100.0;
        }
        x as f64
    }
}

// Your Cashier object will be instantiated and called as such:
// let obj = Cashier::new(n, discount, products, prices);
// let ret_1: f64 = obj.get_bill(product, amount);
