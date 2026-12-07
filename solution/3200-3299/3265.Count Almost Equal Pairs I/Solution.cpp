// clang-format off
// ============================================================================
// 3265. 统计近似相等数对 I - 方法一：排序 + 枚举
// 【算法思路】
// 先将 nums 升序排序，确保位数更少（或数值更小）的数先被遍历并计入哈希表 cnt；这样较大的数通过交换数位产生前导零后就能匹配到前面已出现的较小数（例如 30 交换为 03=3）。
// 遍历到 x 时，枚举其十进制串中任意两位交换得到的所有可能整数（含自身）存入去重集合 vis，累加 vis 中每个值在 cnt 中的出现次数，再将 cnt[x] 加一。
// 【图示推演】
// 以 nums = [3, 12, 30, 17, 21] 排序后 [3, 12, 17, 21, 30] 为例：
// x=3 -> cnt={3:1}；x=12 -> vis={12,21}, ans+=0, cnt={3:1,12:1}
// x=21 -> vis={21,12} 命中 12 -> ans += 1
// x=30 -> vis={30,3} 命中 3 -> ans += 1，最终共 2 对。
// 【复杂度分析】
// 时间复杂度 O(n (log n + log^3 M))，空间复杂度 O(n + log^2 M)，其中 M = max(nums)。
// ============================================================================
// clang-format on

class Solution {
public:
    int countPairs(vector<int>& nums) {
        // 先升序排序，保证大数交换出前导零后能匹配到已遍历的小数
        sort(nums.begin(), nums.end());
        int ans = 0;
        unordered_map<int, int> cnt;

        for (int x : nums) {
            unordered_set<int> vis = {x};
            string s = to_string(x);

            for (int j = 0; j < s.length(); ++j) {
                for (int i = 0; i < j; ++i) {
                    swap(s[i], s[j]);
                    // 枚举交换任意两个数位，将结果去重存入集合 vis
                    vis.insert(stoi(s));
                    swap(s[i], s[j]);
                }
            }

            for (int y : vis) {
                // 累加此前已出现且与当前 x 近似相等的元素个数
                ans += cnt[y];
            }
            cnt[x]++;
        }

        return ans;
    }
};
