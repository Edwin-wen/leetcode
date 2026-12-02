// ============================================================================
// 46. 全排列 - 方法一：DFS（回溯）
//
// 【算法思路】
// 数组元素互不相同，生成所有全排列等价于「按位置逐个填数」的深度优先搜索。
// 定义 dfs(i) 表示前 i 个位置已填好，当前枚举第 i 个位置可选的所有未使用元素（通过布尔数组 vis 标记）。
// 每选中一个未使用元素便置 vis[j] = true 并递归填写 i + 1，递归返回后恢复 vis[j] = false（回溯）；当 i == n 时将当前排列拷贝加入结果。
//
// 【图示推演】
// 以 nums = [1, 2, 3] 为例，搜索树按位置展开：
// i=0 选 1 -> i=1 选 2 -> i=2 选 3 -> [1,2,3]；回溯到 i=1 改选 3 -> i=2 选 2 -> [1,3,2]
// i=0 选 2 -> 依次展开 [2,1,3], [2,3,1]
// i=0 选 3 -> 依次展开 [3,1,2], [3,2,1] -> 共 3! = 6 个排列
//
// 【复杂度分析】
// 时间复杂度 O(n * n!)：共有 n! 个全排列，每个排列拷贝构造耗时 O(n)。
// 空间复杂度 O(n)：递归调用栈、临时排列数组及访问标记数组均为 O(n) 空间（不含返回值）。
// ============================================================================

public class Solution {
    public IList<IList<int>> Permute(int[] nums) {
        var ans = new List<IList<int>>();
        var t = new List<int>();
        var vis = new bool[nums.Length];
        dfs(nums, 0, t, vis, ans);
        return ans;
    }

    private void dfs(int[] nums, int i, IList<int> t, bool[] vis, IList<IList<int>> ans) {
        // 填满长度 n 时必须深拷贝列表 t，防止后续回溯修改影响已存答案
        if (i >= nums.Length) {
            ans.Add(new List<int>(t));
            return;
        }
        for (int j = 0; j < nums.Length; ++j) {
            // 跳过当前路径中已被占用的元素
            if (!vis[j]) {
                vis[j] = true;
                t.Add(nums[j]);
                dfs(nums, i + 1, t, vis, ans);
                // 回溯时移除末尾元素并同步恢复 vis[j] 标记
                t.RemoveAt(t.Count - 1);
                vis[j] = false;
            }
        }
    }
}
