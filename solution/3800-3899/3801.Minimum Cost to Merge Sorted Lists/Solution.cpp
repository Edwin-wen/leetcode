// clang-format off
// ============================================================================
// 3801. 合并有序列表的最小成本 - 方法一：状态压缩动态规划
// 【算法思路】
// 任意子集 i 合并后的总长度 cnt[i] 和左中位数 med[i] 仅由子集本身决定，与合并顺序无关。
// 先收集所有去重排序后的候选值 vals；对每个非空子集 i，通过二分 vals 并在各有序列表中用 upper_bound 统计 <= vals[mid] 的元素总数，求出第 (cnt[i] + 1) / 2 小的元素即 med[i]。
// 定义 f[i] 表示将子集 i 合并为一个列表的最小代价：单元素集合 f[i] = 0；否则枚举 i 的非空真子集 j（令 k = i ^ j，取 j <= k 去重），状态转移为 f[i] = min(f[j] + f[k] + |med[j] - med[k]|) + cnt[i]。
// 【图示推演】
// 以 lists = [[1,3,5], [2,4], [6,7,8]] 为例（二进制位 0, 1, 2）：
// 单集: f[001]=0(med=3), f[010]=0(med=2), f[100]=0(med=7)
// 合并 {0,1} -> f[011] = 0 + 0 + |3-2| + 5 = 6, med[011] = 3
// 合并 {0,1} 与 {2} -> f[111] = f[011] + f[100] + |3-7| + 8 = 6 + 0 + 4 + 8 = 18
// 【复杂度分析】
// 时间复杂度：O(3^n + 2^n * n * log V * log L)，其中 n <= 12 为列表数，V 为不同元素个数，L 为单列表最大长度。
// 空间复杂度：O(2^n + V)，用于存储子集长度、中位数与 DP 数组。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minMergeCost(vector<vector<int>>& lists) {
        int n = lists.size();
        vector<int> vals;
        for (auto& v : lists) {
            vals.insert(vals.end(), v.begin(), v.end());
        }
        sort(vals.begin(), vals.end());
        vals.erase(unique(vals.begin(), vals.end()), vals.end());

        vector<int> cnt(1 << n);
        vector<int> med(1 << n);
        for (int i = 1; i < 1 << n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (i >> j & 1) {
                    cnt[i] += lists[j].size();
                }
            }
            int need = (cnt[i] + 1) / 2;
            int l = 0, r = vals.size() - 1;
            // 在有序去重值域 vals 上二分查找子集 i 的左中位数
            while (l < r) {
                int mid = (l + r) >> 1;
                int le = 0;
                for (int b = i; b; b &= b - 1) {
                    int id = __builtin_ctz(b);
                    // 利用 upper_bound 统计子集各列表中 <= vals[mid] 的元素个数
                    le += upper_bound(lists[id].begin(), lists[id].end(), vals[mid]) - lists[id].begin();
                    if (le >= need) {
                        break;
                    }
                }
                if (le >= need) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            med[i] = vals[l];
        }

        vector<long long> f(1 << n, 1e18);
        for (int i = 1; i < 1 << n; ++i) {
            if (__builtin_popcount(i) == 1) {
                f[i] = 0;
                continue;
            }
            // 枚举子集 i 的非空真子集 j 与补集 k，按状压 DP 转移
            for (int j = (i - 1) & i; j; j = (j - 1) & i) {
                int k = i ^ j;
                if (j <= k) {
                    f[i] = min(f[i], f[j] + f[k] + abs(med[j] - med[k]));
                }
            }
            // 最后一次合并的长度代价恒为 cnt[i]
            f[i] += cnt[i];
        }
        return f[(1 << n) - 1];
    }
};
