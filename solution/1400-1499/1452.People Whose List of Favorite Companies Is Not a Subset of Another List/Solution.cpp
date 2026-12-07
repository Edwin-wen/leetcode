// clang-format off
// ============================================================================
// 1452. 收藏清单 - 方法一：字符串离散化 + 集合子集判定
// 【题目描述】
// 给你一个数组 favoriteCompanies ，其中 favoriteCompanies[i] 是第 i 名用户收藏的公司清单（下标从 0 开始）。
//
// 请找出不是其他任何人收藏的公司清单的子集的收藏清单，并返回该清单下标。下标需要按升序排列。
//
// 示例 1：
//
// 输入：favoriteCompanies = [["leetcode","google","facebook"],["google","microsoft"],["google","facebook"],["google"],["amazon"]]
// 输出：[0,1,4]
// 解释：
// favoriteCompanies[2]=["google","facebook"] 是 favoriteCompanies[0]=["leetcode","google","facebook"] 的子集。
// favoriteCompanies[3]=["google"] 是 favoriteCompanies[0]=["leetcode","google","facebook"] 和 favoriteCompanies[1]=["google","microsoft"] 的子集。
// 其余的收藏清单均不是其他任何人收藏的公司清单的子集，因此，答案为 [0,1,4] 。
//
// 示例 2：
//
// 输入：favoriteCompanies = [["leetcode","google","facebook"],["leetcode","amazon"],["facebook","google"]]
// 输出：[0,1]
// 解释：favoriteCompanies[2]=["facebook","google"] 是 favoriteCompanies[0]=["leetcode","google","facebook"] 的子集，因此，答案为 [0,1] 。
//
// 示例 3：
//
// 输入：favoriteCompanies = [["leetcode"],["google"],["facebook"],["amazon"]]
// 输出：[0,1,2,3]
//
// 提示：
//
// - 1 <= favoriteCompanies.length <= 100
//
// - 1 <= favoriteCompanies[i].length <= 500
//
// - 1 <= favoriteCompanies[i][j].length <= 20
//
// - favoriteCompanies[i] 中的所有字符串 各不相同 。
//
// - 用户收藏的公司清单也 各不相同 ，也就是说，即便我们按字母顺序排序每个清单， favoriteCompanies[i] != favoriteCompanies[j] 仍然成立。
//
// - 所有字符串仅包含小写英文字母。
//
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
