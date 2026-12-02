// clang-format off
// ============================================================================
// 936. 戳印序列 - 方法一：逆向思维 + 拓扑排序
//
// 【算法思路】
// 正向盖章时后盖的印章会覆盖先盖的字母，直接模拟极难确定顺序；改用逆向思维，从 target 出发每次寻找一个匹配窗口将其揭成通配符 「?」。
// 记印章长为 m、目标串长为 n，共有 n - m + 1 个合法窗口起点 i。维护每个窗口尚未与印章匹配（且尚未被揭成 「?」）的字符数作为入度 indeg[i]（初值为 m）。
// 同时建立邻接表 g[pos] 记录目标串下标 pos 上与对应印章字符不匹配的窗口编号。初始化时若窗口 i 入度为 0 则入队。
// 拓扑排序过程中，每次出队一个入度为 0 的窗口 i 并记录到答案 ans，将其覆盖的 m 个位置中尚未访问的位置全部标记为已覆盖（等价于变成 「?」），同时把这些位置在 g 中关联的所有窗口入度减 1；若减至 0 则入队。
// 最后检查是否全部 n 个位置都被标记覆盖：若全部覆盖则将逆向操作序列 ans 反转即为正向盖章顺序；否则无解返回空数组。
//
// 【图示推演】
// 以 stamp = 「abc」 (m=3), target = 「ababc」 (n=5) 为例：
// 窗口 0 (aba): 匹配 a,b，2不匹配 c ──> indeg[0]=1, g[2]=[0]
// 窗口 1 (bab): 全不匹配         ──> indeg[1]=3, g[1]+=[1], g[2]+=[1], g[3]+=[1]
// 窗口 2 (abc): 全匹配           ──> indeg[2]=0 ──> 队列 q=[2]
// 1. 出队窗口 2 (ans=[2])：覆盖位置 2,3,4（相当于变为 「ab???」）：
//    位置 2 通知 g[2]={0,1} ──> indeg[0] 减为 0 入队；位置 3 通知 g[3]={1} ──> indeg[1]=1
// 2. 出队窗口 0 (ans=[2,0])：覆盖未访问位置 0,1（变为 「?????」），通知位置 1 令 indeg[1]=0 入队
// 3. 出队窗口 1 (ans=[2,0,1])：位置均已覆盖。全部位置已标记，反转得正向顺序 [1, 0, 2]（或对应拓扑序）。
//
// 【复杂度分析】
// 时间复杂度：O(n * (n - m + 1))，最坏情况下建图与拓扑松弛的总边数为 O(m * (n - m + 1))；空间复杂度：O(m * (n - m + 1))，用于存储邻接表 g 与辅助数组。
// ============================================================================
// clang-format on

class Solution {
    public int[] movesToStamp(String stamp, String target) {
        int m = stamp.length(), n = target.length();
        int[] indeg = new int[n - m + 1];
        Arrays.fill(indeg, m);
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        Deque<Integer> q = new ArrayDeque<>();
        // 统计所有窗口初始入度，入度为 0 说明该窗口当前完全匹配印章，直接入队
        for (int i = 0; i < n - m + 1; ++i) {
            for (int j = 0; j < m; ++j) {
                if (target.charAt(i + j) == stamp.charAt(j)) {
                    if (--indeg[i] == 0) {
                        q.offer(i);
                    }
                } else {
                    g[i + j].add(i);
                }
            }
        }
        List<Integer> ans = new ArrayList<>();
        boolean[] vis = new boolean[n];
        // 拓扑循环揭除当前可恢复成 「?」 的窗口
        while (!q.isEmpty()) {
            int i = q.poll();
            ans.add(i);
            for (int j = 0; j < m; ++j) {
                // 若位置 i+j 尚未变成通配符，则标记之并减少所有关联失配窗口的入度
                if (!vis[i + j]) {
                    vis[i + j] = true;
                    for (int k : g[i + j]) {
                        if (--indeg[k] == 0) {
                            q.offer(k);
                        }
                    }
                }
            }
        }
        for (int i = 0; i < n; ++i) {
            if (!vis[i]) {
                return new int[0];
            }
        }
        // 全覆盖校验通过后，反转逆向操作序列作为正向盖章步骤
        Collections.reverse(ans);
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}