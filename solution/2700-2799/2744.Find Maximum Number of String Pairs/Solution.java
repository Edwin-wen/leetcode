// clang-format off
// ============================================================================
// 2744. 最大字符串配对数目 - 方法一：哈希表
//
// 【算法思路】
// 数组中所有字符串互不相同且长度均为 2，只需一次遍历并用哈希表 cnt 记录已出现过的字符串（或将其两个字母压缩为整数 a << 5 | b）。
// 遍历到当前字符串 w 时，查询其反转串在哈希表中的出现次数并累加到答案中，再将 w 存入哈希表。
//
// 【图示推演】
// 以 words = [「cd」, 「ac」, 「dc」, 「ca」, 「zz」] 为例：
//   「cd」: 反转「dc」未出现 -> cnt 记录「cd」
//   「ac」: 反转「ca」未出现 -> cnt 记录「ac」
//   「dc」: 反转「cd」已出现 -> ans += 1 (=1)
//   「ca」: 反转「ac」已出现 -> ans += 1 (=2)
//   「zz」: 反转「zz」未出现 -> 最终 ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串数组长度。
// 空间复杂度：O(n)，哈希表存储已遍历字符串。
// ============================================================================
// clang-format on

class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        Map<Integer, Integer> cnt = new HashMap<>();
        int ans = 0;
        for (var w : words) {
            int a = w.charAt(0) - 'a', b = w.charAt(1) - 'a';
            // 查询当前字符串反转编码 (b << 5 | a) 是否已出现并累加
            ans += cnt.getOrDefault(b << 5 | a, 0);
            // 将当前字符串编码 (a << 5 | b) 记入哈希表
            cnt.merge(a << 5 | b, 1, Integer::sum);
        }
        return ans;
    }
}