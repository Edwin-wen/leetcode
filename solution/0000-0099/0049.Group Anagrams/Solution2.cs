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

public class Solution {
    public IList<IList<string>> GroupAnagrams(string[] strs) {
        var d = new Dictionary<string, List<string>>();
        foreach (string s in strs) {
            int[] cnt = new int[26];
            foreach (char c in s) {
                // 线性统计当前字符串中各小写字母的出现次数
                cnt[c - 'a']++;
            }
            // 用分隔符拼接 26 维计数数组生成唯一键（避免多位数频次粘连歧义）
            string key = string.Join(",", cnt);
            if (!d.ContainsKey(key)) {
                d[key] = new List<string>();
            }
            // 将原字符串添加到对应计数键的分组列表中
            d[key].Add(s);
        }
        return new List<IList<string>>(d.Values);
    }
}
