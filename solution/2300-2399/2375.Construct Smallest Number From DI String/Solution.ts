// ============================================================================
// 2375. 根据模式串构造最小数字 - 方法一：DFS 回溯
//
// 【算法思路】
// 模式串长度 n <= 8，数字 1~9 每个至多使用一次。定义 dfs(u) 表示正在构造结果串的第 u 位（共需填 n + 1 位）。
// 每层按数字 1 到 9 从小到大枚举未使用的数字 i，检查其是否满足 pattern[u-1] 对应的上升 ('I') 或下降 ('D') 约束；由于从小到大尝试，首次填满 n + 1 位得到的字符串必然字典序最小，立即记录并剪枝返回。
//
// 【图示推演】
// 示例：pattern = 「DDD」
//   尝试首位 1,2,3 均无法连续下降 3 次 -> 回溯
//   首位取 4 -> 依次尝试最小合法下降序列 4 -> 3 -> 2 -> 1
//   首次达到长度 4，得到最小字典序解 「4321」 并终止搜索
//
// 【复杂度分析】
// 时间复杂度：O(n!)，最坏情况下枚举排列，实际因严格剪枝与首解即停极快。
// 空间复杂度：O(n)，用于访问标记数组、临时路径与递归栈。
// ============================================================================

function smallestNumber(pattern: string): string {
    const n = pattern.length;
    const res = new Array(n + 1).fill('');
    const vis = new Array(n + 1).fill(false);
    const dfs = (i: number, num: number) => {
        if (i === n) {
            return;
        }

        // 若当前尝试数字已被占用，则向前回溯调整前一位数字
        if (vis[num]) {
            vis[num] = false;
            if (pattern[i] === 'I') {
                dfs(i - 1, num - 1);
            } else {
                dfs(i - 1, num + 1);
            }
            return;
        }

        vis[num] = true;
        res[i] = num;

        if (pattern[i] === 'I') {
            // 模式为 'I' 时寻找大于当前位的最小未使用数字继续递归
            for (let j = res[i] + 1; j <= n + 1; j++) {
                if (!vis[j]) {
                    dfs(i + 1, j);
                    return;
                }
            }
            vis[num] = false;
            dfs(i, num - 1);
        } else {
            // 模式为 'D' 时寻找小于当前位的最大未使用数字继续递归
            for (let j = res[i] - 1; j > 0; j--) {
                if (!vis[j]) {
                    dfs(i + 1, j);
                    return;
                }
            }
            vis[num] = false;
            dfs(i, num + 1);
        }
    };
    dfs(0, 1);
    for (let i = 1; i <= n + 1; i++) {
        if (!vis[i]) {
            res[n] = i;
            break;
        }
    }

    return res.join('');
}
