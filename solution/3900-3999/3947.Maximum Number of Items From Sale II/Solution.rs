// ============================================================================
// 3947. 购买最多物品数目 II - 方法一：贪心
//
// 【算法思路】
// 每购买 1 件因子为 f 的物品，最多可免费获得 1 件因子是 f 的倍数且非自身的物品，且每种有序对最多使用一次。通过倍数枚举预处理 divCount[f]，可知该物品最多可触发 gain = divCount[f] - 1 次「买一送一」。
// 买一送一花 price 得 2 件物品，只有当 price < 2 * minPrice 时才比直接买 2 件最便宜物品更划算。按 price 升序贪心购买这些高性价比的买一送一额度，一旦当前额度买不满（余额不足）即停止，将剩余预算全部购买单价为 minPrice 的物品。
//
// 【图示推演】
// 示例：items = [[1,6], [2,4], [3,5]], budget = 19, minPrice = 4, limit = 8
// 倍数统计：divCount[1]=3(gain=2), divCount[2]=1(gain=0), divCount[3]=1(gain=0)
// 按单价排序：[(4,0), (5,0), (6,2)]
//   (6,2): price=6 < 8, 买 2 件花 12 得 4 件, rem = 7
// 剩余预算 7 买单价 4 的物品：floor(7/4) = 1 件 => 总计 4 + 1 = 5
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，倍数枚举由调和级数知为 O(n log n)，排序为 O(n log n)。
// 空间复杂度：O(n)，用于存储频次数组、倍数计数数组与排序列表。
// ============================================================================

impl Solution {
    pub fn maximum_sale_items(items: Vec<Vec<i32>>, budget: i32) -> i32 {
        let n = items.len();
        let mut freq = vec![0i64; n + 1];
        let mut min_price = i64::MAX;
        for item in &items {
            let factor = item[0] as usize;
            let price = item[1] as i64;
            freq[factor] += 1;
            min_price = min_price.min(price);
        }

        let mut div_count = vec![0i64; n + 1];
        for f in 1..=n {
            if freq[f] == 0 {
                continue;
            }
            // 按步长 f 枚举倍数统计可整除物品数
            for m in (f..=n).step_by(f) {
                div_count[f] += freq[m];
            }
        }

        let mut sorted_items: Vec<(i64, i64)> = items
            .iter()
            .map(|item| (item[1] as i64, div_count[item[0] as usize] - 1))
            .collect();
        sorted_items.sort_unstable();

        let mut ans = 0i64;
        let mut rem = budget as i64;
        let limit = 2 * min_price;
        for (price, gain) in sorted_items {
            // 单价达到 2 * min_price 后结束买一送一贪心
            if price >= limit {
                break;
            }
            if gain <= 0 {
                continue;
            }
            // 买满当前赠送额度或耗尽对应预算
            let can_buy = gain.min(rem / price);
            ans += can_buy * 2;
            rem -= can_buy * price;
            if can_buy < gain {
                break;
            }
        }
        // 剩余预算全部用于购买最便宜单价物品
        ans += rem / min_price;
        ans as i32
    }
}
