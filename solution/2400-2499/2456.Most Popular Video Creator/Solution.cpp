// clang-format off
// ============================================================================
// 2456. 最流行的视频创作者 - 方法一：哈希表
//
// 【算法思路】
// 使用两个哈希表：cnt[c] 累计创作者 c 的总播放量（注意总播放量可能超过 32 位整型上限，需使用 64 位整数），d[c] 记录创作者 c 播放量最高（播放量相同时视频 id 字典序最小）的视频下标。
// 遍历所有视频同步更新 cnt 和 d；随后找出所有创作者中的最大总播放量 mx，最后收集所有满足 cnt[c] == mx 的 [c, ids[d[c]]] 即可。
//
// 【图示推演】
// 示例：creators = [「alice」,「bob」,「alice」,「chris」], ids = [「one」,「two」,「three」,「four」], views = [5,10,5,4]
// 聚合结果: cnt = {alice:10, bob:10, chris:4}
// 最优视频: d[alice]=0(「one」<「three」), d[bob]=1(「two」), d[chris]=3
// 最大流行度 mx = 10 -> 返回 [[「alice」,「one」], [「bob」,「two」]]
//
// 【复杂度分析】
// - 时间复杂度：O(n * L)，其中 n 为视频数，L 为字符串平均长度（哈希与比较开销）。
// - 空间复杂度：O(n * L)，两个哈希表存储创作者映射。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<string>> mostPopularCreator(vector<string>& creators, vector<string>& ids, vector<int>& views) {
        unordered_map<string, long long> cnt;
        unordered_map<string, int> d;
        int n = ids.size();
        for (int k = 0; k < n; ++k) {
            auto c = creators[k], id = ids[k];
            int v = views[k];
            // 用 long long 累加每位创作者的总播放量防止溢出
            cnt[c] += v;
            // 维护该创作者播放量最高、并列时 id 字典序最小的视频下标
            if (!d.count(c) || views[d[c]] < v || (views[d[c]] == v && ids[d[c]] > id)) {
                d[c] = k;
            }
        }
        long long mx = 0;
        for (auto& [_, x] : cnt) {
            mx = max(mx, x);
        }
        vector<vector<string>> ans;
        for (auto& [c, x] : cnt) {
            // 收集所有总播放量达到最大值 mx 的创作者及其代表视频
            if (x == mx) {
                ans.push_back({c, ids[d[c]]});
            }
        }
        return ans;
    }
};