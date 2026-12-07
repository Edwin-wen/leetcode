// clang-format off
// ============================================================================
// 1152. 用户网站访问行为分析 - 方法一：哈希表 + 排序
// 【题目描述】
// 给定两个字符串数组 username 和 website 和一个整数数组 timestamp 。给定的数组长度相同，其中元组 [username[i], website[i], timestamp[i]] 表示用户 username[i] 在时间 timestamp[i] 访问了网站 website[i] 。
//
// 访问模式 是包含三个网站的列表(不一定是完全不同的)。
//
// - 例如，["home"， "away"， "love"]， ["leetcode"， "love"， "leetcode"]，和 ["luffy"， "luffy"， "luffy"] 都是模式。
//
// 一种 访问模式 的 得分 是访问该模式中所有网站的用户数量，这些网站在该模式中出现的顺序相同。
//
// - 例如，如果模式是 [“home”，“away”，“love”] ，那么分数就是用户数量 x , x 访问了 “home” ，然后访问了 “away” ，然后访问了 “love” 。
//
// - 同样，如果模式是 ["leetcode"， "love"， "leetcode"] ，那么分数就是用户数量 x ，使得 x 访问了"leetcode"，然后访问了 "love" ，之后又访问了 "leetcode" 。
//
// - 另外，如果模式是 [“luffy”，“luffy”，“luffy”] ，那么分数就是用户数量 x ，使得 x 就可以在不同的时间戳上访问 “luffy” 三次。
//
// 返回 得分 最大的 访问模式 。如果有多个访问模式具有相同的最大分数，则返回字典序最小的。
//
// 请注意，模式中的网站不需要连续访问，只需按照模式中出现的顺序访问即可。
//
// 示例 1：
//
// 输入：username = ["joe","joe","joe","james","james","james","james","mary","mary","mary"], timestamp = [1,2,3,4,5,6,7,8,9,10], website = ["home","about","career","home","cart","maps","home","home","about","career"]
// 输出：["home","about","career"]
// 解释：本例中的元组是:
// ["joe","home",1],["joe","about",2],["joe","career",3],["james","home",4],["james","cart",5],["james","maps",6],["james","home",7],["mary","home",8],["mary","about",9] 和 ["mary","career",10]。
// 模式 ("home", "about", "career") 的得分为 2（joe 和 mary）。
// 模式 ("home", "cart", "maps") 的得分为 1 (james).
// 模式 ("home", "cart", "home") 的得分为 1 (james).
// 模式 ("home", "maps", "home") 的得分为 1 (james).
// 模式 ("cart", "maps", "home") 的得分为 1 (james).
// 模式 ("home", "home", "home") 的得分为 0(没有用户访问过 home 3次)。
//
// 示例 2：
//
// 输入: username = ["ua","ua","ua","ub","ub","ub"], timestamp = [1,2,3,4,5,6], website = ["a","b","a","a","b","c"]
// 输出: ["a","b","a"]
//
// 提示：
//
// - 3 <= username.length <= 50
//
// - 1 <= username[i].length <= 10
//
// - timestamp.length == username.length
//
// - 1 <= timestamp[i] <= 10^9
//
// - website.length == username.length
//
// - 1 <= website[i].length <= 10
//
// - username[i] 和 website[i] 都只含小写字符
//
// - 它保证至少有一个用户访问了至少三个网站
//
// - 所有元组 [username[i]， timestamp[i]， website[i] 均 不重复
//
// 【算法思路】
// 将所有访问记录按用户分组并按时间戳升序排序，得到每个用户的有序访问序列。
// 对每个访问次数 ≥ 3 的用户，三重循环枚举其所有有序三元组并用集合去重（同一用户对同一模式只计 1 分），最后汇总所有用户的模式得分，取分最高且字典序最小的模式。
// 【图示推演】
// 假设用户 joe 访问序列（按时间戳排序后）为 [home, about, career]：
//   1. 枚举三元组并去重 -> {(home, about, career)}
//   2. 累加到全局计数器 cnt[(home, about, career)] += 1
//   3. 遍历 cnt，按「得分降序、字典序升序」选出最优三元组。
// 【复杂度分析】
// 时间复杂度：O(n^3)，最坏情况下单用户访问 n 次需枚举 O(n^3) 个三元组；空间复杂度：O(n^3)。
// ============================================================================
// clang-format on

class Solution {
    public List<String> mostVisitedPattern(String[] username, int[] timestamp, String[] website) {
        Map<String, List<Node>> d = new HashMap<>();
        int n = username.length;
        for (int i = 0; i < n; ++i) {
            String user = username[i];
            int ts = timestamp[i];
            String site = website[i];
            // 按用户分组保存访问节点
            d.computeIfAbsent(user, k -> new ArrayList<>()).add(new Node(user, ts, site));
        }
        Map<String, Integer> cnt = new HashMap<>();
        for (var sites : d.values()) {
            int m = sites.size();
            Set<String> s = new HashSet<>();
            if (m > 2) {
                // 按时间戳升序排列该用户的访问记录
                Collections.sort(sites, (a, b) -> a.ts - b.ts);
                for (int i = 0; i < m - 2; ++i) {
                    for (int j = i + 1; j < m - 1; ++j) {
                        for (int k = j + 1; k < m; ++k) {
                            // 三重循环枚举有序三元组并去重
                            s.add(sites.get(i).site + "," + sites.get(j).site + ","
                                + sites.get(k).site);
                        }
                    }
                }
            }
            for (String t : s) {
                cnt.put(t, cnt.getOrDefault(t, 0) + 1);
            }
        }
        int mx = 0;
        String t = "";
        for (var e : cnt.entrySet()) {
            // 挑选得分最高且字典序最小的访问模式
            if (mx < e.getValue() || (mx == e.getValue() && e.getKey().compareTo(t) < 0)) {
                mx = e.getValue();
                t = e.getKey();
            }
        }
        return Arrays.asList(t.split(","));
    }
}

class Node {
    String user;
    int ts;
    String site;

    Node(String user, int ts, String site) {
        this.user = user;
        this.ts = ts;
        this.site = site;
    }
}