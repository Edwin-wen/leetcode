// ============================================================================
// 140. 单词拆分 II - 方法一：前缀树 + DFS
//
// 【题目描述】
// 给定一个字符串 s 和一个字符串字典 wordDict ，在字符串 s 中增加空格来构建一个句子，使得句子中所有的单词都在词典中。以任意顺序 返回所有这些可能的句子。
//
// 注意：词典中的同一个单词可能在分段中被重复使用多次。
//
// 示例 1：
//
// 输入:s = "catsanddog", wordDict = ["cat","cats","and","sand","dog"]
// 输出:["cats and dog","cat sand dog"]
//
// 示例 2：
//
// 输入:s = "pineapplepenapple", wordDict = ["apple","pen","applepen","pine","pineapple"]
// 输出:["pine apple pen apple","pineapple pen apple","pine applepen apple"]
// 解释: 注意你可以重复使用字典中的单词。
//
// 示例 3：
//
// 输入:s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
// 输出:[]
//
// 提示：
//
// - 1 <= s.length <= 20
//
// - 1 <= wordDict.length <= 1000
//
// - 1 <= wordDict[i].length <= 10
//
// - s 和 wordDict[i] 仅有小写英文字母组成
//
// - wordDict 中所有字符串都 不同
//
// 【算法思路】
// 要求构造出所有合法的单词拆分句子。先将 wordDict 中的全部词插入前缀树（Trie），用于高效判断任意前缀 s[:i] 是否为字典单词。
// 定义 dfs(s) 返回剩余字符串 s 的所有合法拆词列表（每个元素为单词序列）：当 s 为空时返回 [[]]，表示找到一种完整拆分终点。
// 递归过程中枚举当前切分长度 i (1 <= i <= len(s))：若 s[:i] 在 Trie 中成词，则递归求解 dfs(s[i:])，将 s[:i] 拼在每个子结果的头部后收集，最终把所有单词序列用空格拼成句子返回。
//
// 【图示推演】
// 示例：s = 「catsanddog」, wordDict = [「cat」, 「cats」, 「and」, 「sand」, 「dog」]
// dfs(「catsanddog」):
//   ├─ 前缀「cat」成词 -> dfs(「sanddog」) -> 「sand」-> dfs(「dog」) -> 「dog」
//   │                                     得 [「cat」, 「sand」, 「dog」]
//   └─ 前缀「cats」成词 -> dfs(「anddog」) -> 「and」-> dfs(「dog」) -> 「dog」
//                                         得 [「cats」, 「and」, 「dog」]
//
// 【复杂度分析】
// - 时间复杂度：O(n * 2^n + L)，最坏情况下每个位置均可切分共有 O(2^n) 个结果序列，构造和拼接每个序列耗时 O(n)，L 为字典总字符数。
// - 空间复杂度：O(n * 2^n + L)，Trie 树占用 O(L * 26)，递归返回及保存全部句子占用 O(n * 2^n)。
//
// 【语言实现说明】
// C# 版本未使用前缀树 + 递归，而是按单词长度分组后从后往前 DP 构建有向转移边表 paths[i]（仅当终点可达时才连边），再通过显式栈迭代回溯生成全部句子。
// ============================================================================

class Node {
    public int Index1 { get; set; }
    public int Index2 { get; set; }
}

public class Solution {
    public IList<string> WordBreak(string s, IList<string> wordDict) {
        var paths = new List<Tuple<int, string>>[s.Length + 1];
        paths[s.Length] = new List<Tuple<int, string>> { Tuple.Create(-1, (string)null) };
        // 将词典按单词长度分组，便于针对各位置直接切片比对
        var wordDictGroup = wordDict.GroupBy(word => word.Length);
        // 倒序构建转移图 paths[i]：只有后缀 i+len 合法可达时才记录该边
        for (var i = s.Length - 1; i >= 0; --i) {
            paths[i] = new List<Tuple<int, string>>();
            foreach (var wordGroup in wordDictGroup) {
                var wordLength = wordGroup.Key;
                if (i + wordLength <= s.Length && paths[i + wordLength].Count > 0) {
                    foreach (var word in wordGroup) {
                        if (s.Substring(i, wordLength) == word) {
                            paths[i].Add(Tuple.Create(i + wordLength, word));
                        }
                    }
                }
            }
        }

        return GenerateResults(paths);
    }

    private IList<string> GenerateResults(List<Tuple<int, string>>[] paths) {
        var results = new List<string>();
        var sb = new StringBuilder();
        var stack = new Stack<Node>();
        stack.Push(new Node());
        // 利用显式栈与 StringBuilder 迭代 DFS 遍历 paths 图还原所有句子
        while (stack.Count > 0) {
            var node = stack.Peek();
            if (node.Index1 == paths.Length - 1 || node.Index2 == paths[node.Index1].Count) {
                if (node.Index1 == paths.Length - 1) {
                    results.Add(sb.ToString());
                }
                stack.Pop();
                if (stack.Count > 0) {
                    var parent = stack.Peek();
                    var length = paths[parent.Index1][parent.Index2 - 1].Item2.Length;
                    if (length < sb.Length) ++length;
                    sb.Remove(sb.Length - length, length);
                }
            }
            else {
                var newNode = new Node { Index1 = paths[node.Index1][node.Index2].Item1, Index2 = 0 };
                if (sb.Length != 0) {
                    sb.Append(' ');
                }
                sb.Append(paths[node.Index1][node.Index2].Item2);
                stack.Push(newNode);
                ++node.Index2;
            }
        }
        return results;
    }
}
