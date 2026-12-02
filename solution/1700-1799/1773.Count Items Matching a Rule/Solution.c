// clang-format off
// ============================================================================
// 1773. 统计匹配检索规则的物品数量 - 方法一：计数模拟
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