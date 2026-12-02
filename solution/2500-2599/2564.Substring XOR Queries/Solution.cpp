// clang-format off
// ============================================================================
// 2564. 子字符串异或查询 - 方法一：预处理 + 枚举
//
// 【算法思路】
// 由 val ^ first == second 等价于 val == first ^ second，每次查询只需寻找二进制值等于 val 的最短且最靠左的子串。
// 由于查询值不超过 32 位整型范围，任意有效子串长度不超过 32。
// 枚举每个起点 i，向右最多延伸 32 位累加二进制值 x：若 x 首次出现则记录区间 [i, i+j] 到哈希表 d；
// 若某起点首字符为 '0'（x == 0），记录单字符 '0' 后立即 break，防止带前导零的更长子串覆盖更短表示。
// 预处理完成后，每个查询 O(1) 查表即可。
//
// 【图示推演】
// 以 s = 「101101」, queries = [[0,5], [1,2]] 为例：
//   i=0 ('1'): x=1 -> [0,0], x=2 -> [0,1], x=5 -> [0,2], ...
//   i=1 ('0'): x=0 -> [1,1]，随后 x==0 立即 break
//   i=2 ('1'): x=1(已有), x=3 -> [2,3], ...
//   查询 [0,5]: val=5 -> [0,2]；查询 [1,2]: val=3 -> [2,3]。
//
// 【复杂度分析】
// 时间复杂度：O(n log M + m)，其中 n 为 s 长度，m 为查询数，M = 2^31 - 1，每个起点最多枚举 32 位。
// 空间复杂度：O(n log M)，哈希表 d 最多存储 O(n log M) 个键值对。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> substringXorQueries(string s, vector<vector<int>>& queries) {
        unordered_map<int, vector<int>> d;
        int n = s.size();
        for (int i = 0; i < n; ++i) {
            int x = 0;
            for (int j = 0; j < 32 && i + j < n; ++j) {
                // 左移一位并拼入当前二进制位，得到子串 s[i..i+j] 的数值
                x = x << 1 | (s[i + j] - '0');
                if (!d.count(x)) {
                    d[x] = {i, i + j};
                }
                // 遇到前导 '0' 在记录 0 后立即终止，避免更长的等价前导零串
                if (x == 0) {
                    break;
                }
            }
        }
        vector<vector<int>> ans;
        for (auto& q : queries) {
            int first = q[0], second = q[1];
            // 利用异或自反性求出目标值 val = first ^ second 并查表
            int val = first ^ second;
            if (d.count(val)) {
                ans.emplace_back(d[val]);
            } else {
                ans.push_back({-1, -1});
            }
        }
        return ans;
    }
};