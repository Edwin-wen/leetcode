// clang-format off
// ============================================================================
// 3527. 找到最常见的回答 - 方法一：哈希表
// 【题目描述】
// 给你一个二维字符串数组 responses，其中每个 responses[i] 是一个字符串数组，表示第 i 天调查的回答结果。
//
// 请返回在对每个 responses[i] 中的回答 去重 后，所有天数中 最常见 的回答。如果有多个回答出现频率相同，则返回 字典序最小 的那个回答。
//
// 示例 1：
//
// 输入： responses = [["good","ok","good","ok"],["ok","bad","good","ok","ok"],["good"],["bad"]]
//
// 输出： "good"
//
// 解释：
//
// - 每个列表去重后，得到 responses = [["good", "ok"], ["ok", "bad", "good"], ["good"], ["bad"]]。
//
// - "good" 出现了 3 次，"ok" 出现了 2 次，"bad" 也出现了 2 次。
//
// - 返回 "good"，因为它出现的频率最高。
//
// 示例 2：
//
// 输入： responses = [["good","ok","good"],["ok","bad"],["bad","notsure"],["great","good"]]
//
// 输出： "bad"
//
// 解释：
//
// - 每个列表去重后，responses = [["good", "ok"], ["ok", "bad"], ["bad", "notsure"], ["great", "good"]]。
//
// - "bad"、"good" 和 "ok" 都出现了 2 次。
//
// - 返回 "bad"，因为它在这些最高频率的词中字典序最小。
//
// 提示：
//
// - 1 <= responses.length <= 1000
//
// - 1 <= responses[i].length <= 1000
//
// - 1 <= responses[i][j].length <= 10
//
// - responses[i][j] 仅由小写英文字母组成
//
// 【算法思路】
// 每天的回答列表中重复项只计一次，因此对每天的回答先使用哈希集合去重，再将去重后的每个回答在全局哈希表 cnt 中频次加 1。
// 统计完成后遍历哈希表 cnt，维护当前最优回答 ans：若当前词频次更高，或频次相同但字典序更小，则更新 ans。
// 【图示推演】
// 以 responses = [[「good」,「ok」,「good」], [「ok」,「bad」], [「bad」]] 为例：
// 1. 每日去重后：[「good」,「ok」], [「ok」,「bad」], [「bad」]
// 2. 全局频次统计：cnt = {「good」:1, 「ok」:2, 「bad」:2}
// 3. 遍历比较：「ok」(2) 与 「bad」(2) 频次相同，「bad」 字典序更小 -> 返回 「bad」
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为所有回答字符串的总长度。
// 空间复杂度：O(L)，哈希集合与哈希表存储去重后的字符串。
// ============================================================================
// clang-format on

class Solution {
    public String findCommonResponse(List<List<String>> responses) {
        Map<String, Integer> cnt = new HashMap<>();
        for (var ws : responses) {
            // 用 HashSet 对每日回答去重
            Set<String> s = new HashSet<>();
            for (var w : ws) {
                // 当天首次出现时累加全局出现次数
                if (s.add(w)) {
                    cnt.merge(w, 1, Integer::sum);
                }
            }
        }
        String ans = responses.get(0).get(0);
        for (var e : cnt.entrySet()) {
            String w = e.getKey();
            int v = e.getValue();
            // 频次更高或频次相同且字典序更小时更新答案
            if (cnt.get(ans) < v || (cnt.get(ans) == v && w.compareTo(ans) < 0)) {
                ans = w;
            }
        }
        return ans;
    }
}