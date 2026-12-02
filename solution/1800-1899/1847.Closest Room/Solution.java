// clang-format off
// ============================================================================
// 1847. 最近的房间 - 方法一：离线查询 + 有序集合 + 二分查找
//
// 【算法思路】
// 1. 各查询相互独立，将房间按面积 size 升序排序，同时将查询下标按 minSize 升序排序，实现离线处理。
// 2. 初始将所有房间编号放入有序集合（如 multiset / TreeMap / SortedList）中。
// 3. 按 minSize 从小到大处理每个查询：用指针 i 将所有面积 < minSize 的房间从有序集合中永久移除；随后在剩余房间编号中二分查找 prefer 的左右最近邻（>= prefer 与 <= prefer），比较距离取更近者（距离相等取编号更小者）。
//
// 【图示推演】
// 以 rooms = [[2,2],[1,2],[3,2]], queries = [[3,1],[3,3],[5,2]] 为例：
//   查询按 minSize 排序：[3,1](idx 0), [5,2](idx 2), [3,3](idx 1)；初始集合 s = {1, 2, 3}
//   处理 [3,1]：无房间面积 < 1，s={1,2,3}，最近 3 -> ans[0]=3
//   处理 [5,2]：无房间面积 < 2，s={1,2,3}，最近 3 -> ans[2]=3
//   处理 [3,3]：移除面积 2 的房间 1,2,3，s 为空 -> ans[1]=-1，返回 [3,-1,3]
//
// 【复杂度分析】
// - 时间复杂度：O((n + k) log n + k log k)，排序及每个房间至多入集合和出集合各一次，每次查询二分 O(log n)。
// - 空间复杂度：O(n + k)，有序集合与查询索引数组。
// ============================================================================
// clang-format on

class Solution {
    public int[] closestRoom(int[][] rooms, int[][] queries) {
        int n = rooms.length;
        int k = queries.length;
        // 房间按面积升序排序
        Arrays.sort(rooms, (a, b) -> a[1] - b[1]);
        Integer[] idx = new Integer[k];
        for (int i = 0; i < k; i++) {
            idx[i] = i;
        }
        // 查询下标按 minSize 升序离线排序
        Arrays.sort(idx, (i, j) -> queries[i][1] - queries[j][1]);
        int i = 0;
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        for (int[] room : rooms) {
            tm.merge(room[0], 1, Integer::sum);
        }
        int[] ans = new int[k];
        Arrays.fill(ans, -1);
        for (int j : idx) {
            int prefer = queries[j][0], minSize = queries[j][1];
            // 将面积小于 minSize 的房间从 TreeMap 中移除
            while (i < n && rooms[i][1] < minSize) {
                if (tm.merge(rooms[i][0], -1, Integer::sum) == 0) {
                    tm.remove(rooms[i][0]);
                }
                ++i;
            }
            if (i == n) {
                break;
            }
            // 查找 >= prefer 的最小房间号
            Integer p = tm.ceilingKey(prefer);
            if (p != null) {
                ans[j] = p;
            }
            p = tm.floorKey(prefer);
            // 查找 <= prefer 的最大房间号，距离更近或相等时更新答案
            if (p != null && (ans[j] == -1 || ans[j] - prefer >= prefer - p)) {
                ans[j] = p;
            }
        }
        return ans;
    }
}