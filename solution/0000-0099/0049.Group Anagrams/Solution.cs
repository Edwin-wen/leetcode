// ============================================================================
// 49. 字母异位词分组 - 方法一：哈希表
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

public class Solution {
    public IList<IList<string>> GroupAnagrams(string[] strs) {
        var d = new Dictionary<string, List<string>>();
        foreach (string s in strs) {
            char[] t = s.ToCharArray();
            // 将字符数组排序以消除排列顺序差异，作为异位词分组依据
            Array.Sort(t);
            string k = new string(t);
            if (!d.ContainsKey(k)) {
                // 遇到新的规范化键值时先初始化对应分组列表
                d[k] = new List<string>();
            }
            d[k].Add(s);
        }
        return new List<IList<string>>(d.Values);
    }
}
