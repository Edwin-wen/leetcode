// clang-format off
// ============================================================================
// 2515. 到目标字符串的最短距离 - 方法一：一次遍历
// 【算法思路】
// 在长度为 n 的环形数组中，从 startIndex 走到下标 i 有两个方向：直接走距离为 t = |i - startIndex|，绕过数组边界走距离为 n - t，因此两者的环形最短距离为 min(t, n - t)。
// 初始化 ans = n，一次遍历数组 words，每当遇到 words[i] == target 时，用 min(t, n - t) 更新 ans；遍历结束后若 ans 仍为 n，说明不存在 target，返回 -1。
// 【图示推演】
// 以 words = [「hello」,「i」,「am」,「leetcode」,「hello」], target = 「hello」, startIndex = 1 为例（n = 5）：
//   i=0: 匹配「hello」，t=|0-1|=1，n-t=4 -> min(1, 4)=1 -> ans=1
//   i=4: 匹配「hello」，t=|4-1|=3，n-t=2 -> min(3, 2)=2 -> ans=min(1, 2)=1
//   遍历结束，返回 ans = 1。
// 【复杂度分析】
// 时间复杂度：O(n * L)，n 为数组长度，L 为字符串平均长度；空间复杂度：O(1)。
// ============================================================================
// clang-format on

#define min(a, b) ((a) < (b) ? (a) : (b))

int closestTarget(char** words, int wordsSize, char* target, int startIndex) {
    int n = wordsSize;
    int ans = n;

    for (int i = 0; i < n; i++) {
        if (strcmp(words[i], target) == 0) {
            // 计算下标 i 与起点的直线距离 t
            int t = abs(i - startIndex);
            // 取顺时针与逆时针方向中的较短环形距离
            int dist = min(t, n - t);
            ans = min(ans, dist);
        }
    }

    // 若 ans 未被更新，说明数组中不存在 target，返回 -1
    return ans == n ? -1 : ans;
}
