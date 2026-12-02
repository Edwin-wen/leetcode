// clang-format off
// ============================================================================
// 2326. 螺旋矩阵 IV - 方法一：方向数组模拟
// 【算法思路】
// 初始化 m x n 矩阵 ans 全部填充为 -1，用 dirs = {0, 1, 0, -1, 0} 表示顺时针右、下、左、上四个方向。
// 从 (0, 0) 出发遍历链表：将当前节点值写入 ans[i][j] 并推进 head；若链表已空则立即结束（剩余格子自动保持 -1）。
// 否则按当前方向 k 探测下一格 (x, y)，若越界或已被填充（ans[x][y] != -1），则顺时针转向 k = (k + 1) % 4 直至找到合法下一格。
// 【图示推演】
// m = 3, n = 5, head = [3,0,2,6,8,1,7,9,4,2,5,5,0]
// 向右填第0行: [3, 0, 2, 6, 8] -> 右越界转向向下
// 向下填第4列: [1, 7]          -> 下越界转向向左
// 向左填第2行: [9, 4, 2, 5]    -> 左越界转向向上 -> 填 5 -> 向右填 0 -> 链表结束
// 剩余未访问格保持 -1: [[3,0,2,6,8],[5,0,-1,-1,1],[5,2,4,9,7]]
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个格子最多填充一次，转向总次数不超过 O(m * n)。
// 空间复杂度：O(1)（不计返回矩阵 ans 本身）。
// ============================================================================
// clang-format on

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][] ans = new int[m][n];
        for (var row : ans) {
            // 初始化矩阵全为 -1，兼作未访问标记
            Arrays.fill(row, -1);
        }
        int i = 0, j = 0, k = 0;
        final int[] dirs = {0, 1, 0, -1, 0};
        while (true) {
            // 填入链表当前节点值并在链表结束时退出
            ans[i][j] = head.val;
            head = head.next;
            if (head == null) {
                break;
            }
            while (true) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                // 检查下一位置合法且未访问，否则顺时针切换方向
                if (x >= 0 && x < m && y >= 0 && y < n && ans[x][y] == -1) {
                    i = x;
                    j = y;
                    break;
                }
                k = (k + 1) % 4;
            }
        }
        return ans;
    }
}