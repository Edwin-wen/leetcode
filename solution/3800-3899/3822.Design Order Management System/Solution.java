// clang-format off
// ============================================================================
// 3822. 设计订单管理系统 - 方法一：哈希表
// 【题目描述】
// 请设计一个简单的交易平台订单管理系统。
//
// 每个订单都有一个关联的 orderId，一个 orderType（"buy" 或 "sell"）和一个 price。
//
// 订单除非被取消，否则被视为 有效。
//
// 实现 OrderManagementSystem 类：
//
// - OrderManagementSystem()：初始化订单管理系统。
//
// - void addOrder(int orderId, string orderType, int price)：添加一个具有给定属性的新 有效 订单。保证 orderId 互不相同。
//
// - void modifyOrder(int orderId, int newPrice)：修改现有订单的 价格。保证 该订单存在且有效。
//
// - void cancelOrder(int orderId)：取消一个现有的订单。保证 该订单存在且有效。
//
// - vector<int> getOrdersAtPrice(string orderType, int price)：返回所有匹配给定 orderType 和 price 的 有效 订单的 orderId。如果不存在此类订单，则返回空列表。
//
// 注意：可以按任意顺序返回 orderId。
//
// 示例 1：
//
// 输入：
//
// ["OrderManagementSystem", "addOrder", "addOrder", "addOrder", "getOrdersAtPrice", "modifyOrder", "modifyOrder", "getOrdersAtPrice", "cancelOrder", "cancelOrder", "getOrdersAtPrice"]
//
// [[], [1, "buy", 1], [2, "buy", 1], [3, "sell", 2], ["buy", 1], [1, 3], [2, 1], ["buy", 1], [3], [2], ["buy", 1]]
//
// 输出：
//
// [null, null, null, null, [2, 1], null, null, [2], null, null, []]
//
// 解释：
//
// OrderManagementSystem orderManagementSystem = new OrderManagementSystem();
//
// orderManagementSystem.addOrder(1, "buy", 1); // 一个 ID 为 1 的买入订单以价格 1 添加。
//
// orderManagementSystem.addOrder(2, "buy", 1); // 一个 ID 为 2 的买入订单以价格 1 添加。
//
// orderManagementSystem.addOrder(3, "sell", 2); // 一个 ID 为 3 的买入订单以价格 2 添加。
//
// orderManagementSystem.getOrdersAtPrice("buy", 1); // 两个买入订单（ID 1 和 2）在价格 1 是有效的，所以结果是 [2, 1]。
//
// orderManagementSystem.modifyOrder(1, 3); // 更新订单 1：价格变为 3。
//
// orderManagementSystem.modifyOrder(2, 1); // 更新订单 2，但价格依然是 1。
//
// orderManagementSystem.getOrdersAtPrice("buy", 1); // 在价格 1 只有订单 2 还有效，所以结果是 [2]。
//
// orderManagementSystem.cancelOrder(3); // ID为 3 的卖出订单已被取消并从有效订单中移除。
//
// orderManagementSystem.cancelOrder(2); // ID为 2 的卖出订单已被取消并从有效订单中移除。
//
// orderManagementSystem.getOrdersAtPrice("buy", 1); // 在价格 1 没有剩余的有效订单，所以结果是 []。
//
// 提示：
//
// - 1 <= orderId <= 2000
//
// - orderId 在所有订单中是 互不相同 的。
//
// - orderType 是 "buy" 或 "sell"。
//
// - 1 <= price <= 10^9
//
// - 调用 addOrder，modifyOrder，cancelOrder 和 getOrdersAtPrice 的总次数不超过 2000。
//
// - 对于 modifyOrder 或 cancelOrder，指定的 orderId 保证 存在且有效。
//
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
// clang-format on

class OrderManagementSystem {

    private record Key(String orderType, int price) {
    }

    private final Map<Integer, String> orderTypeMap;
    private final Map<Integer, Integer> priceMap;
    private final Map<Key, List<Integer>> t;

    public OrderManagementSystem() {
        orderTypeMap = new HashMap<>();
        priceMap = new HashMap<>();
        t = new HashMap<>();
    }

    public void addOrder(int orderId, String orderType, int price) {
        // 双写订单属性表与 (orderType, price) 反向索引列表
        orderTypeMap.put(orderId, orderType);
        priceMap.put(orderId, price);
        var key = new Key(orderType, price);
        t.computeIfAbsent(key, _ -> new ArrayList<>()).add(orderId);
    }

    public void modifyOrder(int orderId, int newPrice) {
        var orderType = orderTypeMap.get(orderId);
        var oldPrice = priceMap.get(orderId);
        priceMap.put(orderId, newPrice);
        t.get(new Key(orderType, oldPrice)).remove((Integer) orderId);
        t.computeIfAbsent(new Key(orderType, newPrice), _ -> new ArrayList<>()).add(orderId);
    // 按值移除旧价格列表中的 orderId（强转为 Integer 避免按索引删除）
    }

    public void cancelOrder(int orderId) {
        var orderType = orderTypeMap.remove(orderId);
        var price = priceMap.remove(orderId);
        // 取消订单时同步从反向索引列表中按值移除 orderId
        t.get(new Key(orderType, price)).remove((Integer) orderId);
    }

    public int[] getOrdersAtPrice(String orderType, int price) {
        var list = t.getOrDefault(new Key(orderType, price), List.of());
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}

/**
 * Your OrderManagementSystem object will be instantiated and called as such:
 * OrderManagementSystem obj = new OrderManagementSystem();
 * obj.addOrder(orderId,orderType,price);
 * obj.modifyOrder(orderId,newPrice);
 * obj.cancelOrder(orderId);
 * int[] param_4 = obj.getOrdersAtPrice(orderType,price);
 */
