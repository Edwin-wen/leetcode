// clang-format off
// ============================================================================
// 217. 存在重复元素 - 方法一：排序后相邻比对
//
// 【算法思路】
// 如果数组中存在重复元素，那么将数组排序之后，相同的元素必定紧挨在一起。
// 先对 nums 执行升序排序，再顺序扫描一次相邻元素对 (nums[i], nums[i + 1])。
// 只要发现任意一对相邻元素相等即返回 true；若整趟扫描均无相等相邻对，则返回 false。
//
// 【图示推演】
// 例：nums = [1, 2, 3, 1]
//   排序后：[1, 1, 2, 3]
//   比较 nums[0]=1 与 nums[1]=1 -> 相等！立即返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，瓶颈在于排序耗时。
// 空间复杂度：O(log n)，排序所需的递归栈空间（视具体语言排序实现而定）。
// ============================================================================
// clang-format on

int cmp(const void* a, const void* b) {
    return *(int*) a - *(int*) b;
}

bool containsDuplicate(int* nums, int numsSize) {
    // 调用 qsort 对数组进行原地升序排序
    qsort(nums, numsSize, sizeof(int), cmp);
    for (int i = 1; i < numsSize; i++) {
        // 排序后相等元素必然相邻，只需对比相邻位置
        if (nums[i - 1] == nums[i]) {
            return 1;
        }
    }
    return 0;
}