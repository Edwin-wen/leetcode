// clang-format off
// ============================================================================
// 451. 根据字符出现频率排序 - 方法一：哈希表 + 排序
//
// 【算法思路】
// 先使用哈希表 cnt 统计字符串 s 中每个不同字符出现的次数。
// 提取所有出现过的字符（或键值对），按照它们在 cnt 中记录的出现频次降序排序；由于字符集大小 k 远小于字符串长度 n，对不同字符排序非常高效。
// 按排序后的顺序将每个字符重复其出现次数次，拼接成最终结果字符串。
//
// 【图示推演】
// 以 s = 「tree」 为例：
// 1) 频次统计: {「t」: 1, 「r」: 1, 「e」: 2}
// 2) 按频次降序排列字符: [「e」(2), 「t」(1), 「r」(1)]
// 3) 重复拼接: 「e」*2 + 「t」*1 + 「r」*1 -> 「eetr」（或「eert」）
//
// 【复杂度分析】
// 时间复杂度：O(n + k log k)，其中 n 为字符串长度，k 为不同字符种数（本题至多 62 种）。
// 空间复杂度：O(n + k)，哈希表占用 O(k) 空间，构造结果字符串需要 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> cnt = new HashMap<>(52);
        // 统计各字符出现频次（大小写字母共 52 种，附带数字）
        for (int i = 0; i < s.length(); ++i) {
            cnt.merge(s.charAt(i), 1, Integer::sum);
        }
        List<Character> cs = new ArrayList<>(cnt.keySet());
        // 将不同字符按出现次数降序排列
        cs.sort((a, b) -> cnt.get(b) - cnt.get(a));
        StringBuilder ans = new StringBuilder();
        for (char c : cs) {
            // 依次将字符按其频次写入 StringBuilder
            for (int v = cnt.get(c); v > 0; --v) {
                ans.append(c);
            }
        }
        return ans.toString();
    }
}