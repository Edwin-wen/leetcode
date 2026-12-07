// clang-format off
// ============================================================================
// 139. 单词拆分 - 方法一：哈希表 + 动态规划
//
// 【题目描述】
// 给你一个字符串 s 和一个字符串列表 wordDict 作为字典。如果可以利用字典中出现的一个或多个单词拼接出 s 则返回 true。
//
// 注意：不要求字典中出现的单词全部都使用，并且字典中的单词可以重复使用。
//
// 示例 1：
//
// 输入: s = "leetcode", wordDict = ["leet", "code"]
// 输出: true
// 解释: 返回 true 因为 "leetcode" 可以由 "leet" 和 "code" 拼接成。
//
// 示例 2：
//
// 输入: s = "applepenapple", wordDict = ["apple", "pen"]
// 输出: true
// 解释: 返回 true 因为 "applepenapple" 可以由 "apple" "pen" "apple" 拼接成。
// 注意，你可以重复使用字典中的单词。
//
// 示例 3：
//
// 输入: s = "catsandog", wordDict = ["cats", "dog", "sand", "and", "cat"]
// 输出: false
//
// 提示：
//
// - 1 <= s.length <= 300
//
// - 1 <= wordDict.length <= 1000
//
// - 1 <= wordDict[i].length <= 20
//
// - s 和 wordDict[i] 仅由小写英文字母组成
//
// - wordDict 中的所有字符串 互不相同
//
// 【算法思路】
// 将 wordDict 放入哈希集合 words 中便于快速查询子串是否合法。
// 定义状态 f[i] 表示前缀 s[0..i-1]（长度为 i 的前缀）能否由词典中的单词拼接而成，边界 f[0] = true（空串合法）。
// 按长度 i 从 1 到 n 递推：若存在分割点 j (0 <= j < i) 使得 f[j] 为真且子串 s[j..i-1] 在 words 中，则 f[i] = true，最终返回 f[n]。
//
// 【图示推演】
// 示例：s = 「leetcode」, wordDict = [「leet」, 「code」]
// f[0] = True
// i=4: j=0 时 f[0]=True 且 s[0:4]=「leet」在字典中 -> f[4] = True
// i=8: j=4 时 f[4]=True 且 s[4:8]=「code」在字典中 -> f[8] = True -> 返回 True
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，外两层循环枚举 (i, j) 共 O(n^2) 次，每次切片及哈希计算耗时 O(n)，n 为字符串长度。
// - 空间复杂度：O(n + M)，DP 数组 f 占 O(n)，词典集合占 O(M)。
// ============================================================================
// clang-format on

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        // HashSet 存放词典单词
        Set<String> words = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] f = new boolean[n + 1];
        // f[i] 代表前 i 个字符能否成功拆分，f[0] 初始化为 true
        f[0] = true;
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < i; ++j) {
                // 只要找到一个合法分割点 j，立即确认 f[i] = true 并剪枝跳出
                if (f[j] && words.contains(s.substring(j, i))) {
                    f[i] = true;
                    break;
                }
            }
        }
        return f[n];
    }
}