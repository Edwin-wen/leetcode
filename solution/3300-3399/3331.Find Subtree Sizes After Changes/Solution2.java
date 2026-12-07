// clang-format off
// ============================================================================
// 3331. 修改后子树的大小 - 方法二：显式栈模拟后序遍历
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能触发默认递归深度限制。
// 使用显式栈模拟后序遍历：栈元素 (i, fa, state) 中 state=0 表示首次进入节点，state=1 表示子节点已全部处理完毕准备回溯。
// 进入节点时初始化 ans[i]=1、压入字符祖先栈 d[s[i]]，再压入离开状态 (i, fa, 1) 与所有子节点；离开时将 ans[i] 累加到最近的同字符祖先（或原父节点 fa）并弹出 d[s[i]]。
// 【图示推演】
// 示例：parent = [-1,0,4,0,1], s = 「abbba」
// 入栈 (0,-1,0) -> 进入 0(a)，压入 (0,-1,1) 及子节点 (1,0,0)、(3,0,0)
// 进入 1(b) -> 进入 4(b) -> 进入 2(b)，此时 d['b']=[1,4,2]
// 离开 2(b)：d['b'] 倒数第二为 4？注意 4 为 'a'，s[4]='a'，实际 d['b']=[1,2]，2 挂到 1；4(a) 挂到 0
// 依次弹栈累加后得到最终子树大小 ans = [5, 2, 1, 1, 1]
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点进出显式栈各两次（进入与离开）。
// 空间复杂度：O(n)，邻接表、显式栈与字符祖先栈合计 O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = s.length();
        List<Integer>[] g = new List[n];
        List<Integer>[] d = new List[26];
        Arrays.setAll(g, k -> new ArrayList<>());
        Arrays.setAll(d, k -> new ArrayList<>());
        for (int i = 1; i < n; ++i) {
            g[parent[i]].add(i);
        }
        int[] ans = new int[n];
        char[] cs = s.toCharArray();
        Deque<int[]> stk = new ArrayDeque<>();
        // 显式栈存储 {节点编号, 原父节点, 状态 0=进入/1=离开}
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], fa = cur[1], state = cur[2];
            int idx = cs[i] - 'a';
            if (state == 0) {
                ans[i] = 1;
                // 首次进入节点，压入对应字符的祖先栈
                d[idx].add(i);
                // 先压入离开标记，确保子节点全部处理完后再回溯
                stk.push(new int[] {i, fa, 1});
                for (int j : g[i]) {
                    stk.push(new int[] {j, i, 0});
                }
            } else {
                // 离开时取最近的同字符祖先或原父节点作为目标父节点
                int k = d[idx].size() > 1 ? d[idx].get(d[idx].size() - 2) : fa;
                if (k >= 0) {
                    // 将当前子树大小累加到目标父节点
                    ans[k] += ans[i];
                }
                // 弹出字符祖先栈，恢复路径状态
                d[idx].remove(d[idx].size() - 1);
            }
        }
        return ans;
    }
}
