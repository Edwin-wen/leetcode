// clang-format off
// ============================================================================
// 2217. 找到指定长度的回文数 - 方法一：构造前半部分
// 【算法思路】
// 长度为 intLength 的正回文数由其前半部分（长度 l = ceil(intLength / 2)）唯一决定，且按前半部分大小严格递增。不含前导 0 的前半部分取值范围为 [10^(l-1), 10^l - 1]。
// 对于第 q 小的查询，前半部分为 v = 10^(l-1) + q - 1；若 v > 10^l - 1 说明不存在对应回文数，返回 -1。否则将 v 镜像拼接到尾部即可（当 intLength 为奇数时，反转部分需去掉最中间重复的那一位）。
// 【图示推演】
// 以 queries = [1, 2, 90], intLength = 3 为例：
// 前半长度 l = (3 + 1) / 2 = 2，范围 [10, 99]
// q = 1  -> v = 10 -> 镜像去掉中间位 '0' 得 「10」+「1」 = 101
// q = 2  -> v = 11 -> 镜像去掉中间位 '1' 得 「11」+「1」 = 111
// q = 90 -> v = 99 -> 镜像去掉中间位 '9' 得 「99」+「9」 = 999
// 【复杂度分析】
// 时间复杂度：O(m * intLength)，其中 m 为 queries 长度，每次查询构造长度为 intLength 的回文数。
// 空间复杂度：O(intLength)（不计返回结果数组空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<long long> kthPalindrome(vector<int>& queries, int intLength) {
        // 计算回文数前半部分的长度 l 及合法起止范围 [start, end]
        int l = (intLength + 1) >> 1;
        long long start = pow(10, l - 1), end = pow(10, l) - 1;
        vector<long long> ans;
        for (int& q : queries) {
            // 第 q 小回文数的前半部分为 start + q - 1，越界则返回 -1
            long long v = start + q - 1;
            if (v > end) {
                ans.push_back(-1);
                continue;
            }
            string s = to_string(v);
            string s1 = s;
            reverse(s1.begin(), s1.end());
            // 将前半部分反转后拼接（奇数长度跳过中间位）
            s += s1.substr(intLength % 2);
            ans.push_back(stoll(s));
        }
        return ans;
    }
};