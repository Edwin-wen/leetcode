// clang-format off
// ============================================================================
// 3934. 最短唯一子数组 - 方法二：二分查找 + 倍增
//
// 【算法思路】
// 最短唯一子数组长度具有单调性，可在 [1, n] 上二分答案。为避免哈希碰撞，采用倍增思想为所有长度为 2^k 的窗口分配精确编号 names[k][i]：第 0 层为原数组，第 k+1 层由相邻两段长度 2^k 的编号对 (names[k][i], names[k][i + 2^k]) 离散化得到。
// 判定任意长度 L 是否存在唯一子数组时，取 k = floor(log2(L))，每个窗口由前缀 2^k 与后缀 2^k 的编号对 (names[k][i], names[k][i + L - 2^k]) 唯一确定，统计该编号对频次，若存在频次为 1 则可行。
//
// 【图示推演】
// 示例：nums = [1, 1, 2, 2, 1]
// k=0 (长1): names[0] = [1, 1, 2, 2, 1]
// k=1 (长2): 配对 (1,1)->0, (1,2)->1, (2,2)->2, (2,1)->3 => names[1] = [0, 1, 2, 3]
// 判定 L=3 (k=1, shift=1): 编号对 (0,1), (1,2), (2,3) 频次均为 1 -> 可行
// 判定 L=1 (k=0, shift=0): 编号对 (1,1)x3, (2,2)x2 -> 不可行；最终二分得 2
//
// 【复杂度分析】
// 时间复杂度：O(n log n)（若使用排序离散化则为 O(n log^2 n)），倍增预处理 O(log n) 层，二分 O(log n) 次。
// 空间复杂度：O(n log n)，用于保存各层倍增窗口编号。
// ============================================================================
// clang-format on

class Solution {
public:
    int smallestUniqueSubarray(vector<int>& nums) {
        int n = nums.size();
        vector<vector<int>> names{nums}; // names[k][i] is equal for equal windows of length 2^k starting at i
        // 倍增预处理所有长度为 2^k 的子数组离散化编号
        for (int half = 1; 2 * half <= n; half *= 2) { // blocks of 2, 4, 8, ... while they fit
            unordered_map<long long, int> ids; // pair of halves -> number of the whole window
            vector<int>& block = names.back();
            vector<int> whole;
            for (int i = half; i < (int) block.size(); ++i) {
                // 将左右两半窗口编号打包为 64 位整数作为唯一键
                long long key = (long long) block[i - half] << 32 | block[i];
                whole.push_back(ids.try_emplace(key, (int) ids.size()).first->second);
            }
            names.push_back(std::move(whole));
        }

        auto found = [&](int length) { // is some window of this length unique?
            int k = 31 - __builtin_clz(length); // its first 2^k elements and its last 2^k cover it
            vector<int>& block = names[k];
            // 任意长度窗口由前 2^k 与后 2^k 两段重叠覆盖，偏移量为 length - 2^k
            int shift = length - (1 << k);
            unordered_map<long long, int> count;
            for (int i = shift; i < (int) block.size(); ++i) {
                long long key = (long long) block[i - shift] << 32 | block[i];
                ++count[key];
            }
            for (auto& entry : count) {
                if (entry.second == 1) {
                    return true;
                }
            }
            return false;
        };

        int lo = 1, hi = n; // the first length that works is in lo..hi
        // 在 [1, n] 范围内二分查找最小可行长度
        while (lo < hi) {
            int mid = (lo + hi) >> 1;
            if (found(mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
};
