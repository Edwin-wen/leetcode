// clang-format off
// ============================================================================
// 1773. 统计匹配检索规则的物品数量 - 方法一：计数模拟
//
// 【题目描述】
// 给你一个数组 items ，其中 items[i] = [type_i, color_i, name_i] ，描述第 i 件物品的类型、颜色以及名称。
//
// 另给你一条由两个字符串 ruleKey 和 ruleValue 表示的检索规则。
//
// 如果第 i 件物品能满足下述条件之一，则认为该物品与给定的检索规则 匹配 ：
//
// - ruleKey == "type" 且 ruleValue == type_i 。
//
// - ruleKey == "color" 且 ruleValue == color_i 。
//
// - ruleKey == "name" 且 ruleValue == name_i 。
//
// 统计并返回 匹配检索规则的物品数量 。
//
// 示例 1：
//
// 输入：items = [["phone","blue","pixel"],["computer","silver","lenovo"],["phone","gold","iphone"]], ruleKey = "color", ruleValue = "silver"
// 输出：1
// 解释：只有一件物品匹配检索规则，这件物品是 ["computer","silver","lenovo"] 。
//
// 示例 2：
//
// 输入：items = [["phone","blue","pixel"],["computer","silver","phone"],["phone","gold","iphone"]], ruleKey = "type", ruleValue = "phone"
// 输出：2
// 解释：只有两件物品匹配检索规则，这两件物品分别是 ["phone","blue","pixel"] 和 ["phone","gold","iphone"] 。注意，["computer","silver","phone"] 未匹配检索规则。
//
// 提示：
//
// - 1
//
// - 1
//
// - ruleKey 等于 "type"、"color" 或 "name"
//
// - 所有字符串仅由小写字母组成
//
// 【算法思路】
// ruleKey 只有 「type」、「color」、「name」 三种可能，分别对应每个物品三元组的下标 0、1、2，且三者首字母互不相同。
// 先将 ruleKey 映射为目标下标 k，再一次遍历 items 统计满足 items[i][k] == ruleValue 的物品数量即可。
//
// 【图示推演】
// 以 items = [[「phone」,「blue」,「pixel」], [「computer」,「silver」,「lenovo」]]，ruleKey = 「color」, ruleValue = 「silver」 为例：
//   ruleKey = 「color」 -> 映射到下标 k = 1
//   物品 0: items[0][1] = 「blue」   != 「silver」 -> 跳过
//   物品 1: items[1][1] = 「silver」 == 「silver」 -> 计数 +1
//   返回总计 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为物品总数。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

int countMatches(char*** items, int itemsSize, int* itemsColSize, char* ruleKey, char* ruleValue) {
    // 将检索键 ruleKey 映射到物品三元组对应的下标 0/1/2
    int k = strcmp(ruleKey, "type") == 0 ? 0 : strcmp(ruleKey, "color") == 0 ? 1
                                                                             : 2;
    int res = 0;
    for (int i = 0; i < itemsSize; i++) {
        // 逐一比对第 k 个属性是否与 ruleValue 相等并计数
        if (strcmp(items[i][k], ruleValue) == 0) {
            res++;
        }
    }
    return res;
}