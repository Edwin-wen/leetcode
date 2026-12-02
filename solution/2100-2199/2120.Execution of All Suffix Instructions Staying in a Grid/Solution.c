// clang-format off
// ============================================================================
// 2120. 执行所有后缀指令 - 方法一：模拟
// 【算法思路】
// 指令串长度 m <= 500，可以直接对每个起始下标 i ∈ [0, m - 1] 模拟执行后缀指令 s[i..m-1]。
// 每次模拟从 startPos 出发，按当前指令字符 ('U'/'D'/'L'/'R') 更新行列坐标：
// 若新坐标仍在 [0, n - 1] x [0, n - 1] 网格内则步数加一继续执行，否则立即终止并记录本次可执行指令数。
// 【图示推演】
// 示例: n = 3, startPos = [0, 1], s = 「RRDDLU」
// i=0 (「RRDDLU」): (0,1)-R->(0,2)-R->(0,3)越界 -> 可执行 1 步
// i=1 (「RDDLU」):  (0,1)->(0,2)->(1,2)->(2,2)->(2,1)->(1,1) 全在界内 -> 可执行 5 步
// i=5 (「U」):      (0,1)-U->(-1,1)越界 -> 可执行 0 步
// 【复杂度分析】
// 时间复杂度：O(m^2)，其中 m 为指令字符串 s 的长度。
// 空间复杂度：O(1)，不计返回结果数组仅使用常数额外空间。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* executeInstructions(int n, int* startPos, int startPosSize, char* s, int* returnSize) {
    int m = strlen(s);
    int* ans = malloc(sizeof(int) * m);
    // 外层枚举每条后缀指令的起始下标 i，从 startPos 重新出发
    for (int i = 0; i < m; i++) {
        int y = startPos[0];
        int x = startPos[1];
        int j = i;
        // 内层顺序执行指令并更新坐标 (y, x)
        for (j = i; j < m; j++) {
            if (s[j] == 'U') {
                y--;
            } else if (s[j] == 'D') {
                y++;
            } else if (s[j] == 'L') {
                x--;
            } else {
                x++;
            }
            // 一旦走出 [0, n-1] 网格边界则提前终止，j - i 即为合法步数
            if (y == -1 || y == n || x == -1 || x == n) {
                break;
            }
        }
        ans[i] = j - i;
    }
    *returnSize = m;
    return ans;
}