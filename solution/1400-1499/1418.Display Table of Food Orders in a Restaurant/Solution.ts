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

function displayTable(orders: string[][]): string[][] {
    const tables: Record<number, Record<string, number>> = {};
    const items: Set<string> = new Set();
    for (const [_, table, foodItem] of orders) {
        const t = +table;
        if (!tables[t]) {
            tables[t] = {};
        }
        if (!tables[t][foodItem]) {
            tables[t][foodItem] = 0;
        }
        // 按桌号累计各菜品点单份数，并记录所有菜品
        tables[t][foodItem]++;
        items.add(foodItem);
    }
    // 菜品按字典序排序，桌号按数值升序排序
    const sortedItems = Array.from(items).sort();
    const ans: string[][] = [];
    const header: string[] = ['Table', ...sortedItems];
    ans.push(header);
    const sortedTableNumbers = Object.keys(tables)
        .map(Number)
        .sort((a, b) => a - b);
    for (const table of sortedTableNumbers) {
        const row: string[] = [table.toString()];
        for (const item of sortedItems) {
            // 按有序菜品列表依次填入当前桌的菜品数量
            row.push((tables[table][item] || 0).toString());
        }
        ans.push(row);
    }
    return ans;
}
