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

/**
 * // This is HtmlParser's API interface.
 * // You should not implement it, or speculate about its implementation
 * type HtmlParser struct {
 *     func GetUrls(url string) []string {}
 * }
 */

func crawl(startUrl string, htmlParser HtmlParser) []string {
	var ans []string
	vis := make(map[string]bool)
	var dfs func(url string)
	host := func(url string) string {
		// 跳过 「http://」 前缀并按斜杠切分提取主机名
		return strings.Split(url[7:], "/")[0]
	}
	dfs = func(url string) {
		// 已访问过的 URL 直接跳过，保证每个链接最多爬取一次
		if vis[url] {
			return
		}
		vis[url] = true
		ans = append(ans, url)
		for _, next := range htmlParser.GetUrls(url) {
			// 过滤异域名链接，仅对同域名邻居递归 DFS
			if host(next) == host(url) {
				dfs(next)
			}
		}
	}
	dfs(startUrl)
	return ans
}