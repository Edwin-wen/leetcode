// clang-format off
// ============================================================================
// 4066. 至多一次替换后的最大相邻相等元素对数 - 方法一：哈希表
// 【算法思路】
// 原本已经相邻且相等的元素对在任意全局替换后依然相等，直接计入基础答案 ans。
// 一次将所有 x 替换为 y 的操作，恰好使所有原本为无序对 {x, y} 的相邻位置变为相等。遍历所有相邻不等对，规范化为 (min, max) 并编码为 64 位整数 key 统计频次，取最大频次 mx 加到 ans 上即可。
// 【图示推演】
// 示例: nums = [1, 2, 3, 2]
// 相邻对遍历: (1,2) -> 不等, cnt[{1,2}]=1
//            (2,3) -> 不等, cnt[{2,3}]=1
//            (3,2) -> 规范化为 {2,3}, cnt[{2,3}]=2 (mx=2)
// 基础相等对 ans=0, 最大新增 mx=2 -> 返回 0 + 2 = 2
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxEqualAdjacentPairs(vector<int>& nums) {
        unordered_map<long long, int> cnt;
        int ans = 0, mx = 0;

        for (int i = 0; i + 1 < nums.size(); i++) {
            int x = nums[i], y = nums[i + 1];
            // 原本相邻且相等的对在任意替换后仍保持相等，计入 ans
            if (x == y) {
                ans++;
            } else {
                if (x > y) {
                    swap(x, y);
                }
                // 将无序对 (min, max) 压缩为 64 位整数作为哈希键
                long long key = ((long long) x << 30) | y;
                // 统计该无序相邻对出现次数并维护最大可新增对数 mx
                mx = max(mx, ++cnt[key]);
            }
        }
        ans += mx;
        return ans;
    }
};