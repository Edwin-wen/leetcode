// clang-format off
// ============================================================================
// 698. 划分为k个相等的子集 - 方法三：状态压缩动态规划
//
// 【算法思路】
// 将方法二的记忆化搜索改写为自底向上的状态压缩 DP，省去递归栈开销。
// 先判断总和是否能被 k 整除并求出每份目标和 s，再将 nums 升序排序。
// 定义 f[i] 表示选取状态掩码为 i 时能否合法填完前面若干个桶且最后一个桶尚未超限；cur[i] 记录状态 i 下最后一个正在填充的桶的当前和。初始化 f[0] = true, cur[0] = 0。
// 从小到大枚举状态 i：若 f[i] 为 true，则尝试将未选元素 nums[j] 加入当前桶；若 cur[i] + nums[j] > s 因升序可直接 break；否则转移到 i | (1 << j)，并更新 cur[i | (1 << j)] = (cur[i] + nums[j]) % s。最终返回 f[(1 << n) - 1]。
//
// 【图示推演】
// 示例：nums = [1, 2, 3], k = 2, s = 3
// 初始：f[000]=true, cur[000]=0
// i=000: +1 -> f[001]=true, cur[001]=1; +2 -> f[010]=true, cur[010]=2; +3 -> f[100]=true, cur[100]=0
// i=001(cur=1): +2 -> (1+2)%3=0 -> f[011]=true, cur[011]=0
// i=011(cur=0): +3 -> (0+3)%3=0 -> f[111]=true, cur[111]=0 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n * 2^n)，枚举 2^n 个掩码，每个状态至多检查 n 个元素。
// - 空间复杂度：O(2^n)，布尔数组 f 与当前桶和数组 cur 均占 2^n 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    bool canPartitionKSubsets(vector<int>& nums, int k) {
        int s = accumulate(nums.begin(), nums.end(), 0);
        if (s % k) {
            return false;
        }
        s /= k;
        sort(nums.begin(), nums.end());
        int n = nums.size();
        bool f[1 << n];
        int cur[1 << n];
        memset(f, false, sizeof(f));
        memset(cur, 0, sizeof(cur));
        // 空集状态 f[0] 可行，当前桶累计和为 0
        f[0] = 1;
        for (int i = 0; i < 1 << n; ++i) {
            if (!f[i]) {
                continue;
            }
            for (int j = 0; j < n; ++j) {
                // 升序剪枝：cur[i] + nums[j] 超过 s 时后续元素必然超限
                if (cur[i] + nums[j] > s) {
                    break;
                }
                // 若第 j 个数尚未加入状态 i，则转移到新状态 i | (1 << j)
                if ((i >> j & 1) == 0) {
                    f[i | 1 << j] = true;
                    // 更新新状态下最后一桶的余量（满 s 自动归零）
                    cur[i | 1 << j] = (cur[i] + nums[j]) % s;
                }
            }
        }
        return f[(1 << n) - 1];
    }
};