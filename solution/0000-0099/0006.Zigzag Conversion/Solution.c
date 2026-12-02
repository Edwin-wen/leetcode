// clang-format off
// ============================================================================
// 6. Z 字形变换 - 方法一：模拟
//
// 【算法思路】
// 按 Z 字形写入矩阵后最终仍需按行拼接输出，列号本身并不影响答案，只需关注每个字符所属的行号及其在行内的先后顺序。
// 准备 numRows 个行容器 g，用行下标 i（初值 0）和方向步长 k（初值 -1）遍历字符串 s：每次将字符放入第 i 行。
// 当到达首行 i == 0 或末行 i == numRows - 1 时，将方向 k 取反（k = -k），再执行 i += k。需注意当 numRows == 1 时直接返回原串，防止无界转向越界。
//
// 【图示推演】
// 示例：s = 「PAYPALISHIRING」, numRows = 3
// 行0: P   A   H   N    (i=0 时 k 翻转为 +1)
// 行1: A P L S I I G
// 行2: Y   I   R        (i=2 时 k 翻转为 -1)
// 逐行拼接：g[0]+g[1]+g[2] = 「PAHNAPLSIIGYIR」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个字符依次追加与拼接各一次，n 为字符串长度。
// - 空间复杂度：O(n)，用于存储各行的字符序列。
// ============================================================================
// clang-format on

char* convert(char* s, int numRows) {
    // 只有一行时 Z 字形退化为原串，直接拷贝返回并避免后续行号越界
    if (numRows == 1) {
        return strdup(s);
    }

    int len = strlen(s);
    char** g = (char**) malloc(numRows * sizeof(char*));
    int* idx = (int*) malloc(numRows * sizeof(int));
    for (int i = 0; i < numRows; ++i) {
        g[i] = (char*) malloc((len + 1) * sizeof(char));
        idx[i] = 0;
    }

    // 行号 i 从 0 起步，方向 k 初始设 -1 以便首字符后立刻反转为 +1
    int i = 0, k = -1;
    for (int p = 0; p < len; ++p) {
        g[i][idx[i]++] = s[p];
        // 到达顶行或底行拐点时反转垂直移动方向
        if (i == 0 || i == numRows - 1) {
            k = -k;
        }
        i += k;
    }

    char* ans = (char*) malloc((len + 1) * sizeof(char));
    int pos = 0;
    // 按行从上到下依次拼接字符并释放临时缓冲区
    for (int r = 0; r < numRows; ++r) {
        for (int j = 0; j < idx[r]; ++j) {
            ans[pos++] = g[r][j];
        }
        free(g[r]);
    }
    ans[pos] = '\0';

    free(g);
    free(idx);
    return ans;
}
