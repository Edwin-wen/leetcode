// clang-format off
// ============================================================================
// 127. 单词接龙 - 方法一：BFS
//
// 【题目描述】
// 字典 wordList 中从单词 beginWord 到 endWord 的 转换序列 是一个按下述规格形成的序列 beginWord -> s_1 -> s_2 -> ... -> s_k：
//
// - 每一对相邻的单词只差一个字母。
//
// - 对于 1 <= i <= k 时，每个 s_i 都在 wordList 中。注意， beginWord 不需要在 wordList 中。
//
// - s_k == endWord
//
// 给你两个单词 beginWord 和 endWord 和一个字典 wordList ，返回 从 beginWord 到 endWord 的 最短转换序列 中的 单词数目 。如果不存在这样的转换序列，返回 0 。
//
// 示例 1：
//
// 输入：beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
// 输出：5
// 解释：一个最短转换序列是 "hit" -> "hot" -> "dot" -> "dog" -> "cog", 返回它的长度 5。
//
// 示例 2：
//
// 输入：beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
// 输出：0
// 解释：endWord "cog" 不在字典中，所以无法进行转换。
//
// 提示：
//
// - 1 <= beginWord.length <= 10
//
// - endWord.length == beginWord.length
//
// - 1 <= wordList.length <= 5000
//
// - wordList[i].length == beginWord.length
//
// - beginWord、endWord 和 wordList[i] 由小写英文字母组成
//
// - beginWord != endWord
//
// - wordList 中的所有字符串 互不相同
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
// ============================================================================
// clang-format on

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        // words 存储剩余未访问字典词，兼作去重集合
        Set<String> words = new HashSet<>(wordList);
        Queue<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        int ans = 1;
        while (!q.isEmpty()) {
            // 按层展开 BFS，每层对应路径长度加 1
            ++ans;
            for (int i = q.size(); i > 0; --i) {
                String s = q.poll();
                char[] chars = s.toCharArray();
                for (int j = 0; j < chars.length; ++j) {
                    char ch = chars[j];
                    for (char k = 'a'; k <= 'z'; ++k) {
                        chars[j] = k;
                        String t = new String(chars);
                        if (!words.contains(t)) {
                            continue;
                        }
                        // 首次触达 endWord 即为最短变换长度
                        if (endWord.equals(t)) {
                            return ans;
                        }
                        // 入队同时从 words 移除，确保每个词至多入队一次
                        q.offer(t);
                        words.remove(t);
                    }
                    chars[j] = ch;
                }
            }
        }
        return 0;
    }
}