// clang-format off
// ============================================================================
// 3331. 修改后子树的大小 - 方法一：一次 DFS + 字符祖先栈
// 【算法思路】
// 每个非根节点 x 会挂到距离它最近且字符相同的祖先节点 y 下；若不存在则保留原父节点。
// 由于所有改边同时发生，最终子树大小可在原树的一次后序 DFS 中直接累加：维护 26 个栈 d[c]，记录当前根到节点路径上字符为 c 的祖先。
// 进入节点 i 时将其压入 d[s[i]]，递归完所有子节点后，ans[i] 已包含全部后代大小；此时取 d[s[i]] 倒数第二个元素作为新父节点（若无则取原父节点 fa），把 ans[i] 累加到新父节点上，最后弹栈恢复路径状态。
// 【图示推演】
// 示例：parent = [-1,0,0,1,1,1], s = 「abaabc」
// 原树路径：0(a) -> 1(b) -> 3(a), 4(b), 5(c)；0(a) -> 2(a)
// 访问 3(a)：d['a']=[0,3]，回溯时最近同字符祖先为 0，ans[0] += ans[3](1)
// 访问 4(b)：d['b']=[1,4]，回溯时最近同字符祖先为 1，ans[1] += ans[4](1)
// 访问 5(c)：d['c']=[5]，无更近祖先，累加到原父节点 1，ans[1] += ans[5](1)
// 最终：ans = [6, 3, 1, 1, 1, 1]
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅入栈、出栈和访问各一次。
// 空间复杂度：O(n)，建树邻接表、祖先栈及递归栈共占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private List<Integer>[] d;
    private char[] s;
    private int[] ans;

    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = s.length();
        g = new List[n];
        d = new List[26];
        this.s = s.toCharArray();
        Arrays.setAll(g, k -> new ArrayList<>());
        Arrays.setAll(d, k -> new ArrayList<>());
        for (int i = 1; i < n; ++i) {
            // 根据 parent 数组构建邻接表 g
            g[parent[i]].add(i);
        }
        ans = new int[n];
        dfs(0, -1);
        return ans;
    }

    private void dfs(int i, int fa) {
        ans[i] = 1;
        int idx = s[i] - 'a';
        // 将当前节点压入对应字符的祖先栈
        d[idx].add(i);
        for (int j : g[i]) {
            dfs(j, i);
        }
        // 存在更近同字符祖先则取栈中倒数第二个，否则取原父节点
        int k = d[idx].size() > 1 ? d[idx].get(d[idx].size() - 2) : fa;
        if (k >= 0) {
            // 后序回溯时将当前子树大小累加到最终父节点
            ans[k] += ans[i];
        }
        // 回溯前弹出当前节点，恢复祖先栈状态
        d[idx].remove(d[idx].size() - 1);
    }
}
