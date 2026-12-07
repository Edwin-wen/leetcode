// clang-format off
// ============================================================================
// 1769. 移动所有球到每个盒子所需的最小操作数 - 方法一：前缀和
//
// 【题目描述】
// 有 n 个盒子。给你一个长度为 n 的二进制字符串 boxes ，其中 boxes[i] 的值为 '0' 表示第 i 个盒子是 空 的，而 boxes[i] 的值为 '1' 表示盒子里有 一个 小球。
//
// 在一步操作中，你可以将 一个 小球从某个盒子移动到一个与之相邻的盒子中。第 i 个盒子和第 j 个盒子相邻需满足 abs(i - j) == 1 。注意，操作执行后，某些盒子中可能会存在不止一个小球。
//
// 返回一个长度为 n 的数组 answer ，其中 answer[i] 是将所有小球移动到第 i 个盒子所需的 最小 操作数。
//
// 每个 answer[i] 都需要根据盒子的 初始状态 进行计算。
//
// 示例 1：
//
// 输入：boxes = "110"
// 输出：[1,1,3]
// 解释：每个盒子对应的最小操作数如下：
// 1) 第 1 个盒子：将一个小球从第 2 个盒子移动到第 1 个盒子，需要 1 步操作。
// 2) 第 2 个盒子：将一个小球从第 1 个盒子移动到第 2 个盒子，需要 1 步操作。
// 3) 第 3 个盒子：将一个小球从第 1 个盒子移动到第 3 个盒子，需要 2 步操作。将一个小球从第 2 个盒子移动到第 3 个盒子，需要 1 步操作。共计 3 步操作。
//
// 示例 2：
//
// 输入：boxes = "001011"
// 输出：[11,8,5,4,3,4]
//
// 提示：
//
// - n == boxes.length
//
// - 1 <= n <= 2000
//
// - boxes[i] 为 '0' 或 '1'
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