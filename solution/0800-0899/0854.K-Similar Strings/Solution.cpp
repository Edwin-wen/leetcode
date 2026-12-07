// clang-format off
// ============================================================================
// 854. 相似度为 K 的字符串 - 方法一：BFS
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
// 将每个字符串视作图中的一个状态节点，每次交换两个字符即沿着一条边权为 1 的边转移，求从 s1 到 s2 的最短步数可用 BFS。
// 为了避免无效扩展，生成后继状态时先找到第一个满足 s[i] != s2[i] 的位置 i，只尝试与后面满足 s[j] == s2[i] 且 s[j] != s2[j] 的字符交换。
// 借助哈希集合 vis 对状态去重，首次出队等于 s2 时当前层数即最小交换次数。
//
// 【图示推演】
// s1 = 「abc」, s2 = 「bca」
// 第 0 层: 「abc」 (首处不等 i=0: s[0]=「a」 != s2[0]=「b」)
//   └─ 与 j=1(「b」) 交换 ─> 「bac」
// 第 1 层: 「bac」 (首处不等 i=1: s[1]=「a」 != s2[1]=「c」)
//   └─ 与 j=2(「c」) 交换 ─> 「bca」 == s2, 返回步数 2
//
// 【复杂度分析】
// 时间复杂度：剪枝后的状态空间远小于全排列，实际耗时与合法交换分支数相关。
// 空间复杂度：O(状态数 * n)，用于存储队列与已访问字符串集合 vis。
// ============================================================================
// clang-format on

class Solution {
public:
    int kSimilarity(string s1, string s2) {
        queue<string> q{{s1}};
        unordered_set<string> vis{{s1}};
        int ans = 0;
        while (1) {
            for (int i = q.size(); i; --i) {
                auto s = q.front();
                q.pop();
                // 首次搜到目标串 s2，当前 BFS 层数 ans 即最少交换次数
                if (s == s2) {
                    return ans;
                }
                // 枚举所有有效单步交换后的后继字符串并去重入队
                for (auto& nxt : next(s, s2)) {
                    if (!vis.count(nxt)) {
                        vis.insert(nxt);
                        q.push(nxt);
                    }
                }
            }
            ++ans;
        }
    }

    vector<string> next(string& s, string& s2) {
        int i = 0, n = s.size();
        // 定位第一处与目标串不匹配的下标 i
        for (; s[i] == s2[i]; ++i) {}
        vector<string> res;
        for (int j = i + 1; j < n; ++j) {
            // 只将能补齐 i 位且 j 位自身尚未归位的字符交换过来
            if (s[j] == s2[i] && s[j] != s2[j]) {
                swap(s[i], s[j]);
                res.push_back(s);
                swap(s[i], s[j]);
            }
        }
        return res;
    }
};