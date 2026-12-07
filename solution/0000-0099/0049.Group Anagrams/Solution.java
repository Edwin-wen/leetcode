// clang-format off
// ============================================================================
// 49. 字母异位词分组 - 方法一：哈希表
//
// 【题目描述】
// 给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。
//
// 示例 1:
//
// 输入: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
//
// 输出: [["bat"],["nat","tan"],["ate","eat","tea"]]
//
// 解释：
//
// - 在 strs 中没有字符串可以通过重新排列来形成 "bat"。
//
// - 字符串 "nat" 和 "tan" 是字母异位词，因为它们可以重新排列以形成彼此。
//
// - 字符串 "ate" ，"eat" 和 "tea" 是字母异位词，因为它们可以重新排列以形成彼此。
//
// 示例 2:
//
// 输入: strs = [""]
//
// 输出: [[""]]
//
// 示例 3:
//
// 输入: strs = ["a"]
//
// 输出: [["a"]]
//
// 提示：
//
// - 1 <= strs.length <= 10^4
//
// - 0 <= strs[i].length <= 100
//
// - strs[i] 仅包含小写字母
//
// 【算法思路】
// 字母异位词所含的每个字母种类与频次完全相同，因此将字符串内部按字符字典序排序后，同一组异位词会得到完全相同的规范化字符串。
// 遍历字符串数组，以排序后的字符串作为哈希表键（key），将原字符串追加到对应的列表值（value）中；最后输出哈希表中的所有分组列表。
//
// 【图示推演】
// 以 strs = [「eat」, 「tea」, 「tan」, 「ate」, 「nat」, 「bat」] 为例：
// 「eat」 -> 排序键 「aet」 -> d[「aet」] = [「eat」]
// 「tea」 -> 排序键 「aet」 -> d[「aet」] = [「eat」, 「tea」]
// 「tan」 -> 排序键 「ant」 -> d[「ant」] = [「tan」]
// 其余依次归入：d[「aet」]=[「eat」,「tea」,「ate」], d[「ant」]=[「tan」,「nat」], d[「abt」]=[「bat」]
//
// 【复杂度分析】
// 时间复杂度 O(nk log k)：共 n 个字符串，单个长度至多为 k 的字符串排序需 O(k log k)。
// 空间复杂度 O(nk)：哈希表需要存储全部 n 个字符串及其排序键。
// ============================================================================
// clang-format on

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> d = new HashMap<>();
        for (String s : strs) {
            char[] t = s.toCharArray();
            // 对字符数组排序生成异位词的统一标识键
            Arrays.sort(t);
            String k = String.valueOf(t);
            // 若键不存在则新建列表，并将当前原串加入对应分组
            d.computeIfAbsent(k, key -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(d.values());
    }
}