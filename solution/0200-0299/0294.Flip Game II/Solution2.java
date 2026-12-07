// clang-format off
// ============================================================================
// 294. 翻转游戏 II - 方法二：Sprague-Grundy 定理（SG 函数）
//
// 【题目描述】
// 你和朋友玩一个叫做「翻转游戏」的游戏。游戏规则如下：
//
// 给你一个字符串 currentState ，其中只含 '+' 和 '-' 。你和朋友轮流将 连续 的两个 "++" 反转成 "--" 。当一方无法进行有效的翻转时便意味着游戏结束，则另一方获胜。默认每个人都会采取最优策略。
//
// 请你写出一个函数来判定起始玩家 是否存在必胜的方案 ：如果存在，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：currentState = "++++"
// 输出：true
// 解释：起始玩家可将中间的 "++" 翻转变为 "+--+" 从而得胜。
//
// 示例 2：
//
// 输入：currentState = "+"
// 输出：false
//
// 提示：
//
// - 1 <= currentState.length <= 60
//
// - currentState[i] 不是 '+' 就是 '-'
//
// - 不能有超过 20 个连续的 '+'。
//
// 进阶：请推导你算法的时间复杂度。
//
// 【算法思路】
// 连续的 '+' 极长子串之间互不影响，因此整个局面可视为若干独立子游戏的组合，每个子游戏只由连续 '+' 的长度 i 决定。
// 对长度为 i 的连续 '+' 执行一次翻转（去掉位置 j 与 j + 1），会将其分裂为长度 j 与 i - j - 2 的两段独立连续 '+'；因此其状态转移后的 SG 值为 SG(j) ^ SG(i - j - 2)。
// 利用 SG(i) = mex{ SG(j) ^ SG(i - j - 2) | 0 <= j < i - 1 } 递推记忆化求出各段 SG 值，再将原串中所有极长 '+' 段的 SG 值异或，结果大于 0 则先手必胜，否则先手必败。
//
// 【图示推演】
// 示例：currentState = 「++++」(一段长度为 4 的连续 '+')
// SG(0)=0, SG(1)=0
// SG(2)=mex{SG(0)^SG(0)} = mex{0} = 1
// SG(3)=mex{SG(0)^SG(1), SG(1)^SG(0)} = mex{0} = 1
// SG(4)=mex{SG(0)^SG(2), SG(1)^SG(1), SG(2)^SG(0)} = mex{1, 0} = 2
// 总 SG = SG(4) = 2 > 0 -> 先手必胜 (true)
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，计算长度 0..n 的 SG 值各需 O(n) 枚举分割点。
// - 空间复杂度：O(n)，用于存储 sg 数组及局部 mex 标记数组。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int[] sg;

    public boolean canWin(String currentState) {
        n = currentState.length();
        sg = new int[n + 1];
        Arrays.fill(sg, -1);
        int i = 0;
        int ans = 0;
        while (i < n) {
            int j = i;
            // 切分出极长连续 '+' 片段并异或其 SG 值
            while (j < n && currentState.charAt(j) == '+') {
                ++j;
            }
            ans ^= win(j - i);
            i = j + 1;
        }
        return ans > 0;
    }

    private int win(int i) {
        if (sg[i] != -1) {
            return sg[i];
        }
        boolean[] vis = new boolean[n];
        // 一次翻转将长度 i 拆成长度 j 与 i-j-2 的两个独立子局面
        for (int j = 0; j < i - 1; ++j) {
            vis[win(j) ^ win(i - j - 2)] = true;
        }
        // 计算集合的 mex 值并缓存至 sg[i]
        for (int j = 0; j < n; ++j) {
            if (!vis[j]) {
                sg[i] = j;
                return j;
            }
        }
        return 0;
    }
}