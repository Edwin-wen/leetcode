// clang-format off
// ============================================================================
// 1418. 点菜展示表 - 方法一：哈希表 + 排序
// 【题目描述】
// 给你一个数组 orders，表示客户在餐厅中完成的订单，确切地说， orders[i]=[customerName_i,tableNumber_i,foodItem_i] ，其中 customerName_i 是客户的姓名，tableNumber_i 是客户所在餐桌的桌号，而 foodItem_i 是客户点的餐品名称。
//
// 请你返回该餐厅的 点菜展示表 。在这张表中，表中第一行为标题，其第一列为餐桌桌号 “Table” ，后面每一列都是按字母顺序排列的餐品名称。接下来每一行中的项则表示每张餐桌订购的相应餐品数量，第一列应当填对应的桌号，后面依次填写下单的餐品数量。
//
// 注意：客户姓名不是点菜展示表的一部分。此外，表中的数据行应该按餐桌桌号升序排列。
//
// 示例 1：
//
// 输入：orders = [["David","3","Ceviche"],["Corina","10","Beef Burrito"],["David","3","Fried Chicken"],["Carla","5","Water"],["Carla","5","Ceviche"],["Rous","3","Ceviche"]]
// 输出：[["Table","Beef Burrito","Ceviche","Fried Chicken","Water"],["3","0","2","1","0"],["5","0","1","0","1"],["10","1","0","0","0"]]
// 解释：
// 点菜展示表如下所示：
// Table,Beef Burrito,Ceviche,Fried Chicken,Water
// 3 ,0 ,2 ,1 ,0
// 5 ,0 ,1 ,0 ,1
// 10 ,1 ,0 ,0 ,0
// 对于餐桌 3：David 点了 "Ceviche" 和 "Fried Chicken"，而 Rous 点了 "Ceviche"
// 而餐桌 5：Carla 点了 "Water" 和 "Ceviche"
// 餐桌 10：Corina 点了 "Beef Burrito"
//
// 示例 2：
//
// 输入：orders = [["James","12","Fried Chicken"],["Ratesh","12","Fried Chicken"],["Amadeus","12","Fried Chicken"],["Adam","1","Canadian Waffles"],["Brianna","1","Canadian Waffles"]]
// 输出：[["Table","Canadian Waffles","Fried Chicken"],["1","2","0"],["12","0","3"]]
// 解释：
// 对于餐桌 1：Adam 和 Brianna 都点了 "Canadian Waffles"
// 而餐桌 12：James, Ratesh 和 Amadeus 都点了 "Fried Chicken"
//
// 示例 3：
//
// 输入：orders = [["Laura","2","Bean Burrito"],["Jhon","2","Beef Burrito"],["Melissa","2","Soda"]]
// 输出：[["Table","Bean Burrito","Beef Burrito","Soda"],["2","1","1","1"]]
//
// 提示：
//
// - 1 <= orders.length <= 5 * 10^4
//
// - orders[i].length == 3
//
// - 1 <= customerName_i.length, foodItem_i.length <= 20
//
// - customerName_i 和 foodItem_i 由大小写英文字母及空格字符 ' ' 组成。
//
// - tableNumber_i 是 1 到 500 范围内的整数。
//
// 【算法思路】
// 遍历订单数组 orders，忽略客户姓名，用集合 items 收集所有出现过的餐品名称，并用映射 tables 按整型桌号聚合每桌点过的餐品（或直接统计每桌各餐品的数量）。
// 将所有餐品名按字典序排序得到表头 [Table, item1, item2, ...]；将所有桌号按数值升序排列。
// 按桌号从小到大依次生成每一行：第一列为桌号字符串，后续各列按排序后的餐品顺序填入该桌对应餐品的点单数量（未点则填 0）。
// 【图示推演】
// orders = [(3, Ceviche), (10, Beef Burrito), (3, Fried Chicken), (5, Water), (5, Ceviche), (3, Ceviche)]
// 菜品排序: [Beef Burrito, Ceviche, Fried Chicken, Water]
// 桌号排序: [3, 5, 10]
// 表头: [Table, Beef Burrito, Ceviche, Fried Chicken, Water]
// 行 3: [3, 0, 2, 1, 0]; 行 5: [5, 0, 1, 0, 1]; 行 10: [10, 1, 0, 0, 0]
// 【复杂度分析】
// 时间复杂度：O(n + m log m + k log k + m * k)，其中 n 为订单数，m 为菜品种类数，k 为餐桌数。
// 空间复杂度：O(n + m + k)，用于存储餐品集合、每桌点单统计及结果表。
// ============================================================================
// clang-format on

class Solution {
    public List<List<String>> displayTable(List<List<String>> orders) {
        TreeMap<Integer, List<String>> tables = new TreeMap<>();
        Set<String> items = new HashSet<>();
        for (List<String> o : orders) {
            int table = Integer.parseInt(o.get(1));
            String foodItem = o.get(2);
            // 使用 TreeMap 按桌号升序收集每桌点单，并用 Set 去重菜品
            tables.computeIfAbsent(table, k -> new ArrayList<>()).add(foodItem);
            items.add(foodItem);
        }
        List<String> sortedItems = new ArrayList<>(items);
        Collections.sort(sortedItems);
        List<List<String>> ans = new ArrayList<>();
        List<String> header = new ArrayList<>();
        header.add("Table");
        // 对菜品名排序并组装表头行
        header.addAll(sortedItems);
        ans.add(header);
        for (Map.Entry<Integer, List<String>> entry : tables.entrySet()) {
            Map<String, Integer> cnt = new HashMap<>();
            for (String item : entry.getValue()) {
                cnt.merge(item, 1, Integer::sum);
            }
            List<String> row = new ArrayList<>();
            row.add(String.valueOf(entry.getKey()));
            for (String item : sortedItems) {
                // 统计当前桌各菜品份数，按有序表头依次输出
                row.add(String.valueOf(cnt.getOrDefault(item, 0)));
            }
            ans.add(row);
        }
        return ans;
    }
}
