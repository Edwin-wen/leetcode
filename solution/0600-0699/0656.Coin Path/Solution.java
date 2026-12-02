// clang-format off
// ============================================================================
// 656. 成本最小路径 - 方法一：逆向动态规划 + 字典序路径还原
//
// 【算法思路】
// 题目要求从下标 1 跳到下标 n（代码中转为 0-based 的 0 到 n - 1），单步最多向右跳 maxJump 格且不能踩 -1，求总花费最小且路径下标字典序最小的方案。
// 若采用正向 DP，花费相同时需要比较整段前缀下标序列的字典序；而采用逆向 DP 则可优雅解决：设 f[i] 表示从下标 i 出发到达终点 n - 1 的最小总花费。
// 首先特判终点 coins[n - 1] == -1 时无解，直接返回空数组。令 f[n - 1] = coins[n - 1]，从 i = n - 2 倒序递推至 0：当 coins[i] != -1 时，枚举后继位置 j ∈ [i + 1, min(n - 1, i + maxJump)]，转移为 f[i] = min(f[i], f[j] + coins[i])。
// 若 f[0] == inf 则无法到达终点；否则总最小花费为 s = f[0]。从左到右扫描 i ∈ [0, n - 1]，每当 f[i] == s 时，就代表从 i 到终点刚好耗尽剩余预算 s——由于是按下标从小到大贪心选取第一个符合条件的落脚点，得到的路径字典序必然最小，随即令 s -= coins[i] 并将 i + 1 加入答案。
//
// 【图示推演】
// 示例：coins = [1, 2, 4, -1, 2], maxJump = 2 (n = 5)
// 逆向 DP：f[4]=2, f[3]=inf, f[2]=4+f[4]=6, f[1]=2+min(f[2],f[3])=8, f[0]=1+min(f[1],f[2])=7
// 正向还原 (s = f[0] = 7)：
//   i=0: f[0]==7 -> 选 1 (i+1), s = 7-1 = 6
//   i=1: f[1]=8 != 6; i=2: f[2]==6 -> 选 3 (i+1), s = 6-4 = 2
//   i=4: f[4]==2 -> 选 5 (i+1), s = 0 -> 返回路径 [1, 3, 5]
//
// 【复杂度分析】
// - 时间复杂度：O(n * m)，其中 n 为数组长度，m = maxJump；逆向转移每个位置最多考察 m 个后继。
// - 空间复杂度：O(n)，需要长度为 n 的一维数组 f 记录后缀最小花费。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> cheapestJump(int[] coins, int maxJump) {
        int n = coins.length;
        List<Integer> ans = new ArrayList<>();
        // 终点值为 -1 时无法到达，直接返回空列表
        if (coins[n - 1] == -1) {
            return ans;
        }
        int[] f = new int[n];
        final int inf = 1 << 30;
        Arrays.fill(f, inf);
        f[n - 1] = coins[n - 1];
        // 倒序 DP：枚举至多 maxJump 步内的后继 j 更新 f[i]
        for (int i = n - 2; i >= 0; --i) {
            if (coins[i] != -1) {
                for (int j = i + 1; j < Math.min(n, i + maxJump + 1); ++j) {
                    if (f[i] > f[j] + coins[i]) {
                        f[i] = f[j] + coins[i];
                    }
                }
            }
        }
        if (f[0] == inf) {
            return ans;
        }
        // 正向扫描匹配 f[i] == s，贪心选取最靠左的可行下标保证字典序最小
        for (int i = 0, s = f[0]; i < n; ++i) {
            if (f[i] == s) {
                s -= coins[i];
                ans.add(i + 1);
            }
        }
        return ans;
    }
}