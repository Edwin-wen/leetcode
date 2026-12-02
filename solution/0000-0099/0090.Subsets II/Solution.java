// clang-format off
// ============================================================================
// 90. 子集 II - 方法一：排序 + DFS
//
// 【算法思路】
// 先对 nums 排序使相等元素相邻聚集。使用 DFS 枚举每个位置 i 的「选」或「不选」两条决策分支：先将 nums[i] 加入当前路径 t 并递归 i + 1。
// 回溯弹出 nums[i] 后进入「不选」分支时，必须循环跳过所有与 nums[i] 相等的后续位置再递归，从而规定相同元素只能从前到后连续选取前缀个数，杜绝相同多重集被重复生成。
//
// 【图示推演】
// 示例：nums = [1, 2, 2]
//             []
//        选1 /    ╲ 不选1
//        [1]        []
//     选2/ ╲不选2  选2/ ╲不选2(跳过所有2)
//   [1,2]  [1]    [2]   []
//   选2/ ╲不选2   选2/ ╲不选2
// [1,2,2] [1,2]  [2,2] [2]
// 叶节点收集到 6 个互异子集：[[1,2,2], [1,2], [1], [2,2], [2], []]
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，至多 2^n 个子集，每个拷贝耗时 O(n)；空间复杂度：O(n)，递归栈与路径缓存开销。
// ============================================================================
// clang-format on

class Solution {
    private List<List<Integer>> ans = new ArrayList<>();
    private List<Integer> t = new ArrayList<>();
    private int[] nums;

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        // 排序使相同元素排在一起
        Arrays.sort(nums);
        this.nums = nums;
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        // 到达末尾时拷贝一份当前路径 t 加入结果
        if (i >= nums.length) {
            ans.add(new ArrayList<>(t));
            return;
        }
        t.add(nums[i]);
        dfs(i + 1);
        int x = t.remove(t.size() - 1);
        // 已决定不选值 x，跳过后续所有等于 x 的元素以消除重复子集
        while (i + 1 < nums.length && nums[i + 1] == x) {
            ++i;
        }
        dfs(i + 1);
    }
}