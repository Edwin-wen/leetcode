// clang-format off
// ============================================================================
// 3853. 合并靠近字符 - 方法一：哈希表
// 【算法思路】
// 题目要求始终合并左侧下标最小、其次右侧下标最小的靠近相同字符对，并将右侧字符吸收到左侧。
// 等价于从左到右构造结果串 ans，用哈希表 last 记录每个字符在 ans 中最近出现的下标：若当前字符 c 与 last[c] 的距离 cur - last[c] <= k，则被合并（跳过）；否则追加到 ans 并更新 last[c] = cur。
// 【图示推演】
// 以 s = 「aabca」, k = 2 为例：
//   c=「a」, cur=0: 未出现 -> ans=「a」, last={a:0}
//   c=「a」, cur=1: 1-0=1 <= 2 -> 合并跳过，ans=「a」
//   c=「b」, cur=1: 追加 -> ans=「ab」, last={a:0, b:1}
//   c=「c」, cur=2: 追加 -> ans=「abc」, last={a:0, b:1, c:2}
//   c=「a」, cur=3: 3-0=3 > 2 -> 追加 -> ans=「abca」
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度；空间复杂度：O(|Σ|)，|Σ| = 26。
// ============================================================================
// clang-format on

class Solution {
public:
    string mergeCharacters(string s, int k) {
        // 记录每个字符在结果串 ans 中最近出现的下标
        unordered_map<char, int> last;
        string ans;
        for (char c : s) {
            int cur = ans.size();
            // 与上次出现位置距离不超过 k，当前字符被合并跳过
            if (last.count(c) && cur - last[c] <= k) {
                continue;
            }
            ans += c;
            // 追加字符后更新其在结果串中的最新下标
            last[c] = cur;
        }
        return ans;
    }
};
