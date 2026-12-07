// ============================================================================
// 3822. 设计订单管理系统 - 方法一：哈希表
// 【算法思路】
// 使用两组哈希结构实现双向索引：其一记录每个 orderId 当前对应的订单类型与价格，支持修改和取消时 O(1) 定位旧属性；其二以 (orderType, price) 为键，维护该类型与价格下所有有效订单的 ID 列表。
// 添加订单时双写；修改价格时先从旧键对应的列表中移除该 orderId，再更新价格并插入新键列表；取消订单时从两处索引同步删除；查询时直接返回对应键的列表。
// 【图示推演】
// 操作序列示意：
//   addOrder(1, 「buy」, 100)  -> orders[1]=(buy,100), t[(buy,100)]=[1]
//   addOrder(2, 「buy」, 100)  -> orders[2]=(buy,100), t[(buy,100)]=[1,2]
//   modifyOrder(1, 105)       -> 从 t[(buy,100)] 移除 1，加入 t[(buy,105)]=[1]
//   cancelOrder(2)            -> 删除 orders[2] 并从 t[(buy,100)] 移除 2
// 【复杂度分析】
// 时间复杂度：addOrder 为 O(1)，getOrdersAtPrice 为 O(1)（或拷贝列表 O(k)），modifyOrder 与 cancelOrder 为 O(k)，其中 k 为同价订单数（总订单数 <= 2000）。
// 空间复杂度：O(m)，其中 m 为有效订单总数。
// ============================================================================

type Key struct {
	orderType string
	price     int
}

type OrderManagementSystem struct {
	orderTypeMap map[int]string
	priceMap     map[int]int
	t            map[Key][]int
}

func Constructor() OrderManagementSystem {
	return OrderManagementSystem{
		orderTypeMap: make(map[int]string),
		priceMap:     make(map[int]int),
		t:            make(map[Key][]int),
	}
}

func (this *OrderManagementSystem) AddOrder(orderId int, orderType string, price int) {
	// 双写订单属性表与 (orderType, price) 反向索引切片
	this.orderTypeMap[orderId] = orderType
	this.priceMap[orderId] = price
	key := Key{orderType, price}
	this.t[key] = append(this.t[key], orderId)
}

func (this *OrderManagementSystem) ModifyOrder(orderId int, newPrice int) {
	orderType := this.orderTypeMap[orderId]
	oldPrice := this.priceMap[orderId]
	this.priceMap[orderId] = newPrice

	oldKey := Key{orderType, oldPrice}
	oldList := this.t[oldKey]
	for i, v := range oldList {
		if v == orderId {
			// 从旧价格对应的订单切片中移除该 orderId
			this.t[oldKey] = append(oldList[:i], oldList[i+1:]...)
			break
		}
	}

	newKey := Key{orderType, newPrice}
	this.t[newKey] = append(this.t[newKey], orderId)
}

func (this *OrderManagementSystem) CancelOrder(orderId int) {
	orderType := this.orderTypeMap[orderId]
	price := this.priceMap[orderId]

	delete(this.orderTypeMap, orderId)
	delete(this.priceMap, orderId)

	key := Key{orderType, price}
	list := this.t[key]
	for i, v := range list {
		if v == orderId {
			// 取消订单时同步从反向索引切片中移除 orderId
			this.t[key] = append(list[:i], list[i+1:]...)
			break
		}
	}
}

func (this *OrderManagementSystem) GetOrdersAtPrice(orderType string, price int) []int {
	key := Key{orderType, price}
	return this.t[key]
}

/**
 * Your OrderManagementSystem object will be instantiated and called as such:
 * obj := Constructor();
 * obj.AddOrder(orderId,orderType,price);
 * obj.ModifyOrder(orderId,newPrice);
 * obj.CancelOrder(orderId);
 * param_4 := obj.GetOrdersAtPrice(orderType,price);
 */
