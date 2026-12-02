// ============================================================================
// 2573. 找出对应 LCP 矩阵的字符串 - 方法一：贪心 + 构造
//
// 【算法思路】
// 若 lcp 矩阵合法，则 lcp[i][j] > 0 必蕴含 s[i] == s[j]。为使构造出的字符串字典序最小，
// 按字母 c 从 'a' 到 'z' 依次贪心填充：找到最靠前的未填位置 i，将所有满足 lcp[i][j] > 0 的位置 j 均填为 c。
// 若 26 个字母用完后仍有位置为空，说明无法构造，直接返回空串。
// 构造出候选串 s 后，必须从右下到左上（倒序枚举 i、j）反向验证整个 lcp 矩阵：
//   - 若 s[i] == s[j]，当 i==n-1 或 j==n-1 时需 lcp[i][j] == 1，否则需 lcp[i][j] == lcp[i+1][j+1] + 1；
//   - 若 s[i] != s[j]，则必须有 lcp[i][j] == 0。
//
// 【图示推演】
// 以 lcp = [[4,0,2,0],[0,3,0,1],[2,0,2,0],[0,1,0,1]] 为例：
//   c='a'，首个未填 i=0：lcp[0][0]>0, lcp[0][2]>0 -> s = [a, _, a, _]
//   c='b'，首个未填 i=1：lcp[1][1]>0, lcp[1][3]>0 -> s = [a, b, a, b]
//   倒序校验全部 lcp[i][j] 均与 「abab」 吻合，返回 「abab」。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为矩阵边长，构造与倒序校验均为 O(n^2)。
// 空间复杂度：O(n)，存储构造中的长度为 n 的字符串。
// ============================================================================

function findTheString(lcp: number[][]): string {
    let i: number = 0;
    const n: number = lcp.length;
    let s: string = '\0'.repeat(n);
    for (let ascii = 97; ascii < 123; ++ascii) {
        const c: string = String.fromCharCode(ascii);
        while (i < n && s[i] !== '\0') {
            ++i;
        }
        if (i === n) {
            break;
        }
        for (let j = i; j < n; ++j) {
            // 贪心填充所有与位置 i 具有正公共前缀的位置为当前字母 c
            if (lcp[i][j]) {
                s = s.substring(0, j) + c + s.substring(j + 1);
            }
        }
    }
    // 存在未填位置则无解
    if (s.indexOf('\0') !== -1) {
        return '';
    }
    for (i = n - 1; ~i; --i) {
        for (let j = n - 1; ~j; --j) {
            if (s[i] === s[j]) {
                if (i === n - 1 || j === n - 1) {
                    if (lcp[i][j] !== 1) {
                        return '';
                    }
                // 倒序逐格校验候选串生成的 LCP 关系
                } else if (lcp[i][j] !== lcp[i + 1][j + 1] + 1) {
                    return '';
                }
            } else if (lcp[i][j]) {
                return '';
            }
        }
    }
    return s;
}
