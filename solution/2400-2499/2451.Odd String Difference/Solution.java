// clang-format off
// ============================================================================
// 2451. 差值数组不同的字符串 - 方法一：哈希表模拟
//
// 【算法思路】
// 对每个字符串 words[i]，计算其相邻字符 ASCII 码之差构成长度为 n-1 的差值序列，并将其编码为哈希表的键（如元组或字符串）。
// 用哈希表将相同差值序列的字符串归为一组；由于除一个字符串外其余差值序列完全相同，遍历哈希表返回列表长度为 1 的那组中的字符串即可。
//
// 【图示推演】
// 示例：words = [「adc」, 「wzy」, 「abc」]
// 「adc」 -> 差值 [3, -1]  | 分组: {(3,-1): [「adc」]}
// 「wzy」 -> 差值 [3, -1]  | 分组: {(3,-1): [「adc」, 「wzy」]}
// 「abc」 -> 差值 [1,  1]  | 分组: {(3,-1): [...], (1,1): [「abc」]}
// 长度为 1 的分组对应 「abc」
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，其中 m 为单词个数，n 为单词长度。
// - 空间复杂度：O(m + n)，哈希表最多存储 2 个不同的差值键及全部单词引用。
// ============================================================================
// clang-format on

class Solution {
    public String oddString(String[] words) {
        var d = new HashMap<String, List<String>>();
        for (var s : words) {
            int m = s.length();
            var cs = new char[m - 1];
            for (int i = 0; i < m - 1; ++i) {
                // 计算相邻字符之差并存入字符数组用于构造键
                cs[i] = (char) (s.charAt(i + 1) - s.charAt(i));
            }
            var t = String.valueOf(cs);
            d.putIfAbsent(t, new ArrayList<>());
            // 按差值键分组存储原字符串
            d.get(t).add(s);
        }
        for (var ss : d.values()) {
            // 返回分组大小为 1 的唯一字符串
            if (ss.size() == 1) {
                return ss.get(0);
            }
        }
        return "";
    }
}