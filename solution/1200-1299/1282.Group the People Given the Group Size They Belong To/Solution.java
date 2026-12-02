// clang-format off
// ============================================================================
// 1282. 用户分组 - 方法一：按组大小分桶切分
// 【算法思路】
// 同一组大小 i 的用户必须被划分到若干个大小恰好为 i 的组中，且题目保证输入一定存在有效解。
// 使用长度为 n + 1 的桶数组（或哈希表）g，将每个用户编号 i 放入对应的桶 g[groupSizes[i]] 中。
// 遍历每个桶 g[size]，以步长 size 将桶内用户切分为若干连续子数组，依次加入答案列表即可。
// 【图示推演】
// 示例 1：groupSizes = [3,3,3,3,3,1,3]
//   分桶结果：
//     g[1] = [5]
//     g[3] = [0, 1, 2, 3, 4, 6]
//   按步长切分：
//     g[1] 按步长 1 切分 -> [5]
//     g[3] 按步长 3 切分 -> [0, 1, 2], [3, 4, 6]
//   返回 [[5], [0, 1, 2], [3, 4, 6]]
// 【复杂度分析】
// 时间复杂度：O(n)，每个用户入桶和切分各访问一次；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        int n = groupSizes.length;
        // 创建桶数组 g，按组大小归类用户编号
        List<Integer>[] g = new List[n + 1];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 0; i < n; ++i) {
            g[groupSizes[i]].add(i);
        }
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < g.length; ++i) {
            List<Integer> v = g[i];
            // 按步长 i 切分当前桶中的用户列表
            for (int j = 0; j < v.size(); j += i) {
                // 截取长度为 i 的子列表作为一个合法分组
                ans.add(v.subList(j, j + i));
            }
        }
        return ans;
    }
}