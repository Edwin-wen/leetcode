// clang-format off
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
// clang-format on

class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        Map<String, Integer> d = new HashMap<>();
        // 将 list2 的餐厅名与下标存入 HashMap
        for (int i = 0; i < list2.length; ++i) {
            d.put(list2[i], i);
        }
        List<String> ans = new ArrayList<>();
        int mi = 1 << 30;
        for (int i = 0; i < list1.length; ++i) {
            if (d.containsKey(list1[i])) {
                int j = d.get(list1[i]);
                if (i + j < mi) {
                    mi = i + j;
                    // 遇到更小的索引和 i + j 时更新 mi 并重置 ans
                    ans.clear();
                    ans.add(list1[i]);
                } else if (i + j == mi) {
                    ans.add(list1[i]);
                // 遇到相等的最小索引和则一并保留
                }
            }
        }
        return ans.toArray(new String[0]);
    }
}
