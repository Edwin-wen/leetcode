// clang-format off
// ============================================================================
// 3480. 删除一个冲突对后最大子数组数目 - 方法一：枚举 + 维护最小与次小值
// 【算法思路】
// 将每个冲突对整理为 a < b 并按左端点分组存入 g[a]。倒序枚举子数组左端点 a（从 n 到 1），维护所有满足 x >= a 的冲突右端点的最小值 b1 和次小值 b2（初始均为 n + 1）。
// 不删除任何冲突对时，以 a 为左端点的合法子数组右端点不能触及 b1，因此贡献为 b1 - a，累加到基础答案 ans。
// 若删除恰好导致当前最小值 b1 的那个冲突对，则左端点 a 的右端点上界可放宽至次小值 b2，额外增加 b2 - b1 个合法子数组；将这些增量按 b1 累加到 cnt[b1]，最终答案为 ans + max(cnt)。
// 【图示推演】
// 以 n = 4, conflictingPairs = [[2,3], [1,4]] 为例（g[1]=[4], g[2]=[3]）：
//   初始：b1 = 5, b2 = 5, ans = 0, cnt = [0..0]
//   a=4: g[4]=[]  -> b1=5, b2=5 -> ans += 5-4=1, cnt[5]+=0
//   a=3: g[3]=[]  -> b1=5, b2=5 -> ans += 5-3=2 (ans=3)
//   a=2: g[2]=[3] -> b1=3, b2=5 -> ans += 3-2=1 (ans=4), cnt[3] += 5-3=2
//   a=1: g[1]=[4] -> b1=3, b2=4 -> ans += 3-1=2 (ans=6), cnt[3] += 4-3=1 (cnt[3]=3)
//   最大增量 add = cnt[3] = 3（删 [2,3]） -> 总答案 = 6 + 3 = 9。
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 m 为冲突对数量，倒序扫描每个位置与每条冲突对各一次。
// 空间复杂度：O(n + m)，用于存储按左端点分组的冲突列表 g 与增量数组 cnt。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxSubarrays(int n, vector<vector<int>>& conflictingPairs) {
        vector<vector<int>> g(n + 1);
        for (auto& pair : conflictingPairs) {
            int a = pair[0], b = pair[1];
            if (a > b) {
                swap(a, b);
            }
            // 规范化冲突对为 a < b，按较小端点 a 分组存储冲突右端点 b
            g[a].push_back(b);
        }

        vector<long long> cnt(n + 2, 0);
        long long ans = 0, add = 0;
        int b1 = n + 1, b2 = n + 1;

        for (int a = n; a > 0; --a) {
            for (int b : g[a]) {
                // 倒序扫描过程中维护后缀冲突右端点的最小值 b1 与次小值 b2
                if (b < b1) {
                    b2 = b1;
                    b1 = b;
                } else if (b < b2) {
                    b2 = b;
                }
            }
            // 不删冲突对时，以 a 为左端点的合法子数组个数为 b1 - a
            ans += b1 - a;
            // 若删去产生 b1 的冲突对，右端点可延伸至 b2，将增量累加至 cnt[b1]
            cnt[b1] += b2 - b1;
            add = max(add, cnt[b1]);
        }

        ans += add;
        return ans;
    }
};
