// clang-format off
// ============================================================================
// 2037. 使每位学生都有座位的最少移动次数 - 方法一：排序 + 贪心匹配
//
// 【算法思路】
// 在数轴上将 n 名学生与 n 个座位一一配对，任意交叉匹配都可以交换为不交叉匹配且总距离不增（排序不等式 / 交换论证）。
// 因此将 seats 和 students 分别升序排序，令第 i 名学生坐第 i 个座位，累加所有 |seats[i] - students[i]| 即为最少移动次数。
//
// 【图示推演】
// 以 seats = [3, 1, 5], students = [2, 7, 4] 为例：
//   排序后：seats = [1, 3, 5], students = [2, 4, 7]
//   逐位配对：|1-2| + |3-4| + |5-7| = 1 + 1 + 2 = 4
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度。
// 空间复杂度：O(log n)（排序栈空间）。
// ============================================================================
// clang-format on

int cmp(const void* a, const void* b) {
    return *(int*) a - *(int*) b;
}

int minMovesToSeat(int* seats, int seatsSize, int* students, int studentsSize) {
    // 将座位与学生位置分别升序排序
    qsort(seats, seatsSize, sizeof(int), cmp);
    qsort(students, studentsSize, sizeof(int), cmp);
    int ans = 0;
    for (int i = 0; i < seatsSize; i++) {
        // 贪心按序一一配对，累加绝对距离
        ans += abs(seats[i] - students[i]);
    }
    return ans;
}