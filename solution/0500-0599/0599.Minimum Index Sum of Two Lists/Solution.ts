// ============================================================================
// 599. 两个列表的最小索引总和 - 方法一：哈希表
//
// 【算法思路】
// 先用哈希表 d 记录 list2 中每个字符串对应的下标。
// 再遍历 list1 的每个字符串及其下标 i，若其也存在于 d 中且索引和 i + j 小于当前最小值 mi，则更新 mi 并重置答案列表；若等于 mi 则追加到答案列表中。
//
// 【图示推演】
//   list1 = [「Shogun」, 「Tapioca」, 「Burger King」, 「KFC」]
//   list2 = [「KFC」, 「Shogun」, 「Burger King」]  -> d={KFC:0, Shogun:1, Burger King:2}
//   i=0(Shogun): 0+1=1 -> mi=1, ans=[「Shogun」]
//   i=2(Burger King): 2+2=4 (>1);  i=3(KFC): 3+0=3 (>1) => 返回 [「Shogun」]
//
// 【复杂度分析】
// 时间复杂度 O(n1 + n2)，空间复杂度 O(n2)，其中 n1、n2 分别为两个列表的长度（哈希表按平均 O(1) 查找计）。
// ============================================================================

function findRestaurant(list1: string[], list2: string[]): string[] {
    // 用 Map 存储 list2 中各字符串对应的下标
    const d = new Map<string, number>(list2.map((s, i) => [s, i]));
    let mi = Infinity;
    const ans: string[] = [];
    list1.forEach((s, i) => {
        if (d.has(s)) {
            const j = d.get(s)!;
            // 找到更小的索引和时更新 mi 并原地清空重填 ans
            if (i + j < mi) {
                mi = i + j;
                ans.length = 0;
                ans.push(s);
            // 索引和相同时追加到结果数组中
            } else if (i + j === mi) {
                ans.push(s);
            }
        }
    });
    return ans;
}
