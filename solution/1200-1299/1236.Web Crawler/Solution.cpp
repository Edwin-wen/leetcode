// clang-format off
// ============================================================================
// 1236. 网络爬虫 - 方法一：深度优先搜索 + 哈希去重
//
// 【算法思路】
// 将网页链接视作有向图中的节点，HtmlParser.getUrls(url) 提供当前节点的所有出边。
// 使用哈希集合记录已访问过的 URL 防止环路重复抓取；从 startUrl 出发执行 DFS，提取每个 URL 在 「http://」 之后到下一个 「/」 之间的主机名。
// 仅当邻居链接与当前链接主机名相同时才继续递归爬取，最终返回所有访问到的同域名 URL。
//
// 【图示推演】
// startUrl = 「http://news.yahoo.com/news」 (host = news.yahoo.com)
// dfs(news.yahoo.com/news) -> 加入 vis
//   ├─ 出边 http://news.yahoo.com/us (同域名, 未访问) -> 递归抓取
//   └─ 出边 http://news.google.com   (异域名) -> 忽略跳过
//
// 【复杂度分析】
// 时间复杂度：O((V + E) * L)，其中 V、E 分别为可达同域名网页数与边数，L 为 URL 平均长度。
// 空间复杂度：O(V * L)，用于存储已访问 URL 集合及递归调用栈。
// ============================================================================
// clang-format on

/**
 * // This is the HtmlParser's API interface.
 * // You should not implement it, or speculate about its implementation
 * class HtmlParser {
 *   public:
 *     vector<string> getUrls(string url);
 * };
 */

class Solution {
public:
    vector<string> ans;
    unordered_set<string> vis;

    vector<string> crawl(string startUrl, HtmlParser htmlParser) {
        dfs(startUrl, htmlParser);
        return ans;
    }

    void dfs(string& url, HtmlParser& htmlParser) {
        // 若当前 URL 已抓取过则直接返回，避免环路死循环
        if (vis.count(url)) return;
        vis.insert(url);
        ans.push_back(url);
        for (string next : htmlParser.getUrls(url))
            // 仅对与当前页面同域名的出链继续递归爬取
            if (host(url) == host(next))
                dfs(next, htmlParser);
    }

    string host(string url) {
        // 跳过前缀 「http://」（长度 7），截取到首个斜杠前的主机名
        int i = 7;
        string res;
        for (; i < url.size(); ++i) {
            if (url[i] == '/') break;
            res += url[i];
        }
        return res;
    }
};