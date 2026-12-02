// clang-format off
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
// ============================================================================
// clang-format on

class Cashier {
    private int i;
    private int n;
    private int discount;
    private Map<Integer, Integer> d;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.i = 0;
        this.n = n;
        this.discount = discount;
        this.d = new HashMap<>();
        for (int j = 0; j < products.length; j++) {
            // 记录每个商品编号对应的单价
            this.d.put(products[j], prices[j]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        // 更新顾客计数并取模判断是否满 n 位
        this.i = (this.i + 1) % this.n;
        double x = 0;
        for (int j = 0; j < product.length; j++) {
            x += this.d.get(product[j]) * amount[j];
        }
        if (this.i == 0) {
            // 满 n 位顾客时应用整单折扣
            return x - (this.discount * x) / 100.0;
        }
        return x;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */