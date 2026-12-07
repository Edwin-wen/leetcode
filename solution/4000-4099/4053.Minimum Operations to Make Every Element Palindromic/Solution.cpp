// clang-format off
// ============================================================================
// 4053. 使每个元素变为回文数的最少操作次数 - 方法一：预处理回文数 + 二分查找
// 【算法思路】
// 每次操作加 2 或减 2 不改变奇偶性，且各元素相互独立，因此每个 x 只需变为最近的同奇偶正回文数 p，操作次数为 |x - p| / 2。
// 枚举前缀 1..10^5 分别镜像拼接偶数长度与奇数长度回文数，按奇偶分组排序。查询时在同奇偶有序表中二分首个 >= x 的回文，与前驱回文比较取最小距离除以 2 累加。
// 【图示推演】
// 预处理分组: ps[0](偶回文) = [2, 4, 6, 8, 22, 44, ...], ps[1](奇回文) = [1, 3, ..., 121, 131, ...]
// 示例: nums = [10, 12, 14, 16] (均为偶数，查 ps[0])
// x=10: 前驱8(差2), 后继22(差12) -> min=2 -> 2/2 = 1 次
// x=12: 前驱8(差4), 后继22(差10) -> min=4 -> 4/2 = 2 次
// x=14: 前驱8(差6), 后继22(差8) -> 3次; x=16: 后继22(差6) -> 3次, 总计 9 次
// 【复杂度分析】
// 时间复杂度：预处理 O(M log M)，查询 O(n log M)；空间复杂度：O(M)，M 约 2*10^5。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minOperations(vector<int>& nums) {
        // 按奇偶性分组缓存预处理得到的所有正回文数
        static vector<long long> ps[2];
        if (ps[0].empty()) {
            for (long long i = 1; i <= 100000; ++i) {
                string s = to_string(i);
                string t1 = s;
                reverse(t1.begin(), t1.end());
                string t2 = s.substr(0, s.size() - 1);
                reverse(t2.begin(), t2.end());
                // 拼接偶数位与奇数位回文数并按奇偶分组存入
                long long x = stoll(s + t1);
                ps[x & 1].push_back(x);
                long long y = stoll(s + t2);
                ps[y & 1].push_back(y);
            }
            sort(ps[0].begin(), ps[0].end());
            sort(ps[1].begin(), ps[1].end());
        }
        long long ans = 0;
        for (int x : nums) {
            auto& p = ps[x & 1];
            // 在同奇偶回文表中二分查找首个不小于 x 的回文
            auto it = lower_bound(p.begin(), p.end(), x);
            long long t = LLONG_MAX;
            if (it != p.end()) {
                t = *it - x;
            }
            if (it != p.begin()) {
                t = min(t, (long long) x - *prev(it));
            }
            // 取左右最近同奇偶回文的最小距离并除以 2 累加
            ans += t / 2;
        }
        return ans;
    }
};
