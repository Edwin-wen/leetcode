// ============================================================================
// 127. 单词接龙 - 方法一：BFS
//
// 【算法思路】
// 将每个单词看作无向无权图中的节点，若两个单词仅有一个字母不同则连边，问题转化为求 beginWord 到 endWord 的最短路径节点数。
// 使用队列按层进行广度优先搜索（BFS），初始 ans = 1（包含 beginWord 本身）；每进入新的一层扩展时 ans 加 1。
// 对当前队头单词依次尝试替换每一位为 'a'~'z'：若命中词表且等于 endWord 则立即返回 ans；否则入队并从词表中删除，防止后续重复访问导致环路或冗余搜索。
//
// 【图示推演】
// 示例：beginWord=「hit」, endWord=「cog」, wordList=[hot,dot,dog,lot,log,cog]
// 层 1 (ans=1): [hit]
// 层 2 (ans=2): [hot]  (hit 改第 2 位)
// 层 3 (ans=3): [dot, lot]
// 层 4 (ans=4): [dog, log]
// 层 5 (ans=5): 命中 cog == endWord -> 立即返回 5
//
// 【复杂度分析】
// - 时间复杂度：O(N * L^2)，其中 N 为 wordList 长度，L 为单词长度；每个单词最多入队一次，枚举 L 个位置 * 26 个字母并构造长度为 L 的新串。
// - 空间复杂度：O(N * L)，哈希集合与 BFS 队列需存储最多 N 个长度为 L 的单词。
//
// 【语言实现说明】
// C# 版本采用「通配符建图 + BFS」实现：先枚举每位替换为下划线作为桶键，将相差一个字母的单词互相连边构建邻接表 paths，再从起点索引 0 开始做逐层 BFS 寻路。
// ============================================================================

using System.Collections;

public class Solution {
    public int LadderLength(string beginWord, string endWord, IList<string> wordList) {
        var words = Enumerable.Repeat(beginWord, 1).Concat(wordList).Select((word, i) => new { Word = word, Index = i }).ToList();
        var endWordIndex = words.Find(w => w.Word == endWord)?.Index;
        if (endWordIndex == null) {
            return 0;
        }

        var paths = new List<int>[words.Count];
        for (var i = 0; i < paths.Length; ++i) {
            paths[i] = new List<int>();
        }
        // 按字符位置把单词映射为如「h_t」的通配符键，同键单词彼此相邻
        for (var i = 0; i < beginWord.Length; ++i) {
            var hashMap = new Hashtable();
            foreach (var item in words) {
                var newWord = string.Format("{0}_{1}", item.Word.Substring(0, i), item.Word.Substring(i + 1));
                List<int> similars;
                if (!hashMap.ContainsKey(newWord)) {
                    similars = new List<int>();
                    hashMap.Add(newWord, similars);
                }
                else {
                    similars = (List<int>)hashMap[newWord];
                }
                // 将共享同一通配符模式的单词下标互相加入邻接表 paths
                foreach (var similar in similars) {
                    paths[similar].Add(item.Index);
                    paths[item.Index].Add(similar);
                }
                similars.Add(item.Index);
            }
        }

        var left = words.Count - 1;
        var lastRound = new List<int> { 0 };
        var visited = new bool[words.Count];
        visited[0] = true;
        // 从起点下标 0 开始按层 BFS，result 从 2 起记首层转移后的序列长度
        for (var result = 2; left > 0; ++result) {
            var thisRound = new List<int>();
            foreach (var index in lastRound) {
                foreach (var next in paths[index]) {
                    if (!visited[next]) {
                        visited[next] = true;
                        // 首次到达终点下标时直接返回当前序列长度 result
                        if (next == endWordIndex) return result;
                        thisRound.Add(next);
                    }
                }
            }
            if (thisRound.Count == 0) break;
            lastRound = thisRound;
        }

        return 0;
    }
}
