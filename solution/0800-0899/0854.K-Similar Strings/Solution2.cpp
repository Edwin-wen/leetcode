// clang-format off
// ============================================================================
// 854. 相似度为 K 的字符串 - 方法二：A* 算法
// 【题目描述】
// 对于某些非负整数 k ，如果交换 s1 中两个字母的位置恰好 k 次，能够使结果字符串等于 s2 ，则认为字符串 s1 和 s2 的 相似度为 k 。
//
// 给你两个字母异位词 s1 和 s2 ，返回 s1 和 s2 的相似度 k 的最小值。
//
// 示例 1：
//
// 输入：s1 = "ab", s2 = "ba"
// 输出：1
//
// 示例 2：
//
// 输入：s1 = "abc", s2 = "bca"
// 输出：2
//
// 提示：
//
// - 1 <= s1.length <= 20
//
// - s2.length == s1.length
//
// - s1 和 s2 只包含集合 {'a', 'b', 'c', 'd', 'e', 'f'} 中的小写字母
//
// - s2 是 s1 的一个字母异位词
//
// 【算法思路】
// 在方法一的状态转移基础上，将普通队列替换为小根堆，按「当前步数 dist[s] + 估价函数 f(s)」从小到大扩展。
// 设当前串与目标串共有 cnt 个位置字符不同，由于一次交换最多能同时修正 2 个错位字符，至少还需 ceil(cnt / 2) = (cnt + 1) >> 1 次交换，因此 f(s) 满足可采纳性（不高估真实距离）。
// 当目标串 s2 首次从优先队列弹出时，dist[s2] 即为最小相似度 k。
//
// 【图示推演】
// s1 = 「abc」, s2 = 「bca」
// 「abc」 错位数 cnt=3 ─> f=(3+1)>>1=2, 优先级 0+2=2
// 扩展 ─> 「bac」: dist=1, 错位数 cnt=2 ─> f=(2+1)>>1=1, 优先级 1+1=2
// 扩展 ─> 「bca」: dist=2, 错位数 cnt=0 ─> f=0, 优先级 2+0=2 命中返回 2
//
// 【复杂度分析】
// 时间复杂度：启发式搜索在错位较少方向优先推进，实际访问状态数显著少于普通 BFS。
// 空间复杂度：O(状态数 * n)，用于维护距离映射 dist 与优先队列。
// ============================================================================
// clang-format on

using pis = pair<int, string>;

class Solution {
public:
    int kSimilarity(string s1, string s2) {
        priority_queue<pis, vector<pis>, greater<pis>> q;
        q.push({f(s1, s2), s1});
        unordered_map<string, int> dist;
        dist[s1] = 0;
        while (1) {
            auto [_, s] = q.top();
            q.pop();
            // 终点字符串首次出堆时对应的 dist 即最优解
            if (s == s2) {
                return dist[s];
            }
            for (auto& nxt : next(s, s2)) {
                // 若新路径步数更少则松弛 dist，并以「步数 + 估价」入小根堆
                if (!dist.count(nxt) || dist[nxt] > dist[s] + 1) {
                    dist[nxt] = dist[s] + 1;
                    q.push({dist[nxt] + f(nxt, s2), nxt});
                }
            }
        }
    }

    // 估价函数 f：错位字符数 cnt 向上取半，因单次交换至多修好两位
    int f(string& s, string& s2) {
        int cnt = 0;
        for (int i = 0; i < s.size(); ++i) {
            cnt += s[i] != s2[i];
        }
        return (cnt + 1) >> 1;
    }

    vector<string> next(string& s, string& s2) {
        int i = 0, n = s.size();
        for (; s[i] == s2[i]; ++i) {}
        vector<string> res;
        for (int j = i + 1; j < n; ++j) {
            // 仅保留能立即归位第 i 个字符且不拆散已对齐位的交换
            if (s[j] == s2[i] && s[j] != s2[j]) {
                swap(s[i], s[j]);
                res.push_back(s);
                swap(s[i], s[j]);
            }
        }
        return res;
    }
};