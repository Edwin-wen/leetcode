// ============================================================================
// 1357. 每隔 n 个顾客打折 - 方法一：哈希表 + 模拟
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
