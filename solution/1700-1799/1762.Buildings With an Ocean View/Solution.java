// clang-format off
// ============================================================================
// 1762. 能看到海景的建筑物 - 方法一：逆序遍历求右侧最大值
//
// 【算法思路】
// 一座建筑物能看到海景，当且仅当其右侧所有建筑物的高度都严格小于它，即它的高度严格大于右侧最大值 mx。
// 从右向左逆序遍历数组 heights，维护当前已扫描到的最大高度 mx；若 heights[i] > mx，则记录下标 i 并更新 mx。
// 由于逆序收集到的下标是降序的，最后将结果数组反转即可得到升序下标列表。
//
// 【图示推演】
// 以 heights = [4, 2, 3, 1] 为例：
//   i=3, h=1 > mx=0 -> ans=[3],       mx=1
//   i=2, h=3 > mx=1 -> ans=[3, 2],    mx=3
//   i=1, h=2 <= mx=3 -> 跳过
//   i=0, h=4 > mx=3 -> ans=[3, 2, 0], mx=4
//   反转结果 -> [0, 2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，逆序遍历与反转结果均耗时 O(n)。
// 空间复杂度：O(1) 额外空间（不计返回结果数组）。
// ============================================================================
// clang-format on

class Solution {
    public int[] findBuildings(int[] heights) {
        int n = heights.length;
        List<Integer> ans = new ArrayList<>();
        int mx = 0;
        for (int i = heights.length - 1; i >= 0; --i) {
            // 当前建筑高于右侧最高建筑，加入结果并更新右侧最大值
            if (heights[i] > mx) {
                ans.add(i);
                mx = heights[i];
            }
        }
        // 反转列表以按升序返回下标
        Collections.reverse(ans);
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}