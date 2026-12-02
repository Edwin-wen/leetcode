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
    public List<Integer> peopleIndexes(List<List<String>> favoriteCompanies) {
        int n = favoriteCompanies.size();
        Map<String, Integer> d = new HashMap<>();
        int idx = 0;
        Set<Integer>[] nums = new Set[n];
        Arrays.setAll(nums, i -> new HashSet<>());
        for (int i = 0; i < n; ++i) {
            var ss = favoriteCompanies.get(i);
            for (var s : ss) {
                if (!d.containsKey(s)) {
                    // 将公司名离散化为整数编号并加入对应用户的集合
                    d.put(s, idx++);
                }
                nums[i].add(d.get(s));
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            boolean ok = true;
            for (int j = 0; j < n && ok; ++j) {
                // 检查第 i 人的清单是否为第 j 人清单的子集
                if (i != j && nums[j].containsAll(nums[i])) {
                    ok = false;
                }
            }
            if (ok) {
                // 不被任何人包含的清单下标加入答案
                ans.add(i);
            }
        }
        return ans;
    }
}
