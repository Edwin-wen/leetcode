// clang-format off
// ============================================================================
// 126. 单词接龙 II - 方法一：BFS 建前驱图 + DFS 回溯
//
// 【题目描述】
// 按字典 wordList 完成从单词 beginWord 到单词 endWord 转化，一个表示此过程的 转换序列 是形式上像 beginWord -> s_1 -> s_2 -> ... -> s_k 这样的单词序列，并满足：
//
// - 每对相邻的单词之间仅有单个字母不同。
//
// - 转换过程中的每个单词 s_i（1 <= i <= k）必须是字典 wordList 中的单词。注意，beginWord 不必是字典 wordList 中的单词。
//
// - s_k == endWord
//
// 给你两个单词 beginWord 和 endWord ，以及一个字典 wordList 。请你找出并返回所有从 beginWord 到 endWord 的 最短转换序列 ，如果不存在这样的转换序列，返回一个空列表。每个序列都应该以单词列表 [beginWord, s_1, s_2, ..., s_k] 的形式返回。
//
// 示例 1：
//
// 输入：beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
// 输出：[["hit","hot","dot","dog","cog"],["hit","hot","lot","log","cog"]]
// 解释：存在 2 种最短的转换序列：
// "hit" -> "hot" -> "dot" -> "dog" -> "cog"
// "hit" -> "hot" -> "lot" -> "log" -> "cog"
//
// 示例 2：
//
// 输入：beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
// 输出：[]
// 解释：endWord "cog" 不在字典 wordList 中，所以不存在符合要求的转换序列。
//
// 提示：
//
// - 1 <= beginWord.length <= 5
//
// - endWord.length == beginWord.length
//
// - 1 <= wordList.length <= 500
//
// - wordList[i].length == beginWord.length
//
// - beginWord、endWord 和 wordList[i] 由小写英文字母组成
//
// - beginWord != endWord
//
// - wordList 中的所有单词 互不相同
//
// 【算法思路】
// 题目要求输出所有从 beginWord 到 endWord 的最短转换序列，且同层可能存在多个父词通往同一个子词。
// 先使用单向按层 BFS：维护 dist 记录每个词首次到达的最短步数，prev 记录构成最短路径的所有前驱词集合。扩展词 t 时，若 t 尚未访问则从可用词集 words 中移除并入队；若 t 已在当前同一层 step 访问过（dist[t] == step），则仅将当前父词 p 补充进 prev[t]，既不漏掉多条最短路径也不重复入队。
// 当某层首次触达 endWord 后终止 BFS，再从 endWord 沿着 prev 逆向 DFS 回溯至 beginWord 还原出所有最短序列。
//
// 【图示推演】
// 示例：beginWord=「hit」, endWord=「cog」, wordList=[hot,dot,dog,lot,log,cog]
// BFS 按层建立前驱图 prev（步数 dist）：
// step=0: hit
// step=1: hot  <- prev={hit}
// step=2: dot  <- {hot},  lot <- {hot}
// step=3: dog  <- {dot},  log <- {lot}
// step=4: cog  <- {dog, log} (首次命中 endWord, found=true)
// 从 cog 沿 prev 逆向 DFS 回溯得出 [hit,hot,dot,dog,cog] 与 [hit,hot,lot,log,cog]
//
// 【复杂度分析】
// - 时间复杂度：O(N * L * 26 + K * N)，N 为字典大小，L 为单词长度，K 为最短路径条数；BFS 枚举每位替换 26 字母建图，DFS 输出全部 K 条路径。
// - 空间复杂度：O(N * L + N * P)，用于存储词集、距离表与前驱邻接表及回溯栈。
// ============================================================================
// clang-format on

class Solution {
    private List<List<String>> ans;
    private Map<String, Set<String>> prev;

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        ans = new ArrayList<>();
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(endWord)) {
            return ans;
        }
        words.remove(beginWord);
        // dist 记录各单词最短步数，prev 存储最短路前驱映射
        Map<String, Integer> dist = new HashMap<>();
        dist.put(beginWord, 0);
        prev = new HashMap<>();
        Queue<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        boolean found = false;
        int step = 0;
        while (!q.isEmpty() && !found) {
            ++step;
            for (int i = q.size(); i > 0; --i) {
                String p = q.poll();
                char[] chars = p.toCharArray();
                for (int j = 0; j < chars.length; ++j) {
                    char ch = chars[j];
                    for (char k = 'a'; k <= 'z'; ++k) {
                        chars[j] = k;
                        String t = new String(chars);
                        // 同层其他路径也可抵达 t（dist == step），需保留该前驱关系
                        if (dist.getOrDefault(t, 0) == step) {
                            prev.get(t).add(p);
                        }
                        if (!words.contains(t)) {
                            continue;
                        }
                        // 首次到达未访问单词 t，建前驱并从可用集合移除后入队
                        prev.computeIfAbsent(t, key -> new HashSet<>()).add(p);
                        words.remove(t);
                        q.offer(t);
                        dist.put(t, step);
                        if (endWord.equals(t)) {
                            found = true;
                        }
                    }
                    chars[j] = ch;
                }
            }
        }
        if (found) {
            Deque<String> path = new ArrayDeque<>();
            path.add(endWord);
            dfs(path, beginWord, endWord);
        }
        return ans;
    }

    // 沿 prev 从终点向起点回溯，使用双端队列头部插入保证路径正序
    private void dfs(Deque<String> path, String beginWord, String cur) {
        if (cur.equals(beginWord)) {
            ans.add(new ArrayList<>(path));
            return;
        }
        for (String precursor : prev.get(cur)) {
            path.addFirst(precursor);
            dfs(path, beginWord, precursor);
            path.removeFirst();
        }
    }
}