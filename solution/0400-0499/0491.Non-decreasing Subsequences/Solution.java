// clang-format off
// ============================================================================
// 491. 非递减子序列 - 方法一：DFS 回溯去重
//
// 【算法思路】
// 数组不能重排，按原下标从左到右做选或不选的 DFS 枚举，维护当前序列最后一个元素值 last（初值取小于 -100 的哨兵 -1000）。
// 若 nums[u] >= last 可选入当前路径；而「不选当前元素」分支仅在 nums[u] != last 时才执行，从而强制相同元素只能连选或全跳至最后再选，彻底避免重复子序列。
//
// 【图示推演】
// 以 nums = [4, 4, 7] 为例，关键去重分支规则：
// 选第1个 4 -> last=4；到第2个 4 时 nums[1]==last：
//   分支A（选）：得 [4, 4]；分支B（不选）：因 nums[1]==last 被禁止！
//   （因为「先选第1个4、跳过第2个4」与「跳过第1个4、选第2个4」都会产出同样的 [4, 7]）
//
// 【复杂度分析】
// 时间复杂度 O(n * 2^n)，空间复杂度 O(n)（递归栈与临时路径空间，不计返回值）。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private List<List<Integer>> ans;

    public List<List<Integer>> findSubsequences(int[] nums) {
        this.nums = nums;
        ans = new ArrayList<>();
        dfs(0, -1000, new ArrayList<>());
        return ans;
    }

    private void dfs(int u, int last, List<Integer> t) {
        if (u == nums.length) {
            // 收集长度至少为 2 的合法递增子序列
            if (t.size() > 1) {
                ans.add(new ArrayList<>(t));
            }
            return;
        }
        // nums[u] >= last 时允许选入路径并继续深搜
        if (nums[u] >= last) {
            t.add(nums[u]);
            dfs(u + 1, nums[u], t);
            t.remove(t.size() - 1);
        }
        // 当 nums[u] == last 时跳过「不选」分支以消除等价重复路径
        if (nums[u] != last) {
            dfs(u + 1, last, t);
        }
    }
}