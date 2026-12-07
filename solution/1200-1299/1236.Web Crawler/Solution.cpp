// clang-format off
// ============================================================================
// 1236. 网络爬虫 - 方法一：深度优先搜索 + 哈希去重
//
// 【题目描述】
// 给定一个网址 startUrl 和一个接口 HtmlParser ，请你实现一个网络爬虫，以实现爬取同 startUrl 拥有相同 域名 的全部链接。
//
// 该爬虫得到的全部网址可以 任何顺序 返回结果。
//
// 你的网络爬虫应当按照如下模式工作：
//
// - 自页面 startUrl 开始爬取
//
// - 调用 HtmlParser.getUrls(url) 来获得给定 url 网址中的全部链接
//
// - 同一个链接最多只爬取一次
//
// - 只浏览 域名 与 startUrl 相同 的链接集合
//
// [图示见题面]
//
// 如上所示的一个网址，其域名为 example.org。简单起见，你可以假设所有的网址都采用 http协议 并没有指定 端口。例如，网址 http://leetcode.com/problems 和 http://leetcode.com/contest 是同一个域名下的，而网址 http://example.org/test 和 http://example.com/abc 是不在同一域名下的。
//
// HtmlParser 接口定义如下：
//
// interface HtmlParser {
//  // 返回给定 url 对应的页面中的全部 url 。
// public List<String> getUrls(String url);
// }
//
// 下面是两个实例，用以解释该问题的设计功能，对于自定义测试，你可以使用三个变量 urls, edges 和 startUrl。注意在代码实现中，你只可以访问 startUrl ，而 urls 和 edges 不可以在你的代码中被直接访问。
//
// 注意：将尾随斜线“/”的相同网址视为不同的网址。例如，“http://news.yahoo.com” 和 “http://news.yahoo.com/” 是不同的网址。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：
// urls = [
// "http://news.yahoo.com",
// "http://news.yahoo.com/news",
// "http://news.yahoo.com/news/topics/",
// "http://news.google.com",
// "http://news.yahoo.com/us"
// ]
// edges = [[2,0],[2,1],[3,2],[3,1],[0,4]]
// startUrl = "http://news.yahoo.com/news/topics/"
// 输出：[
// "http://news.yahoo.com",
// "http://news.yahoo.com/news",
// "http://news.yahoo.com/news/topics/",
// "http://news.yahoo.com/us"
// ]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：
// urls = [
// "http://news.yahoo.com",
// "http://news.yahoo.com/news",
// "http://news.yahoo.com/news/topics/",
// "http://news.google.com"
// ]
// edges = [[0,2],[2,1],[3,2],[3,1],[3,0]]
// startUrl = "http://news.google.com"
// 输出：["http://news.google.com"]
// 解释：startUrl 链接到所有其他不共享相同域名的页面。
//
// 提示：
//
// - 1 <= urls.length <= 1000
//
// - 1 <= urls[i].length <= 300
//
// - startUrl 为 urls 中的一个。
//
// - 域名的长为1到63个字符（包括点），只能包含从‘a’到‘z’的ASCII字母、‘0’到‘9’的数字以及连字符即减号（‘-’）。
//
// - 域名不会以连字符即减号（‘-’）开头或结尾。
//
// - 关于域名有效性的约束可参考: https://en.wikipedia.org/wiki/Hostname#Restrictions_on_valid_hostnames
//
// - 你可以假定url库中不包含重复项。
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