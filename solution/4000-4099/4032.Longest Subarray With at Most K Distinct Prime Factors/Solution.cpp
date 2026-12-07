// clang-format off
// ============================================================================
// 4032. 至多 K 个不同质因数集合的最长子数组 - 方法一：预处理 + 滑动窗口
// 【算法思路】
// 利用埃氏筛思想预先求出 [2, 10^5] 内每个数的不同质因数列表 primes[x]：若 primes[i] 为空则 i 为质数，将 i 加入其所有倍数的列表。
// 使用滑动窗口维护子数组 [l, r]，哈希表 cnt 记录窗口内各质因数的出现次数；右端点扩展时加入 nums[r] 的质因数。
// 当窗口内不同质因数个数 len(cnt) > k 时收缩左端点 l 并移除 nums[l] 的质因数，每次合法时用 r - l + 1 更新最长长度。
// 【图示推演】
// 示例 nums = [7, 6, 10, 12, 11], k = 3：
//   r=0 (7:{7})  -> cnt={7:1}, 合法 len=1
//   r=1 (6:{2,3}) -> cnt={7:1,2:1,3:1}, 合法 len=2
//   r=2 (10:{2,5}) -> 不同质因数 4 > 3，收缩 l=0 移除 7 -> cnt={2:2,3:1,5:1}, len=2
//   r=3 (12:{2,3}) -> cnt={2:3,3:2,5:1}, 合法 len=3 (子数组 [6,10,12])
//   r=4 (11:{11}) -> 收缩至 [12,11] len=2，最终答案 3
// 【复杂度分析】
// 时间复杂度：O(M log log M + n log M)，其中 M = 10^5 为值域上限，每个数至多有 O(log M) 个不同质因数。
// 空间复杂度：O(M log log M)，用于存储预处理质因数表。
// ============================================================================
// clang-format on

class Solution {
public:
    int longestSubarray(vector<int>& nums, int k) {
        const int MX = 100001;

        static vector<vector<int>> primes(MX);

        static bool initialized = false;
        if (!initialized) {
            initialized = true;

            // 静态初始化筛法预处理 [2, MX) 内每个数的不同质因数列表
            for (int i = 2; i < MX; i++) {
                if (primes[i].empty()) {
                    for (int j = i; j < MX; j += i) {
                        primes[j].push_back(i);
                    }
                }
            }
        }

        unordered_map<int, int> cnt;

        int ans = 0;
        int l = 0;

        for (int r = 0; r < nums.size(); r++) {
            for (int p : primes[nums[r]]) {
                cnt[p]++;
            }

            // 窗口内不同质因数个数超过 k 时，不断右移左指针收缩窗口
            while (cnt.size() > k) {
                for (int p : primes[nums[l]]) {
                    if (--cnt[p] == 0) {
                        cnt.erase(p);
                    }
                }
                l++;
            }

            // 窗口合法，用当前子数组长度更新答案
            ans = max(ans, r - l + 1);
        }

        return ans;
    }
};