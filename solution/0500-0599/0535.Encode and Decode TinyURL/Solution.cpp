// clang-format off
// ============================================================================
// 535. TinyURL 的加密与解密 - 方法一：自增 ID + 哈希表映射
//
// 【算法思路】
// 题目要求保证每个长链接加密后的短链接能够无歧义地还原回原 URL，且不要求短码不可预测。
// 维护一个自增整数计数器 idx 与哈希表 m：调用 encode 时将 idx 自增 1 作为唯一短码，记录 m[id] = longUrl 并拼接域名前缀返回。
// 调用 decode 时从 shortUrl 中找到最后一个 「/」 的位置提取末尾的唯一 ID，再从哈希表 m 中 O(1) 查回原始 longUrl。
//
// 【图示推演】
// 初始：idx = 0, m = {}
// encode(「https://leetcode.com/problems/design-tinyurl」): idx=1, m[「1」]=原串 -> 返回 「https://tinyurl.com/1」
// decode(「https://tinyurl.com/1」): 截取末段 「1」 -> 查表 m[「1」] 返回原串
//
// 【复杂度分析】
// - 时间复杂度：encode 与 decode 均只需 O(L) 字符串拼接/查找末尾斜杠及 O(1) 哈希表读写，其中 L 为 URL 长度。
// - 空间复杂度：O(N * L)，N 次编码需存储 N 条完整长链接。
// ============================================================================
// clang-format on

class Solution {
public:
    // Encodes a URL to a shortened URL.
    string encode(string longUrl) {
        // 递增生成全局唯一 ID 并转换为字符串作为短链后缀
        string v = to_string(++idx);
        // 哈希表记录短码到原始长链接的映射关系
        m[v] = longUrl;
        return domain + v;
    }

    // Decodes a shortened URL to its original URL.
    string decode(string shortUrl) {
        // 定位最后一个斜杠位置，截取末尾短码并在哈希表中查回原 URL
        int i = shortUrl.rfind('/') + 1;
        return m[shortUrl.substr(i, shortUrl.size() - i)];
    }

private:
    unordered_map<string, string> m;
    int idx = 0;
    string domain = "https://tinyurl.com/";
};

// Your Solution object will be instantiated and called as such:
// Solution solution;
// solution.decode(solution.encode(url));