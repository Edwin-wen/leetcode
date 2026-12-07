// ============================================================================
// 3078. 矩阵中的字母数字模式匹配 I - 方法一：枚举
//
// 【算法思路】
// 1. 按行优先、列次之的顺序枚举子矩阵左上角 (i, j)（0 <= i <= m-r, 0 <= j <= n-c），首次匹配成功即返回行号、列号最小的答案。
// 2. 对每个 (i, j)，使用两张映射表 d1（字母 -> 数字）和 d2（数字 -> 字母）校验字母与数字之间是否构成严格的双射。
// 3. 若 pattern[a][b] 是数字字符，直接校验是否等于 board[i+a][j+b]；若是小写字母，校验双向映射无冲突后记录映射关系。
//
// 【图示推演】
// 以 board = [[1,2,2],[2,2,3],[2,3,3]], pattern = [「ab」, 「bb」] 为例：
// 枚举左上角 (0, 0)，对应子矩阵 [[1, 2], [2, 2]]：
// (0,0): 'a' -> 1, 1 -> 'a'；(0,1): 'b' -> 2, 2 -> 'b'
// (1,0): 'b' 已映射 2 == 2；(1,1): 'b' 已映射 2 == 2 -> 全部匹配，返回 [0, 0]。
//
// 【复杂度分析】
// 时间复杂度：O(mnrc)，其中 m、n 为 board 行列数，r、c 为 pattern 行列数。
// 空间复杂度：O(|Σ|)，|Σ| <= 36 为字符与数字映射表大小。
// ============================================================================

function findPattern(board: number[][], pattern: string[]): number[] {
    const m: number = board.length;
    const n: number = board[0].length;
    const r: number = pattern.length;
    const c: number = pattern[0].length;

    const check = (i: number, j: number): boolean => {
        // d1/d2 分别记录字母到数字、数字到字母的双向映射
        const d1: number[] = Array(26).fill(-1);
        const d2: number[] = Array(10).fill(-1);

        for (let a = 0; a < r; ++a) {
            for (let b = 0; b < c; ++b) {
                const x: number = i + a;
                const y: number = j + b;

                // 模式格为数字字符时直接比对数值
                if (!isNaN(Number(pattern[a][b]))) {
                    const v: number = Number(pattern[a][b]);
                    if (v !== board[x][y]) {
                        return false;
                    }
                } else {
                    const v: number = pattern[a].charCodeAt(b) - 'a'.charCodeAt(0);
                    // 模式格为字母时校验双向映射不冲突
                    if (d1[v] !== -1 && d1[v] !== board[x][y]) {
                        return false;
                    }
                    if (d2[board[x][y]] !== -1 && d2[board[x][y]] !== v) {
                        return false;
                    }
                    d1[v] = board[x][y];
                    d2[board[x][y]] = v;
                }
            }
        }
        return true;
    };

    for (let i = 0; i < m - r + 1; ++i) {
        for (let j = 0; j < n - c + 1; ++j) {
            if (check(i, j)) {
                return [i, j];
            }
        }
    }
    return [-1, -1];
}
