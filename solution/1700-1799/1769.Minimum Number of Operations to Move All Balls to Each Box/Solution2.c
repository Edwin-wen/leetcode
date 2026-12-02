// clang-format off
// ============================================================================
// 1769. 移动所有球到每个盒子所需的最小操作数 - 方法二：前缀和（空间优化）
//
// 【算法思路】
// 方法一中 left[i] 与 right[i] 均只依赖相邻前一项，因此无需单独开辟两个辅助数组。
// 第一遍从左向右直接在结果数组 ans 中递推左侧所有球移到 i 的操作数。
// 第二遍从右向左用滚动变量 s 维护右侧所有球移到 i 的操作数，并累加至 ans[i]。
//
// 【图示推演】
// 以 boxes = 「110」 为例：
//   第一遍（左->右）：ans = [0, 1, 3]
//   第二遍（右->左）：i=1 cnt=0, s=0 -> ans[1]=1; i=0 cnt=1, s=1 -> ans[0]=1
//   最终 ans = [1, 1, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次线性扫描完成计算。
// 空间复杂度：O(1) 额外空间（不计返回结果数组 ans）。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* minOperations(char* boxes, int* returnSize) {
    int n = strlen(boxes);
    int* ans = malloc(sizeof(int) * n);
    memset(ans, 0, sizeof(int) * n);
    for (int i = 1, count = 0; i < n; i++) {
        if (boxes[i - 1] == '1') {
            count++;
        }
        // 第一遍从左向右直接在 ans 中递推左侧移动步数
        ans[i] = ans[i - 1] + count;
    }
    for (int i = n - 2, count = 0, sum = 0; i >= 0; i--) {
        if (boxes[i + 1] == '1') {
            count++;
        }
        // 第二遍用滚动变量 sum 维护右侧所有球移到 i 的步数
        sum += count;
        // 将右侧移动步数累加到 ans[i]
        ans[i] += sum;
    }
    *returnSize = n;
    return ans;
}