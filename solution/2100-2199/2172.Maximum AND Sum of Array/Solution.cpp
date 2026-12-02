// clang-format off
// ============================================================================
// 2172. 数组的最大与和 - 方法一：状态压缩 + 动态规划
//
// 【算法思路】
// 每个篮子至多放 2 个数，可将 numSlots 个篮子拆成 m = 2 * numSlots 个容量为 1 的槽位，槽位 j 对应的篮子编号为 j / 2 + 1。
// 定义 f[i] 表示已占用槽位集合为二进制掩码 i 时的最大与和：记 i 中 1 的个数为 cnt，若 cnt <= n，则前 cnt 个数已放入这 cnt 个槽位。枚举 i 中为 1 的每一位 j，表示将 nums[cnt - 1] 放入槽位 j，从 f[i ^ (1 << j)] 转移并加上 (nums[cnt - 1] & (j / 2 + 1))。
//
// 【图示推演】
// 以 nums = [1, 2], numSlots = 2 (m = 4 个槽位，编号 1,1,2,2) 为例：
//   cnt=1 (放 nums[0]=1)：f[0001]=1&1=1, f[0100]=1&2=0
//   cnt=2 (放 nums[1]=2)：
//     f[0101] = max(f[0001]+(2&2), f[0100]+(2&1)) = max(1+2, 0+0) = 3
//   所有状态最大值为 3
//
// 【复杂度分析】
// - 时间复杂度：O(k * 4^k)，其中 k = numSlots，共 2^(2k) = 4^k 个状态，每个状态枚举 2k 个槽位。
// - 空间复杂度：O(4^k)，用于存储状态压缩 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumANDSum(vector<int>& nums, int numSlots) {
        int n = nums.size();
        // 将每个容量为 2 的篮子拆成 2 个单容量槽位，共 m = 2*numSlots 个
        int m = numSlots << 1;
        int f[1 << m];
        memset(f, 0, sizeof(f));
        for (int i = 0; i < 1 << m; ++i) {
            // 统计当前掩码已占用槽位数 cnt，对应正在放置 nums[cnt-1]
            int cnt = __builtin_popcount(i);
            if (cnt > n) {
                continue;
            }
            for (int j = 0; j < m; ++j) {
                if (i >> j & 1) {
                    // 枚举最后占用的槽位 j，对应篮子编号 j/2+1，更新最大与和
                    f[i] = max(f[i], f[i ^ (1 << j)] + (nums[cnt - 1] & (j / 2 + 1)));
                }
            }
        }
        return *max_element(f, f + (1 << m));
    }
};