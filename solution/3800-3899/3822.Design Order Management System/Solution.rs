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

use std::collections::HashMap;

struct OrderManagementSystem {
    orders: HashMap<i32, (String, i32)>,
    t: HashMap<(String, i32), Vec<i32>>,
}

impl OrderManagementSystem {
    fn new() -> Self {
        Self {
            orders: HashMap::new(),
            t: HashMap::new(),
        }
    }

    fn add_order(&mut self, order_id: i32, order_type: String, price: i32) {
        // 双写订单属性哈希表与 (order_type, price) 反向索引向量
        self.orders.insert(order_id, (order_type.clone(), price));
        self.t
            .entry((order_type, price))
            .or_insert_with(Vec::new)
            .push(order_id);
    }

    fn modify_order(&mut self, order_id: i32, new_price: i32) {
        if let Some((order_type, old_price)) = self.orders.get(&order_id).cloned() {
            self.orders
                .insert(order_id, (order_type.clone(), new_price));

            if let Some(v) = self.t.get_mut(&(order_type.clone(), old_price)) {
                // 在旧价格对应的向量中定位并移除 order_id
                if let Some(pos) = v.iter().position(|&x| x == order_id) {
                    v.remove(pos);
                }
            }

            self.t
                .entry((order_type, new_price))
                .or_insert_with(Vec::new)
                .push(order_id);
        }
    }

    fn cancel_order(&mut self, order_id: i32) {
        if let Some((order_type, price)) = self.orders.remove(&order_id) {
            if let Some(v) = self.t.get_mut(&(order_type, price)) {
                // 取消订单时同步从反向索引向量中移除 order_id
                if let Some(pos) = v.iter().position(|&x| x == order_id) {
                    v.remove(pos);
                }
            }
        }
    }

    fn get_orders_at_price(&self, order_type: String, price: i32) -> Vec<i32> {
        self.t
            .get(&(order_type, price))
            .cloned()
            .unwrap_or_default()
    }
}

/*
 * Your OrderManagementSystem object will be instantiated and called as such:
 * let obj = OrderManagementSystem::new();
 * obj.add_order(orderId, orderType, price);
 * obj.modify_order(orderId, newPrice);
 * obj.cancel_order(orderId);
 * let ret_4: Vec<i32> = obj.get_orders_at_price(orderType, price);
 */
