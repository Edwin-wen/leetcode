// ============================================================================
// 2901. 最长相邻不相等子序列 II - 方法一：动态规划
//
// 【算法思路】
// 与 I 题不同，相邻两项除 groups 不同外，还要求单词长度相等且汉明距离恰为 1，需要用动态规划求解最长合法子序列。
// 定义 f[i] 为以第 i 个单词结尾的最长合法子序列长度，g[i] 记录其最优前驱下标（初始 f[i]=1, g[i]=-1）。
// 枚举 j < i，若 groups[i] != groups[j]、f[j] + 1 > f[i] 且两词汉明距离为 1，则更新 f[i] 与 g[i]；最后从最大值下标沿 g 回溯并反转得到结果。
//
// 【图示推演】
// 示例：words = [「bab」, 「dab」, 「cab」], groups = [1, 2, 2]
// i=0: f[0]=1, g[0]=-1
// i=1: 与 0 组别不同且汉明距离=1 -> f[1]=2, g[1]=0
// i=2: 与 0 组别不同且汉明距离=1 -> f[2]=2, g[2]=0；与 1 同组跳过
// 取 f[i]==2（如 i=1）沿 g 回溯：1 -> 0，反转得 [「bab」, 「dab」]
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 * L)，n 为单词数，L 为单词最大长度。
// - 空间复杂度：O(n)，用于存储 DP 数组 f 和前驱数组 g。
// ============================================================================

function getWordsInLongestSubsequence(words: string[], groups: number[]): string[] {
    const n = groups.length;
    const f: number[] = Array(n).fill(1);
    const g: number[] = Array(n).fill(-1);
    let mx = 1;
    // check 判断两字符串是否等长且汉明距离为 1
    const check = (s: string, t: string) => {
        if (s.length !== t.length) {
            return false;
        }
        let cnt = 0;
        for (let i = 0; i < s.length; ++i) {
            if (s[i] !== t[i]) {
                ++cnt;
            }
        }
        return cnt === 1;
    };
    for (let i = 0; i < n; ++i) {
        for (let j = 0; j < i; ++j) {
            // 满足组别不同、长度更优且汉明距离为 1 时更新状态与前驱
            if (groups[i] !== groups[j] && f[i] < f[j] + 1 && check(words[i], words[j])) {
                f[i] = f[j] + 1;
                g[i] = j;
                mx = Math.max(mx, f[i]);
            }
        }
    }
    const ans: string[] = [];
    for (let i = 0; i < n; ++i) {
        if (f[i] === mx) {
            // 沿前驱数组 g 回溯还原最长子序列并反转返回
            for (let j = i; ~j; j = g[j]) {
                ans.push(words[j]);
            }
            break;
        }
    }
    return ans.reverse();
}
