// clang-format off
// ============================================================================
// 49. 字母异位词分组 - 方法二：计数
//
// 【算法思路】
// 题设字符串仅由 26 个小写英文字母组成，无需对每个字符串执行 O(k log k) 的排序。
// 统计每个字符串中 a~z 出现的次数，构造长度为 26 的频次数组（或将其序列化为唯一编码串）作为哈希表的键，将同一频次特征的原字符串归入同一列表。
//
// 【图示推演】
// 以 strs = [「eat」, 「tea」, 「bat」] 为例（记录 a~z 频次）：
// 「eat」 -> a:1, e:1, t:1 -> 键「a1e1t1」（或 26 维计数元组）-> 分组 [「eat」]
// 「tea」 -> a:1, e:1, t:1 -> 同键「a1e1t1」 -> 并入分组 [「eat」, 「tea」]
// 「bat」 -> a:1, b:1, t:1 -> 键「a1b1t1」 -> 分组 [「bat」]
//
// 【复杂度分析】
// 时间复杂度 O(n(k + C))：每个字符串线性统计字符频次 O(k)，生成键值与哈希 O(C)，其中字符集大小 C = 26。
// 空间复杂度 O(n(k + C))：哈希表存储全部字符串及每组对应的计数键。
// ============================================================================
// clang-format on

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> d = new HashMap<>();
        for (String s : strs) {
            int[] cnt = new int[26];
            for (int i = 0; i < s.length(); ++i) {
                // 统计字符串中 26 个字母的频次分布
                ++cnt[s.charAt(i) - 'a'];
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 26; ++i) {
                if (cnt[i] > 0) {
                    // 按字母序拼接「字母 + 频次」生成无碰撞的字符串键（如 a1e1t1）
                    sb.append((char) ('a' + i)).append(cnt[i]);
                }
            }
            String k = sb.toString();
            // 按频次编码键归组，避免 O(k log k) 排序开销
            d.computeIfAbsent(k, key -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(d.values());
    }
}