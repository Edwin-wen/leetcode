// clang-format off
// ============================================================================
// 838. 推多米诺 - 方法一：多源 BFS
// 【算法思路】
// 将所有初始受力的骨牌（'L' 或 'R'）视为多源 BFS 的起点，初始受力时间 time[i] = 0，受力方向列表 force[i] = [dominoes[i]]，全部入队。
// 按时间层级出队扩展：只有当 force[i] 中恰好只有 1 个方向 f 时，骨牌 i 才会真正倒向 f，并尝试推动相邻骨牌 j（'L' 推 i-1，'R' 推 i+1）。
// 对于相邻骨牌 j：若 time[j] == -1 说明首次受力，记录 time[j] = time[i] + 1 并入队；若 time[j] == time[i] + 1 说明同一时刻收到来自另一侧的力，追加到 force[j] 中形成平衡（后续出队时因长度不为 1 而保持竖直 '.'）。
// 【图示推演】
// 以 dominoes = 「R.L」 为例：
//   t=0 初始入队: 0('R', t=0), 2('L', t=0)
//   弹出 0('R'): 推 1 -> time[1]=1, force[1]=['R'], 1 入队
//   弹出 2('L'): 推 1 -> time[1]==1 -> force[1]=['R','L']（两力对冲）
//   弹出 1: len(force[1])==2 != 1 -> 保持 '.'，最终返回 「R.L」。
// 【复杂度分析】
// 时间复杂度：O(n)，每张骨牌最多入队和出队一次。
// 空间复杂度：O(n)，用于队列、时间数组 time 和受力列表 force。
// ============================================================================
// clang-format on

class Solution {
    public String pushDominoes(String dominoes) {
        int n = dominoes.length();
        Deque<Integer> q = new ArrayDeque<>();
        int[] time = new int[n];
        Arrays.fill(time, -1);
        List<Character>[] force = new List[n];
        for (int i = 0; i < n; ++i) {
            force[i] = new ArrayList<>();
        }
        for (int i = 0; i < n; ++i) {
            char f = dominoes.charAt(i);
            if (f != '.') {
                // 初始受力骨牌作为多源起点入队，记录初始时刻 0
                q.offer(i);
                time[i] = 0;
                force[i].add(f);
            }
        }
        char[] ans = new char[n];
        Arrays.fill(ans, '.');
        while (!q.isEmpty()) {
            int i = q.poll();
            // 仅当骨牌只受单一方向的力时才倒下并传递推力
            if (force[i].size() == 1) {
                ans[i] = force[i].get(0);
                char f = ans[i];
                int j = f == 'L' ? i - 1 : i + 1;
                if (j >= 0 && j < n) {
                    int t = time[i];
                    if (time[j] == -1) {
                        q.offer(j);
                        time[j] = t + 1;
                        force[j].add(f);
                    // 同一时刻再次受力则追加到 force[j]，使其受力平衡
                    } else if (time[j] == t + 1) {
                        force[j].add(f);
                    }
                }
            }
        }
        return new String(ans);
    }
}