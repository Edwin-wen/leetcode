// clang-format off
// ============================================================================
// 1345. 跳跃游戏 IV - 方法一：BFS
// 【算法思路】
// 求从下标 0 到下标 n-1 的最少步数，属于无权图最短路问题，使用按层广度优先搜索（BFS）。
// 先用哈希表 g 记录每个值出现的所有下标；每层扩展时将 i-1、i+1 以及同值列表 g[arr[i]] 中未访问的下标入队，关键优化是在首次展开 g[arr[i]] 后立即将其清空，防止同值元素被重复遍历导致 O(n^2) 退化。
// 【图示推演】
// 示例: arr = [100, -23, -23, 404, 100, 23, 23, 23, 3, 404]
// 第 0 层: [0] -> 展开同值 100 得下标 4 并清空 g[100]，邻居 1
// 第 1 层: [4, 1] -> 从 4 到达邻居 3, 5
// 第 2 层: [3, 5, ...] -> 从 3 展开同值 404 得下标 9
// 第 3 层: 弹出 9 == n-1 -> 返回最少步数 3
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标最多入队一次，每个同值列表最多遍历一次后即清空。
// 空间复杂度：O(n)，哈希表、访问数组及队列均占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int minJumps(int[] arr) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            // 预处理相同数值对应的所有下标集合
            g.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }
        boolean[] vis = new boolean[n];
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(0);
        vis[0] = true;
        for (int ans = 0;; ++ans) {
            for (int k = q.size(); k > 0; --k) {
                int i = q.poll();
                // 到达末尾下标时直接返回当前 BFS 层数
                if (i == n - 1) {
                    return ans;
                }
                for (int j : g.get(arr[i])) {
                    if (!vis[j]) {
                        vis[j] = true;
                        q.offer(j);
                    }
                }
                // 立即清空该值的下标列表防止重复扫描超时
                g.get(arr[i]).clear();
                for (int j : new int[] {i - 1, i + 1}) {
                    if (0 <= j && j < n && !vis[j]) {
                        vis[j] = true;
                        q.offer(j);
                    }
                }
            }
        }
    }
}
