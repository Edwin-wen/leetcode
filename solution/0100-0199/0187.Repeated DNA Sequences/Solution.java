// clang-format off
// ============================================================================
// 187. 重复的DNA序列 - 方法一：哈希表统计长度 10 子串
//
// 【题目描述】
// DNA序列 由一系列核苷酸组成，缩写为 'A', 'C', 'G' 和 'T'.。
//
// - 例如，"ACGAATTCCG" 是一个 DNA序列 。
//
// 在研究 DNA 时，识别 DNA 中的重复序列非常有用。
//
// 给定一个表示 DNA序列 的字符串 s ，返回所有在 DNA 分子中出现不止一次的 长度为 10 的序列(子字符串)。你可以按 任意顺序 返回答案。
//
// 示例 1：
//
// 输入：s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"
// 输出：["AAAAACCCCC","CCCCCAAAAA"]
//
// 示例 2：
//
// 输入：s = "AAAAAAAAAAAAA"
// 输出：["AAAAAAAAAA"]
//
// 提示：
//
// - 0 <= s.length <= 10^5
//
// - s[i]=='A'、'C'、'G' or 'T'
//
// 【算法思路】
// DNA 序列中所有候选子串长度固定为 L = 10，长度为 n 的字符串共有 n - 9 个（当 n >= 10 时）长度为 10 的连续子串。
// 使用哈希表 cnt 统计每个长度为 10 的子串出现的次数，从左向右滑动枚举所有起点 i in [0, n - 10]。
// 为了保证同一个重复序列在结果中只出现一次，仅当 cnt[t] 恰好递增到 2 时将其加入答案数组，后续再次出现（>= 3 次）不再重复添加。
//
// 【图示推演】
// 示例：s = 「AAAAAAAAAAA」（长度 11）
// i=0: t = 「AAAAAAAAAA」 -> cnt[t] = 1（未重复，不加入）
// i=1: t = 「AAAAAAAAAA」 -> cnt[t] = 2（恰好第 2 次出现 -> 加入 ans）
// 若继续出现 i=2: cnt[t] = 3 != 2（不重复加入）-> 返回 [「AAAAAAAAAA」]
//
// 【复杂度分析】
// - 时间复杂度：O(Ln)，其中 L = 10 为子串固定长度，切片与哈希耗时 O(L)，共需处理 O(n) 个窗口。
// - 空间复杂度：O(Ln)，哈希表最多存储 O(n) 个长度为 10 的子串。
// ============================================================================
// clang-format on

class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Map<String, Integer> cnt = new HashMap<>();
        List<String> ans = new ArrayList<>();
        // 枚举所有长度为 10 的窗口左端点
        for (int i = 0; i < s.length() - 10 + 1; ++i) {
            String t = s.substring(i, i + 10);
            // 利用 Map.merge 原子递增计数，并在恰好等于 2 时加入答案
            if (cnt.merge(t, 1, Integer::sum) == 2) {
                ans.add(t);
            }
        }
        return ans;
    }
}