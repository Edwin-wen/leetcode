// clang-format off
// ============================================================================
// 46. 全排列 - 方法一：DFS（回溯）
//
// 【题目描述】
// 给定一个不含重复数字的数组 nums ，返回其 所有可能的全排列 。你可以 按任意顺序 返回答案。
//
// 示例 1：
//
// 输入：nums = [1,2,3]
// 输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
//
// 示例 2：
//
// 输入：nums = [0,1]
// 输出：[[0,1],[1,0]]
//
// 示例 3：
//
// 输入：nums = [1]
// 输出：[[1]]
//
// 提示：
//
// - 1 <= nums.length <= 6
//
// - -10 <= nums[i] <= 10
//
// - nums 中的所有整数 互不相同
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
// clang-format on

class Solution {
    private List<List<Integer>> ans = new ArrayList<>();
    private List<Integer> t = new ArrayList<>();
    private boolean[] vis;
    private int[] nums;

    public List<List<Integer>> permute(int[] nums) {
        this.nums = nums;
        vis = new boolean[nums.length];
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        // 到达叶节点，复制当前路径 t 存入答案集
        if (i == nums.length) {
            ans.add(new ArrayList<>(t));
            return;
        }
        for (int j = 0; j < nums.length; ++j) {
            // 仅挑选当前路径尚未访问过的数字填入当前位
            if (!vis[j]) {
                vis[j] = true;
                t.add(nums[j]);
                dfs(i + 1);
                // 回溯阶段弹出末尾添加的数字并复位 vis[j]
                t.remove(t.size() - 1);
                vis[j] = false;
            }
        }
    }
}