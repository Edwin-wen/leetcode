// clang-format off
// ============================================================================
// 126. 单词接龙 II - 方法一：BFS 建前驱图 + DFS 回溯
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
public:
    vector<vector<string>> findLadders(string beginWord, string endWord, vector<string>& wordList) {
        vector<vector<string>> ans;
        unordered_set<string> words(wordList.begin(), wordList.end());
        if (!words.count(endWord)) {
            return ans;
        }
        words.erase(beginWord);
        // dist 记录每个单词的最短步数，prev 记录最短路径图中的前驱词集合
        unordered_map<string, int> dist{{beginWord, 0}};
        unordered_map<string, unordered_set<string>> prev;
        queue<string> q{{beginWord}};
        bool found = false;
        int step = 0;
        while (!q.empty() && !found) {
            ++step;
            for (int i = q.size(); i > 0; --i) {
                string p = q.front();
                q.pop();
                string t = p;
                for (int j = 0; j < t.size(); ++j) {
                    char ch = t[j];
                    for (char k = 'a'; k <= 'z'; ++k) {
                        t[j] = k;
                        // 若 t 已在本层（dist[t] == step）被其他前驱发现过，补充当前前驱 p 即可
                        if (dist.count(t) && dist[t] == step) {
                            prev[t].insert(p);
                        }
                        if (!words.count(t)) {
                            continue;
                        }
                        // 首次发现字典词 t：记录前驱并从 words 移除，避免后续更长路径重复访问
                        prev[t].insert(p);
                        words.erase(t);
                        q.push(t);
                        dist[t] = step;
                        if (t == endWord) {
                            found = true;
                        }
                    }
                    t[j] = ch;
                }
            }
        }
        // 找到 endWord 后，沿 prev 从终点逆向 DFS 回溯并反转得到正序路径
        function<void(vector<string>&, const string&)> dfs = [&](vector<string>& path, const string& cur) {
            if (cur == beginWord) {
                ans.emplace_back(path.rbegin(), path.rend());
                return;
            }
            for (const string& precursor : prev[cur]) {
                path.push_back(precursor);
                dfs(path, precursor);
                path.pop_back();
            }
        };
        if (found) {
            vector<string> path{endWord};
            dfs(path, endWord);
        }
        return ans;
    }
};
