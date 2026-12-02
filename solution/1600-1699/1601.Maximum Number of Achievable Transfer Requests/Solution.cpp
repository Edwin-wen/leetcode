// clang-format off
// ============================================================================
// 1601. 最多可达成的换楼请求数目 - 方法一：二进制枚举
//
// 【算法思路】
// 请求总数 m <= 16，可用一个 m 位二进制掩码 mask 表示采纳哪些请求：第 i 位为 1 表示采纳第 i 条请求，为 0 表示不采纳。
// 一个请求子集可行当且仅当每栋楼的员工净变化量均为 0（迁出减 1、迁入加 1 后全部为 0）。
// 枚举 mask ∈ [0, 2^m)，先统计其二进制中 1 的个数 cnt；仅当 cnt > ans 时才校验每栋楼的净变化是否全为 0，若可行则更新 ans = cnt。
//
// 【图示推演】
// 以 n = 3, requests = [[0,1], [1,2], [2,0], [0,2]] 为例（m = 4）：
//   mask = 0111 (选前 3 条请求, cnt = 3):
//     [0,1]: cnt[0]=-1, cnt[1]=+1
//     [1,2]: cnt[1]=0,  cnt[2]=+1
//     [2,0]: cnt[2]=0,  cnt[0]=0 -> 全为 0，可行！更新 ans = 3
//   mask = 1111 (cnt = 4): cnt[0]=-1, cnt[2]=+1 -> 不可行
//   最终返回 ans = 3。
//
// 【复杂度分析】
// 时间复杂度：O(2^m * (m + n))，共枚举 2^m 个掩码，每次校验耗时 O(m + n)。
// 空间复杂度：O(n)，用于记录每栋楼的净变化数组 cnt。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumRequests(int n, vector<vector<int>>& requests) {
        int m = requests.size();
        int ans = 0;
        auto check = [&](int mask) -> bool {
            int cnt[n];
            memset(cnt, 0, sizeof(cnt));
            for (int i = 0; i < m; ++i) {
                if (mask >> i & 1) {
                    // 统计被选中请求对迁出楼和迁入楼的净人数变化
                    int f = requests[i][0], t = requests[i][1];
                    --cnt[f];
                    ++cnt[t];
                }
            }
            for (int v : cnt) {
                // 存在净变化非零的楼则该子集不可行
                if (v) {
                    return false;
                }
            }
            return true;
        };
        for (int mask = 0; mask < 1 << m; ++mask) {
            int cnt = __builtin_popcount(mask);
            // 剪枝：仅当选中请求数优于当前答案时才执行校验
            if (ans < cnt && check(mask)) {
                ans = cnt;
            }
        }
        return ans;
    }
};