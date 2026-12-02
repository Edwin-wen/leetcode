// clang-format off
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
// ============================================================================
// clang-format on

class Solution {
public:
    int ladderLength(string beginWord, string endWord, vector<string>& wordList) {
        // 将字典放入哈希集合，支持 O(L) 判断与删除已访问单词
        unordered_set<string> words(wordList.begin(), wordList.end());
        queue<string> q{{beginWord}};
        int ans = 1;
        while (!q.empty()) {
            // 按层推进 BFS，进入新的一层表示转换序列长度增加 1
            ++ans;
            for (int i = q.size(); i > 0; --i) {
                string s = q.front();
                q.pop();
                for (int j = 0; j < s.size(); ++j) {
                    char ch = s[j];
                    // 枚举每位替换为 a~z，跳过不在词表中的候选词
                    for (char k = 'a'; k <= 'z'; ++k) {
                        s[j] = k;
                        if (!words.count(s)) continue;
                        // 首次碰到 endWord 即是最短路径，直接返回当前层数 ans
                        if (s == endWord) return ans;
                        q.push(s);
                        words.erase(s);
                    }
                    s[j] = ch;
                }
            }
        }
        return 0;
    }
};