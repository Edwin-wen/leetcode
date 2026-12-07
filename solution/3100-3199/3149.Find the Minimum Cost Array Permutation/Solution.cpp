// clang-format off
// ============================================================================
// 3149. 找出分数最低的排列 - 方法一：状态压缩 + 记忆化搜索
//
// 【算法思路】
// 排列的分数由相邻项 |perm[i] - nums[perm[i+1]]| 及首尾闭合项组成，循环移位不改变总分数。
// 由于要求返回字典序最小的排列，首位必然固定为 0；其余位置用二进制状态 mask 表示已选数字集合，pre 表示上一个数字。
// 定义 dfs(mask, pre) 为当前状态下补全剩余位置的最小代价，再通过 g(mask, pre) 按字典序从小到大回溯构造最优排列。
//
// 【图示推演】
// 以 nums = [1, 0, 2] 为例（固定 perm[0] = 0，初始 mask = 001₂, pre = 0）：
//   dfs(001₂, 0):
//     ├─ 选 cur=1: |0 - nums[1]| + dfs(011₂, 1) = |0-0| + |1-nums[2]| + |2-nums[0]| = 0 + 1 + 1 = 2
//     └─ 选 cur=2: |0 - nums[2]| + dfs(101₂, 2) = |0-2| + |2-nums[1]| + |1-nums[0]| = 2 + 2 + 0 = 4
//   最优值为 2，g(001₂, 0) 优先选择 cur=1 -> cur=2，构造出字典序最小排列 [0, 1, 2]。
//
// 【复杂度分析】
// 时间复杂度：O(n^2 * 2^n)，状态数为 O(n * 2^n)，每个状态枚举 O(n) 个转移。
// 空间复杂度：O(n * 2^n)，用于存储记忆化数组与递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> findPermutation(vector<int>& nums) {
        int n = nums.size();
        vector<int> ans;
        int f[1 << n][n];
        memset(f, -1, sizeof(f));
        function<int(int, int)> dfs = [&](int mask, int pre) {
            // 所有数字已选完，补上最后一个元素回到首位 0 的闭合边代价
            if (mask == (1 << n) - 1) {
                return abs(pre - nums[0]);
            }
            int* res = &f[mask][pre];
            if (*res != -1) {
                return *res;
            }
            *res = INT_MAX;
            for (int cur = 1; cur < n; ++cur) {
                // 枚举尚未被选取的数字 cur 作为下一个排列元素
                if (mask >> cur & 1 ^ 1) {
                    *res = min(*res, abs(pre - nums[cur]) + dfs(mask | 1 << cur, cur));
                }
            }
            return *res;
        };
        function<void(int, int)> g = [&](int mask, int pre) {
            ans.push_back(pre);
            if (mask == (1 << n) - 1) {
                return;
            }
            int res = dfs(mask, pre);
            for (int cur = 1; cur < n; ++cur) {
                if (mask >> cur & 1 ^ 1) {
                    // 按从小到大顺序找到首个能达到最优值的转移，保证字典序最小
                    if (abs(pre - nums[cur]) + dfs(mask | 1 << cur, cur) == res) {
                        g(mask | 1 << cur, cur);
                        break;
                    }
                }
            }
        };
        g(1, 0);
        return ans;
    }
};