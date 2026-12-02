// clang-format off
// ============================================================================
// 1296. 划分数组为连续数字的集合 - 方法二：有序字典（TreeMap）贪心
// 【算法思路】
// 若数组长度不能被 k 整除，直接返回 false。否则将所有数字及其频次存入按键有序的平衡树映射（如 C++ map / Java TreeMap / Python SortedDict）。
// 每次直接取出有序映射中的最小键 x 作为当前连续段的起点，依次检查并扣减 x, x+1, ..., x+k-1 的出现次数。
// 若某数字不存在则返回 false；若某数字扣减后次数归零则从有序映射中删除，直至映射为空返回 true。
// 【图示推演】
// 示例 1：nums = [1,2,3,3,4,4,5,6], k = 4
//   有序映射初始：{1:1, 2:1, 3:2, 4:2, 5:1, 6:1}
//   第 1 轮：最小键 1 -> 扣减 1..4，删除归零键 1, 2 -> 剩余 {3:1, 4:1, 5:1, 6:1}
//   第 2 轮：最小键 3 -> 扣减 3..6，删除全部键 -> 映射为空 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个元素插入、查询、删除各 O(log n)；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    bool isPossibleDivide(vector<int>& nums, int k) {
        if (nums.size() % k) {
            return false;
        }
        // 使用有序映射 map 按键升序维护各数字剩余次数
        map<int, int> mp;
        for (int x : nums) {
            ++mp[x];
        }
        while (!mp.empty()) {
            // 每次取出当前最小键 x 作为连续段起点
            int x = mp.begin()->first;
            for (int y = x; y < x + k; ++y) {
                if (!mp.contains(y)) {
                    return false;
                }
                // 次数归零后立即从 map 中删除该键
                if (--mp[y] == 0) {
                    mp.erase(y);
                }
            }
        }
        return true;
    }
};
