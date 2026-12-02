// clang-format off
// ============================================================================
// 77. 组合 - 方法二：回溯（枚举下一个元素）
//
// 【算法思路】
// 与方法一「选或不选」不同，本方法在 dfs(i) 中直接通过循环从候选区间 [i, n] 枚举下一个要选入路径的数字 j。
// 由于每次只向后枚举更大的 j，天然保证了组合内部元素严格递增，从而避免出现顺序不同的重复组合。
// 选入 j 后递归 dfs(j + 1) 并回溯弹出，当路径长度等于 k 时将副本存入结果集。
//
// 【图示推演】
// 以 n = 3, k = 2 为例，每层在 [i..3] 枚举下一个选中数字：
// dfs(1), t=[]
//   ├── j=1 -> t=[1], dfs(2) -> j=2:[1,2](满), j=3:[1,3](满)
//   ├── j=2 -> t=[2], dfs(3) -> j=3:[2,3](满)
//   └── j=3 -> t=[3], dfs(4) -> 越界返回  => 结果 [[1,2],[1,3],[2,3]]
//
// 【复杂度分析】
// 时间复杂度：O(k * C(n, k))；空间复杂度：O(k)，递归栈深度至多为 k。
// ============================================================================
// clang-format on

class Solution {
    private List<List<Integer>> ans = new ArrayList<>();
    private List<Integer> t = new ArrayList<>();
    private int n;
    private int k;

    public List<List<Integer>> combine(int n, int k) {
        this.n = n;
        this.k = k;
        dfs(1);
        return ans;
    }

    private void dfs(int i) {
        // 满足长度要求后拷贝列表加入结果
        if (t.size() == k) {
            ans.add(new ArrayList<>(t));
            return;
        }
        if (i > n) {
            return;
        }
        // 从 i 到 n 枚举下一个选取的数字 j
        for (int j = i; j <= n; ++j) {
            t.add(j);
            // 向后从 j+1 继续组合，并在返回后移除末尾元素
            dfs(j + 1);
            t.remove(t.size() - 1);
        }
    }
}