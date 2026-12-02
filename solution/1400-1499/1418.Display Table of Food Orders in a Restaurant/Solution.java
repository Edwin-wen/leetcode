// clang-format off
// ============================================================================
// 1418. 点菜展示表 - 方法一：哈希表 + 排序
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
