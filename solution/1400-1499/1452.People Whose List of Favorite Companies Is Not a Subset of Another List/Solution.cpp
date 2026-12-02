// clang-format off
// ============================================================================
// 1452. 收藏清单 - 方法一：字符串离散化 + 集合子集判定
// 【算法思路】
// 先用哈希表将每个公司名称映射为唯一整数编号，把每个人的收藏清单转化为整数哈希集合 nums[i]，避免重复比较长字符串。
// 双重循环枚举每对用户 (i, j)（i != j），检查 nums[i] 是否为 nums[j] 的子集；若不存在任何 j 包含 i，则将下标 i 加入答案。
// 【图示推演】
// 离散化：leetcode=0, google=1, facebook=2, microsoft=3, amazon=4
// nums = [{0,1,2}, {1,3}, {1,2}, {1}, {4}]
// nums[2]={1,2} 是 nums[0] 的子集 -> 排除 2；nums[3]={1} 是 nums[0] 的子集 -> 排除 3
// 剩余下标：[0, 1, 4]
// 【复杂度分析】
// 时间复杂度 O(n * m * k + n^2 * m)，空间复杂度 O(n * m)，其中 n 为用户数，m 为清单平均长度，k 为公司名平均长度。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> peopleIndexes(vector<vector<string>>& favoriteCompanies) {
        int n = favoriteCompanies.size();
        unordered_map<string, int> d;
        int idx = 0;
        vector<unordered_set<int>> nums(n);

        for (int i = 0; i < n; ++i) {
            for (const auto& s : favoriteCompanies[i]) {
                if (!d.contains(s)) {
                    // 将公司名称离散化为唯一整数编号
                    d[s] = idx++;
                }
                nums[i].insert(d[s]);
            }
        }

        auto check = [](const unordered_set<int>& a, const unordered_set<int>& b) {
            // 判断集合 a 是否为集合 b 的子集
            for (int x : a) {
                if (!b.contains(x)) {
                    return false;
                }
            }
            return true;
        };

        vector<int> ans;
        for (int i = 0; i < n; ++i) {
            bool ok = true;
            for (int j = 0; j < n && ok; ++j) {
                // 若存在另一人 j 的清单包含 i 的清单，则 i 不符合要求
                if (i != j && check(nums[i], nums[j])) {
                    ok = false;
                }
            }
            if (ok) {
                ans.push_back(i);
            }
        }

        return ans;
    }
};
