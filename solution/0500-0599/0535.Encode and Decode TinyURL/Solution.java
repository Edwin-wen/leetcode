// clang-format off
// ============================================================================
// 535. TinyURL 的加密与解密 - 方法一：自增 ID + 哈希表映射
//
// 【题目描述】
// TinyURL 是一种 URL 简化服务， 比如：当你输入一个 URL https://leetcode.com/problems/design-tinyurl 时，它将返回一个简化的URL http://tinyurl.com/4e9iAk 。请你设计一个类来加密与解密 TinyURL 。
//
// 加密和解密算法如何设计和运作是没有限制的，你只需要保证一个 URL 可以被加密成一个 TinyURL ，并且这个 TinyURL 可以用解密方法恢复成原本的 URL 。
//
// 实现 Solution 类：
//
// - Solution() 初始化 TinyURL 系统对象。
//
// - String encode(String longUrl) 返回 longUrl 对应的 TinyURL 。
//
// - String decode(String shortUrl) 返回 shortUrl 原本的 URL 。题目数据保证给定的 shortUrl 是由同一个系统对象加密的。
//
// 示例：
//
// 输入：url = "https://leetcode.com/problems/design-tinyurl"
// 输出："https://leetcode.com/problems/design-tinyurl"
//
// 解释：
// Solution obj = new Solution();
// string tiny = obj.encode(url); // 返回加密后得到的 TinyURL 。
// string ans = obj.decode(tiny); // 返回解密后得到的原本的 URL 。
//
// 提示：
//
// - 1 <= url.length <= 10^4
//
// - 题目数据保证 url 是一个有效的 URL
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

public class Codec {
    private Map<String, String> m = new HashMap<>();
    private int idx = 0;
    private String domain = "https://tinyurl.com/";

    // Encodes a URL to a shortened URL.
    public String encode(String longUrl) {
        // 递增生成唯一序号并转为短码字符串
        String v = String.valueOf(++idx);
        // 保存短码到长链接的映射并拼接固定域名前缀
        m.put(v, longUrl);
        return domain + v;
    }

    // Decodes a shortened URL to its original URL.
    public String decode(String shortUrl) {
        // 截取最后一个斜杠后的短码字符串，查表返回原始长链接
        int i = shortUrl.lastIndexOf('/') + 1;
        return m.get(shortUrl.substring(i));
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.decode(codec.encode(url));