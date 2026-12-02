// clang-format off
// ============================================================================
// 1944. 队列中可以看到的人数 - 方法一：单调栈
//
// 【算法思路】
// 第 i 个人右侧能看到的人，其身高必然从左到右严格递增。
// 倒序遍历 heights，维护一个从栈顶到栈底严格递增的单调栈 stk。
// 处理第 i 个人时，所有比他矮的栈顶元素都能被他看到，且会被他挡住后续左侧人的视线，故依次出栈并使 ans[i]++；
// 若出栈后栈仍非空，说明栈顶是右侧第一个比他高的人，他也能看到此人，ans[i] 再加 1；最后将第 i 个人入栈。
//
// 【图示推演】
// 以 heights = [10, 6, 8, 5, 11, 9] 为例，倒序遍历：
//   i=5(9):  stk=[] → ans[5]=0, stk=[9]
//   i=4(11): 弹出 9(+1) → ans[4]=1, stk=[11]
//   i=3(5):  栈顶 11>5(+1) → ans[3]=1, stk=[11,5]
//   i=2(8):  弹出 5(+1), 栈顶 11>8(+1) → ans[2]=2, stk=[11,8]
//   i=1(6):  栈顶 8>6(+1) → ans[1]=1, stk=[11,8,6]
//   i=0(10): 弹出 6,8(+2), 栈顶 11>10(+1) → ans[0]=3, stk=[11,10]。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个人至多入栈、出栈各一次。
// 空间复杂度：O(n)，单调栈最多存储 n 个元素。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* canSeePersonsCount(int* heights, int heightsSize, int* returnSize) {
    int* ans = malloc(sizeof(int) * heightsSize);
    memset(ans, 0, sizeof(int) * heightsSize);
    int stack[heightsSize];
    int i = 0;
    for (int j = heightsSize - 1; j >= 0; j--) {
        while (i) {
            // 无论栈顶比当前人矮还是更高，当前人都能看到栈顶
            ans[j]++;
            // 遇到第一个不矮于当前人的人，视线被遮挡，保留在栈中并结束循环
            if (heights[j] <= heights[stack[i - 1]]) {
                break;
            }
            i--;
        }
        // 将当前下标压入单调递增栈
        stack[i++] = j;
    }
    *returnSize = heightsSize;
    return ans;
}