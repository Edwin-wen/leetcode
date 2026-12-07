// clang-format off
// ============================================================================
// 127. 单词接龙 - 方法二：双向 BFS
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
// 当词表规模较大时，单向 BFS 的搜索树按分支因子指数膨胀。双向 BFS 同时从起点 beginWord 和终点 endWord 向中间推进。
// 分别维护队列 q1、q2 及已访问步数哈希表 m1、m2（初值分别为 0）。每次优先选择节点数更少的队列扩展整整一层，可显著控制搜索树宽度。
// 若扩展出的合法词 t 已在对方哈希表 m2 中出现，则说明两端相遇，总边数为 step + 1 + m2[t]，总单词数目为该值再加 1。
//
// 【图示推演】
// 示例：beginWord=「hit」, endWord=「cog」
// q1=[hit](m1={hit:0}), q2=[cog](m2={cog:0})
// 扩展 q1 一层: hot 入 q1, m1[hot]=1 (len(q1)=1 <= len(q2)=1)
// 扩展 q2 一层: dog, log 入 q2, m2[dog]=1, m2[log]=1
// 再扩展较小队列 q1: dot, lot 入 q1, m1[dot]=2 -> 下一轮扩展或检查相邻时在 m2 中命中 -> 返回步数和 + 1 = 5
//
// 【复杂度分析】
// - 时间复杂度：O(N * L^2)，N 为词表长度，L 为单词长度，双向交替扩展较小前沿大幅减少实际访问节点数。
// - 空间复杂度：O(N * L)，两个队列与两个步数映射表最多存储所有词表单词。
// ============================================================================
// clang-format on

class Solution {
    private Set<String> words;

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        words = new HashSet<>(wordList);
        if (!words.contains(endWord)) {
            return 0;
        }
        Queue<String> q1 = new ArrayDeque<>();
        Queue<String> q2 = new ArrayDeque<>();
        Map<String, Integer> m1 = new HashMap<>();
        Map<String, Integer> m2 = new HashMap<>();
        q1.offer(beginWord);
        q2.offer(endWord);
        m1.put(beginWord, 0);
        m2.put(endWord, 0);
        // 比较双端队列大小，始终只扩展元素更少的一侧
        while (!q1.isEmpty() && !q2.isEmpty()) {
            int t = q1.size() <= q2.size() ? extend(m1, m2, q1) : extend(m2, m1, q2);
            if (t != -1) {
                return t + 1;
            }
        }
        return 0;
    }

    private int extend(Map<String, Integer> m1, Map<String, Integer> m2, Queue<String> q) {
        for (int i = q.size(); i > 0; --i) {
            String s = q.poll();
            int step = m1.get(s);
            char[] chars = s.toCharArray();
            for (int j = 0; j < chars.length; ++j) {
                char ch = chars[j];
                for (char k = 'a'; k <= 'z'; ++k) {
                    chars[j] = k;
                    String t = new String(chars);
                    // 过滤不在字典中或已在当前侧访问过的单词
                    if (!words.contains(t) || m1.containsKey(t)) {
                        continue;
                    }
                    // 若对方步数表 m2 包含该词，即找到最短连通路径
                    if (m2.containsKey(t)) {
                        return step + 1 + m2.get(t);
                    }
                    q.offer(t);
                    m1.put(t, step + 1);
                }
                chars[j] = ch;
            }
        }
        return -1;
    }
}