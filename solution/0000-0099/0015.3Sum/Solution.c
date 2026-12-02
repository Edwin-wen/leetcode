// clang-format off
// ============================================================================
// 15. 三数之和 - 方法一：排序 + 双指针
//
// 【算法思路】
// 题目要求返回所有不重复且和为 0 的三元组，先对数组升序排序，使相同数值紧邻以便去重，同时让有序区间支持双指针夹逼。
// 外层枚举第一个数 nums[i]：若 nums[i] > 0，因后续元素均非负，三数之和不可能为 0，可直接终止；若 i > 0 且 nums[i] == nums[i - 1]，跳过以避免重复三元组。
// 内层令左右指针 j = i + 1, k = n - 1 向中间收缩：和偏小则右移 j，偏大则左移 k；和为 0 时记录三元组，并将 j、k 向内移动同时跳过相邻重复元素。
//
// 【图示推演】
// 示例：nums = [-1, 0, 1, 2, -1, -4] -> 排序后 [-4, -1, -1, 0, 1, 2]
// i=0(-4): j=1(-1), k=5(2) -> 最大和 -4+1+2=-1 < 0，无解
// i=1(-1): j=2(-1), k=5(2) -> -1-1+2=0 收集 [-1,-1,2]；j->3(0), k->4(1) -> -1+0+1=0 收集 [-1,0,1]
// i=2(-1): 与 nums[1] 相同跳过 -> 最终输出 [[-1,-1,2], [-1,0,1]]
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，排序耗时 O(n log n)，外层枚举与内层双指针共耗时 O(n^2)，n 为数组长度。
// - 空间复杂度：O(log n)，排序所需的递归栈空间（不计返回值空间）。
// ============================================================================
// clang-format on

int cmp(const void* a, const void* b) {
    return *(int*) a - *(int*) b;
}

int** threeSum(int* nums, int numsSize, int* returnSize, int** returnColumnSizes) {
    *returnSize = 0;
    int cap = 1000;
    int** ans = (int**) malloc(sizeof(int*) * cap);
    *returnColumnSizes = (int*) malloc(sizeof(int) * cap);

    // 先升序排序，既便于跳过重复元素又支持双指针收缩
    qsort(nums, numsSize, sizeof(int), cmp);

    // 枚举第一个数；若 nums[i] > 0 则后续之和必大于 0，提前结束
    for (int i = 0; i < numsSize - 2 && nums[i] <= 0; ++i) {
        // 跳过重复的首元素，防止生成重复三元组
        if (i > 0 && nums[i] == nums[i - 1]) continue;
        int j = i + 1, k = numsSize - 1;
        while (j < k) {
            int sum = nums[i] + nums[j] + nums[k];
            if (sum < 0) {
                ++j;
            } else if (sum > 0) {
                --k;
            } else {
                if (*returnSize >= cap) {
                    cap *= 2;
                    ans = (int**) realloc(ans, sizeof(int*) * cap);
                    *returnColumnSizes = (int*) realloc(*returnColumnSizes, sizeof(int) * cap);
                }
                ans[*returnSize] = (int*) malloc(sizeof(int) * 3);
                ans[*returnSize][0] = nums[i];
                ans[*returnSize][1] = nums[j];
                ans[*returnSize][2] = nums[k];
                (*returnColumnSizes)[*returnSize] = 3;
                (*returnSize)++;

                ++j;
                --k;
                // 收集合法三元组后，同时跳过左右指针处的重复元素
                while (j < k && nums[j] == nums[j - 1]) ++j;
                while (j < k && nums[k] == nums[k + 1]) --k;
            }
        }
    }
    return ans;
}
