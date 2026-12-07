// clang-format off
// ============================================================================
// 1405. 最长快乐字符串 - 方法一：贪心 + 优先队列
// 【题目描述】
// 如果字符串中不含有任何 'aaa'，'bbb' 或 'ccc' 这样的字符串作为子串，那么该字符串就是一个「快乐字符串」。
//
// 给你三个整数 a，b ，c，请你返回 任意一个 满足下列全部条件的字符串 s：
//
// - s 是一个尽可能长的快乐字符串。
//
// - s 中 最多 有a 个字母 'a'、b 个字母 'b'、c 个字母 'c' 。
//
// - s 中只含有 'a'、'b' 、'c' 三种字母。
//
// 如果不存在这样的字符串 s ，请返回一个空字符串 ""。
//
// 示例 1：
//
// 输入：a = 1, b = 1, c = 7
// 输出："ccaccbcc"
// 解释："ccbccacc" 也是一种正确答案。
//
// 示例 2：
//
// 输入：a = 2, b = 2, c = 1
// 输出："aabbc"
//
// 示例 3：
//
// 输入：a = 7, b = 1, c = 0
// 输出："aabaa"
// 解释：这是该测试用例的唯一正确答案。
//
// 提示：
//
// - 0 <= a, b, c <= 100
//
// - a + b + c > 0
//
// 【算法思路】
// 为了构造尽可能长且不含 「aaa」、「bbb」、「ccc」 的字符串，贪心策略是每次优先选用当前剩余数量最多的字符。
// 使用大根堆维护 (字符, 剩余次数)：每次弹出堆顶 cur，若结果末尾已有两个连续的 cur，则改弹次多字符 nxt 追加以打断连续，并将剩余次数大于 0 的元素重新入堆；若堆已空无法打断则结束构造。
// 【图示推演】
// 以 a=1, b=1, c=7 为例，堆初始为 [(c,7), (a,1), (b,1)]：
// 1~2 步：连续取 c -> ans=「cc」，堆=[(c,5), (a,1), (b,1)]
// 3 步：末尾为 「cc」，改取次多 a -> ans=「cca」，堆=[(c,5), (b,1)]
// 4~5 步：连续取 c -> ans=「ccacc」，6 步改取 b -> 「ccaccb」，7~8 步取 c -> 「ccaccbcc」
// 此时末尾为 「cc」 且堆中无其他字符，停止返回 「ccaccbcc」
// 【复杂度分析】
// 时间复杂度：O((a + b + c) log 3) = O(a + b + c)；空间复杂度：O(1)（不含返回值）。
// ============================================================================
// clang-format on

class Solution {
public:
    string longestDiverseString(int a, int b, int c) {
        using pci = pair<char, int>;
        auto cmp = [](pci x, pci y) { return x.second < y.second; };
        // 按剩余字符数构建大根堆
        priority_queue<pci, vector<pci>, decltype(cmp)> pq(cmp);

        if (a > 0) pq.push({'a', a});
        if (b > 0) pq.push({'b', b});
        if (c > 0) pq.push({'c', c});

        string ans;
        while (!pq.empty()) {
            pci cur = pq.top();
            pq.pop();
            int n = ans.size();
            // 末尾已有两个相同字符时，必须改用次多字符打断
            if (n >= 2 && ans[n - 1] == cur.first && ans[n - 2] == cur.first) {
                if (pq.empty()) break;
                pci nxt = pq.top();
                pq.pop();
                // 追加次多字符并将剩余次数放回堆中
                ans.push_back(nxt.first);
                if (--nxt.second > 0) {
                    pq.push(nxt);
                }
                pq.push(cur);
            } else {
                // 直接追加当前剩余最多的字符
                ans.push_back(cur.first);
                if (--cur.second > 0) {
                    pq.push(cur);
                }
            }
        }

        return ans;
    }
};