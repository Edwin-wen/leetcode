// clang-format off
// ============================================================================
// 599. 两个列表的最小索引总和 - 方法一：哈希表
//
// 【题目描述】
// 给定两个字符串数组 list1 和 list2，找到 索引和最小的公共字符串。
//
// 公共字符串 是同时出现在 list1 和 list2 中的字符串。
//
// 具有 最小索引和的公共字符串 是指，如果它在 list1[i] 和 list2[j] 中出现，那么 i + j 应该是所有其他 公共字符串 中的最小值。
//
// 返回所有 具有最小索引和的公共字符串。以 任何顺序 返回答案。
//
// 示例 1:
//
// 输入: list1 = ["Shogun", "Tapioca Express", "Burger King", "KFC"]，list2 = ["Piatti", "The Grill at Torrey Pines", "Hungry Hunter Steakhouse", "Shogun"]
// 输出: ["Shogun"]
// 解释: 唯一的公共字符串是 “Shogun”。
//
// 示例 2:
//
// 输入:list1 = ["Shogun", "Tapioca Express", "Burger King", "KFC"]，list2 = ["KFC", "Shogun", "Burger King"]
// 输出: ["Shogun"]
// 解释: 具有最小索引和的公共字符串是 “Shogun”，它有最小的索引和 = (0 + 1) = 1。
//
// 示例 3：
//
// 输入：list1 = ["happy","sad","good"], list2 = ["sad","happy","good"]
// 输出：["sad","happy"]
// 解释：有三个公共字符串：
// "happy" 索引和 = (0 + 1) = 1.
// "sad" 索引和 = (1 + 0) = 1.
// "good" 索引和 = (2 + 2) = 4.
// 最小索引和的字符串是 "sad" 和 "happy"。
//
// 提示:
//
// - 1 <= list1.length, list2.length <= 1000
//
// - 1 <= list1[i].length, list2[i].length <= 30
//
// - list1[i] 和 list2[i] 由空格 ' ' 和英文字母组成。
//
// - list1 的所有字符串都是 唯一 的。
//
// - list2 中的所有字符串都是 唯一 的。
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
