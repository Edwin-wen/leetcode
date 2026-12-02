// clang-format off
// ============================================================================
// 1769. 移动所有球到每个盒子所需的最小操作数 - 方法一：前缀和
//
// 【算法思路】
// 将所有小球移动到盒子 i 的总步数，等于「左侧所有小球移到 i 的步数 left[i]」加上「右侧所有小球移到 i 的步数 right[i]」。
// 从左向右递推：若盒子 i 左侧共有 cnt 个球，则从 i-1 移到 i 时这 cnt 个球都要多走 1 步，故 left[i] = left[i-1] + cnt。
// 同理从右向左递推得到 right[i]，最后逐位相加 ans[i] = left[i] + right[i]。
//
// 【图示推演】
// 以 boxes = 「110」 为例：
//   从左向右：i=0 left[0]=0; i=1 cnt=1 left[1]=1; i=2 cnt=2 left[2]=3 -> left=[0,1,3]
//   从右向左：i=2 right[2]=0; i=1 cnt=0 right[1]=0; i=0 cnt=1 right[0]=1 -> right=[1,0,0]
//   逐位相加：ans = [0+1, 1+0, 3+0] = [1, 1, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，左右各遍历一次数组。
// 空间复杂度：O(n)，用于存储 left 和 right 数组。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* minOperations(char* boxes, int* returnSize) {
    int n = strlen(boxes);
    int* left = malloc(sizeof(int) * n);
    int* right = malloc(sizeof(int) * n);
    memset(left, 0, sizeof(int) * n);
    memset(right, 0, sizeof(int) * n);
    for (int i = 1, count = 0; i < n; i++) {
        if (boxes[i - 1] == '1') {
            count++;
        }
        // 递推左侧小球移至 i 的操作数：前一位代价加上左侧球数 count
        left[i] = left[i - 1] + count;
    }
    for (int i = n - 2, count = 0; i >= 0; i--) {
        if (boxes[i + 1] == '1') {
            count++;
        }
        // 递推右侧小球移至 i 的操作数：后一位代价加上右侧球数 count
        right[i] = right[i + 1] + count;
    }
    int* ans = malloc(sizeof(int) * n);
    for (int i = 0; i < n; i++) {
        // 合并左右两侧的移动代价得到最终答案
        ans[i] = left[i] + right[i];
    }
    free(left);
    free(right);
    *returnSize = n;
    return ans;
}