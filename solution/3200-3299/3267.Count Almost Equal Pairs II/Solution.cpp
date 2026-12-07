// clang-format off
// ============================================================================
// 3267. 统计近似相等数对 II - 方法一：排序 + 枚举
// 【算法思路】
// 与 I 相同，先将 nums 升序排序以保证大数交换产生前导零后能匹配到已遍历的较小数。
// 由于允许至多两次交换，对当前元素 x 的十进制串：先枚举第一对数位 (i, j) 交换并记录可达整数，再在其基础上枚举第二对数位 (p, q)（从 i+1 起避免重复枚举）交换并记录，全部存入去重集合 vis，最后累加 vis 中各值在计数表 cnt 中的频次。
// 【图示推演】
// 以 nums = [213, 1023, 2130, 2310]（已排序）为例：
// x=213 -> cnt={213:1}
// x=1023 -> 两次交换可得 0213=213，命中 cnt[213] -> ans += 1
// x=2310 -> 一次交换得 2130，两次交换得 1023 与 213 -> 命中 3 个，总计 4 对。
// 【复杂度分析】
// 时间复杂度 O(n (log n + log^5 M))，空间复杂度 O(n + log^4 M)，其中 M = max(nums)。
// ============================================================================
// clang-format on

class Solution {
public:
    int countPairs(vector<int>& nums) {
        // 升序排序保证较小数先入表，大数交换出前导零时可匹配
        sort(nums.begin(), nums.end());
        int ans = 0;
        unordered_map<int, int> cnt;

        for (int x : nums) {
            unordered_set<int> vis = {x};
            string s = to_string(x);

            for (int j = 0; j < s.length(); ++j) {
                for (int i = 0; i < j; ++i) {
                    // 枚举第一次数位交换 (i, j) 并记录可达值
                    swap(s[i], s[j]);
                    vis.insert(stoi(s));
                    for (int q = i + 1; q < s.length(); ++q) {
                        for (int p = i + 1; p < q; ++p) {
                            // 在第一次交换基础上枚举第二次数位交换 (p, q) 收集全部可达值
                            swap(s[p], s[q]);
                            vis.insert(stoi(s));
                            swap(s[p], s[q]);
                        }
                    }
                    swap(s[i], s[j]);
                }
            }

            for (int y : vis) {
                ans += cnt[y];
            }
            cnt[x]++;
        }

        return ans;
    }
};
