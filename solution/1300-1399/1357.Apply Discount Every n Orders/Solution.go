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

type Cashier struct {
	i        int
	n        int
	discount int
	d        map[int]int
}

func Constructor(n int, discount int, products []int, prices []int) Cashier {
	d := make(map[int]int)
	for i := 0; i < len(products); i++ {
		// 建立商品编号到单价的映射表
		d[products[i]] = prices[i]
	}
	return Cashier{i: 0, n: n, discount: discount, d: d}
}

func (this *Cashier) GetBill(product []int, amount []int) float64 {
	// 顾客计数加一并对 n 取模
	this.i = (this.i + 1) % this.n
	x := 0
	for i := 0; i < len(product); i++ {
		x += this.d[product[i]] * amount[i]
	}
	if this.i == 0 {
		// 计数归零时按折扣比例减免账单
		return float64(x) - float64(this.discount)*float64(x)/100.0
	}
	return float64(x)
}

/**
 * Your Cashier object will be instantiated and called as such:
 * obj := Constructor(n, discount, products, prices);
 * param_1 := obj.GetBill(product,amount);
 */
