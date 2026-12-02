// clang-format off
// ============================================================================
// 1152. 用户网站访问行为分析 - 方法一：哈希表 + 排序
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