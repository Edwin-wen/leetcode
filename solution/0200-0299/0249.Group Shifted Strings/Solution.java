// clang-format off
// ============================================================================
// 249. 移位字符串分组 - 方法一：规范化基准串 + 哈希表
//
// 【算法思路】
// 属于同一无限移位序列的字符串长度相等，且相邻字符在字母表上的循环差值序列完全相同。
// 将每个字符串 s 整体左移 diff = s[0] - 'a' 步，使其首字符对齐到 'a'（若字符小于 'a' 则加 26 循环回绕），即可得到该移位等价类的唯一规范表示 t。
// 以规范串 t 为键存入哈希表，将原始字符串 s 追加到对应分组列表，最终返回哈希表全部值列表。
//
// 【图示推演】
// 以 strings = [「abc」, 「bcd」, 「az」, 「ba」] 为例：
//   「abc」: diff='a'-'a'=0 -> 规范键 「abc」
//   「bcd」: diff='b'-'a'=1 -> 整体左移1 -> 规范键 「abc」
//   「az」 : diff='a'-'a'=0 -> 规范键 「az」
//   「ba」 : diff='b'-'a'=1 -> 'b'-1='a', 'a'-1+26='z' -> 规范键 「az」
// 最终分组：[「abc」, 「bcd」] 与 [「az」, 「ba」]
//
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为所有字符串的长度之和，每个字符仅处理一次。
// 空间复杂度：O(L)，哈希表存储所有字符串及其规范键。
// ============================================================================
// clang-format on

class Solution {
    public List<List<String>> groupStrings(String[] strings) {
        Map<String, List<String>> g = new HashMap<>();
        for (var s : strings) {
            char[] t = s.toCharArray();
            // 获取首字符相对 'a' 的偏移量 diff
            int diff = t[0] - 'a';
            for (int i = 0; i < t.length; ++i) {
                t[i] = (char) (t[i] - diff);
                // 若减去偏移量后小于 'a'，则加 26 回绕至字母表末尾
                if (t[i] < 'a') {
                    t[i] += 26;
                }
            }
            // 按规范化基准串分组收集原字符串
            g.computeIfAbsent(new String(t), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(g.values());
    }
}