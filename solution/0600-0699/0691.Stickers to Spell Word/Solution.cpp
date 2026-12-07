// clang-format off
// ============================================================================
// 691. 贴纸拼词 - 方法一：BFS + 状态压缩
//
// 【题目描述】
// 我们有 n 种不同的贴纸。每个贴纸上都有一个小写的英文单词。
//
// 您想要拼写出给定的字符串 target ，方法是从收集的贴纸中切割单个字母并重新排列它们。如果你愿意，你可以多次使用每个贴纸，每个贴纸的数量是无限的。
//
// 返回你需要拼出 target 的最小贴纸数量。如果任务不可能，则返回 -1 。
//
// 注意：在所有的测试用例中，所有的单词都是从 1000 个最常见的美国英语单词中随机选择的，并且 target 被选择为两个随机单词的连接。
//
// 示例 1：
//
// 输入： stickers = ["with","example","science"], target = "thehat"
// 输出：3
// 解释：
// 我们可以使用 2 个 "with" 贴纸，和 1 个 "example" 贴纸。
// 把贴纸上的字母剪下来并重新排列后，就可以形成目标 “thehat“ 了。
// 此外，这是形成目标字符串所需的最小贴纸数量。
//
// 示例 2:
//
// 输入：stickers = ["notice","possible"], target = "basicbasic"
// 输出：-1
// 解释：我们不能通过剪切给定贴纸的字母来形成目标“basicbasic”。
//
// 提示:
//
// - n == stickers.length
//
// - 1 <= n <= 50
//
// - 1 <= stickers[i].length <= 10
//
// - 1 <= target.length <= 15
//
// - stickers[i] 和 target 由小写英文单词组成
//
// 【算法思路】
// 由于 target 长度 n 不超过 15，可以用一个 n 位二进制掩码 cur 表示 target 中各字符的拼写进度：第 i 位为 1 表示 target[i] 已被拼出，0 表示尚未拼出。
// 将问题转化为在状态空间 [0, 2^n - 1] 上寻找从初始状态 0 到目标全集状态 (1 << n) - 1 的最短路径，利用广度优先搜索（BFS）按贴纸张数逐层扩展即可。
// 每一层对队首状态 cur 枚举所有贴纸 s：统计 s 的字母频次，贪心地把 s 中的可用字符尽可能匹配并点亮 cur 中尚未覆盖的 target 字符位，得到新状态 nxt；若 nxt 未访问过则入队并标记。首次弹出全集状态时的层数即为最少贴纸数。
//
// 【图示推演】
// 示例：stickers = [「with」, 「example」, 「science」], target = 「thehat」(n=6, 目标掩码 111111 = 63)
// 层 0: 队列 [000000]
// 层 1（用 1 张贴纸）:
//   +「with」   -> 匹配 t,h,t -> 110001
//   +「example」-> 匹配 e,a   -> 001010
// 层 2（从 110001 再用 1 张）:
//   +「with」   -> 再补 h     -> 110101
//   +「example」-> 补 e,a     -> 111011
// 层 3: 从 111011 +「with」补 h -> 111111（命中目标全集，返回 3）
//
// 【复杂度分析】
// - 时间复杂度：O(2^n * m * (l + n))，最多访问 2^n 个状态，每个状态遍历 m 张贴纸并统计长度 l、匹配长度 n。
// - 空间复杂度：O(2^n)，访问标记数组与 BFS 队列最多存储 2^n 个状态。
// ============================================================================
// clang-format on

class Solution {
public:
    int minStickers(vector<string>& stickers, string target) {
        int n = target.size();
        // 初始化 BFS 队列，起点状态 0 表示 target 尚未拼出任何字符
        queue<int> q{{0}};
        vector<bool> vis(1 << n);
        vis[0] = true;
        for (int ans = 0; q.size(); ++ans) {
            for (int m = q.size(); m; --m) {
                int cur = q.front();
                q.pop();
                // 首次取出所有二进制位均为 1 的状态，当前层数 ans 即最小贴纸数
                if (cur == (1 << n) - 1) {
                    return ans;
                }
                for (auto& s : stickers) {
                    int cnt[26]{};
                    int nxt = cur;
                    // 统计当前贴纸 s 中 26 个字母的可用数量
                    for (char& c : s) {
                        ++cnt[c - 'a'];
                    }
                    for (int i = 0; i < n; ++i) {
                        int j = target[i] - 'a';
                        // 若 target 第 i 位尚未覆盖且贴纸还有对应字母，则点亮第 i 位并扣减频次
                        if ((cur >> i & 1) == 0 && cnt[j] > 0) {
                            nxt |= 1 << i;
                            --cnt[j];
                        }
                    }
                    // 对首次到达的新状态去重入队
                    if (!vis[nxt]) {
                        vis[nxt] = true;
                        q.push(nxt);
                    }
                }
            }
        }
        return -1;
    }
};