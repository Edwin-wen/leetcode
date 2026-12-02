// clang-format off
// ============================================================================
// 1700. 无法吃午餐的学生数量 - 方法一：计数
// 【算法思路】
// 学生队列可以循环轮转，因此只要剩余学生中还有人喜欢栈顶三明治，该三明治就一定能被取走；反之，一旦栈顶三明治无人喜欢，整个过程立即终止。
// 用长度为 2 的数组 cnt 统计喜欢 0 和 1 的学生人数，再依次遍历三明治栈消耗计数；若遇到 cnt[v] == 0，则剩余的 cnt[v ^ 1] 名学生均无法吃午餐。
// 【图示推演】
// 以 students = [1, 1, 1, 0, 0, 1], sandwiches = [1, 0, 0, 0, 1, 1] 为例：
// 初始计数：cnt[0] = 2, cnt[1] = 4
// 消耗 1 -> cnt=[2, 3]；消耗 0 -> cnt=[1, 3]；消耗 0 -> cnt=[0, 3]
// 下一个栈顶为 0，此时 cnt[0] == 0，停止 -> 返回 cnt[1] = 3
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(1)，其中 n 为学生数量。
// ============================================================================
// clang-format on

int countStudents(int* students, int studentsSize, int* sandwiches, int sandwichesSize) {
    int count[2] = {0};
    for (int i = 0; i < studentsSize; i++) {
        // 统计喜欢圆形(0)和方形(1)三明治的学生人数
        count[students[i]]++;
    }
    for (int i = 0; i < sandwichesSize; i++) {
        int j = sandwiches[i];
        // 若当前栈顶三明治已无人喜欢，剩余的另一类学生都无法用餐
        if (count[j] == 0) {
            return count[j ^ 1];
        }
        count[j]--;
    }
    return 0;
}