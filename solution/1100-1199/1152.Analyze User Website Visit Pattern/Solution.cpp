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
public:
    vector<string> mostVisitedPattern(vector<string>& username, vector<int>& timestamp, vector<string>& website) {
        unordered_map<string, vector<pair<int, string>>> d;
        int n = username.size();
        for (int i = 0; i < n; ++i) {
            auto user = username[i];
            int ts = timestamp[i];
            auto site = website[i];
            // 按用户归类其 (时间戳, 网站) 访问记录
            d[user].emplace_back(ts, site);
        }
        unordered_map<string, int> cnt;
        for (auto& [_, sites] : d) {
            int m = sites.size();
            unordered_set<string> s;
            if (m > 2) {
                // 按时间戳升序排列该用户的访问记录
                sort(sites.begin(), sites.end());
                for (int i = 0; i < m - 2; ++i) {
                    for (int j = i + 1; j < m - 1; ++j) {
                        for (int k = j + 1; k < m; ++k) {
                            // 枚举有序三元组并存入集合去重
                            s.insert(sites[i].second + "," + sites[j].second + "," + sites[k].second);
                        }
                    }
                }
            }
            for (auto& t : s) {
                cnt[t]++;
            }
        }
        int mx = 0;
        string t;
        for (auto& [p, v] : cnt) {
            // 优先选得分更高的模式，得分相同时选字典序更小的
            if (mx < v || (mx == v && t > p)) {
                mx = v;
                t = p;
            }
        }
        return split(t, ',');
    }

    vector<string> split(string& s, char c) {
        vector<string> res;
        stringstream ss(s);
        string t;
        while (getline(ss, t, c)) {
            res.push_back(t);
        }
        return res;
    }
};